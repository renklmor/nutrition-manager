package ch.zhaw.it.pm3.nutritionmanager.model;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import ch.zhaw.it.pm3.nutritionmanager.exception.AIMalfunctionException;
import ch.zhaw.it.pm3.nutritionmanager.exception.IngredientNotFoundException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Utility class for interacting with an AI API.
 */
public final class AIUtility {
    private static final String API_URL_CHAT = "https://openrouter.ai/api/v1/chat/completions";
    private static final String API_URL_VERIFY_KEY = "https://openrouter.ai/api/v1/key";
    private static final String API_MODEL = "tngtech/deepseek-r1t2-chimera:free";
    private static final HttpClient HTTP = HttpClient.newHttpClient();
    private static final Logger logger = Logger.getLogger(AIUtility.class.getName());

    private static final String ERROR_KEYWORD = "error";
    private static final String MESSAGE_KEYWORD = "message";

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private AIUtility() {
        // Private constructor to prevent instantiation
    }

    /**
     * Gets the ingredients and their quantities from a given recipe.
     *
     * @param recipe the recipe to extract ingredients from
     * @return a map of ingredient names to their quantities in grams
     */
    public static Map<String, Double> getIngredientsFromRecipeText(String recipe) {
        Objects.requireNonNull(recipe);
        if (recipe.isBlank()) {
            throw new IllegalArgumentException("Recipe must not be empty");
        }
        logger.info("Asking AI for recipe ingredients");
        String result = callAPI("""
                Nenne mir alle Zutaten für folgendes Rezept in einer durch Komma getrennten Liste auf deutsch.
                Format: Zutat (Menge Einheit(Singular)).
                Mengen als arabische Zahlen.
                Vereinfache die Zutatenamen so gut wie moeglich.
                Beispiel: Aepfel (100.0 Gramm), Mehl (2.0 Tasse), Milch (500.5 Milliliter)
                Falls die Menge nicht ganz zahlig ist, schreibe sie mit einem Punkt als Dezimal.
                Falls die Menge nicht bekannt ist, gib 0.0 als Menge und Einheit an.
                Ersetze Umlaute durch ae, ue, oe und scharfes S durch ss.
                Antworte nur mit der Liste.
                """ + recipe);
        logger.info("AI returned ingredients: " + result);
        
        Map<String, Double> ingredients = new HashMap<>();
        String[] items = result.split(",");
        for (String rawItem : items) {
            String item = rawItem.trim();
            int open = item.indexOf('(');
            int close = item.lastIndexOf(')');
            if (open < 0 || close < open) {
                continue;
            }

            String name = item.substring(0, open).trim();
            String valueStr = item.substring(open + 1, close).trim();

            try {
                UnitConversion unit = UnitConversion.fromString(valueStr);
                double grams;
                if (unit == UnitConversion.PIECE) {
                    double pieceCount = unit.convertToGrams(valueStr);
                    double gramsPerPiece = getPieceAmountInGrams(name);
                    grams = pieceCount * gramsPerPiece;
                } else {
                    grams = unit.convertToGrams(valueStr);
                }
                if (!name.isBlank()) {
                    ingredients.merge(name, grams, Double::sum);
                }
            } catch (Exception ignored) {
                // Fehlerhafte Menge ignorieren
            }
        }

        return ingredients;
    }

    /**
     * Queries an external AI service to determine the average weight (in grams) of a single
     * piece of the specified ingredient and returns that value as a Double.
     *
     * @param ingredientName the name of the ingredient to query; must not be null or blank
     * @return the estimated average weight in grams of one piece of the specified ingredient
     * @throws NullPointerException if {@code ingredientName} is null
     * @throws IllegalArgumentException if {@code ingredientName} is blank
     * @throws AIMalfunctionException if the AI returns a response that cannot be parsed as a number
     * @throws RuntimeException if the underlying AI call (callAPI) fails or propagates an exception
     */
    public static Double getPieceAmountInGrams(String ingredientName) {
        Objects.requireNonNull(ingredientName);
        if (ingredientName.isBlank()) {
            throw new IllegalArgumentException("Ingredient name must not be empty");
        }
        String result = callAPI("Wie viele Gramm hat ein Stück von " + ingredientName + " im Durchschnitt? "
                + "Antworte nur mit der Zahl.");
        try {
            return Double.parseDouble(result.trim());
        } catch (NumberFormatException e) {
            throw new AIMalfunctionException("AI returned invalid piece amount for ingredient: "
                    + ingredientName + ": " + result);
        }
    }

    /**
     * Gets the nutritional values for a given ingredient name and stores them in
     * the ingredient object.
     *
     * @param ingredient the name of the ingredient
     * @return a map of nutritional values and their corresponding amounts
     */
    public static Map<NutritionalValue, Double> getNutritionalValues(String ingredient) {
        Objects.requireNonNull(ingredient);
        if (ingredient.isBlank()) {
            throw new IllegalArgumentException("Ingredient name must not be empty");
        } 
        String nutritionalValueNames = String.join(", ",
                NutritionalValue.getAllValues().stream().map(Enum::name).toList());
        logger.info("Asking AI for nutrtional values of ingredient: " + ingredient);
        String result = callAPI("Wie viele der folgenden Nährwerte hat 100g " + ingredient + ": "
                + nutritionalValueNames + "? "
                + "Antworte nur mit den Werten, durch Komma getrennt. Wenn nicht vorhanden, antworte mit 0."
                + "Wenn es die Zutat nicht gibt, antworte mit 'Zutat nicht gefunden'.");
        if (result.toLowerCase().contains("zutat nicht gefunden")) {
            throw new IngredientNotFoundException("Unbekannte Zutat: " + ingredient);
        }
        logger.info("Found nutritional values");
        String[] parts = result.split(",");
        if (parts.length < NutritionalValue.getAllValues().size()) {
            throw new AIMalfunctionException("AI returned " + parts.length + " nutritional values, expected "
                    + NutritionalValue.getAllValues().size() + ": " + result);
        }
        Map<NutritionalValue, Double> nutritionalValues = new EnumMap<>(NutritionalValue.class);
        for (NutritionalValue nutritionalValueName : NutritionalValue.getAllValues()) {
            String nutritionalValueAsString = parts[nutritionalValueName.ordinal()].trim();
            try {
                double nutritionalValueAsDouble = Double.parseDouble(nutritionalValueAsString);
                nutritionalValues.put(nutritionalValueName, nutritionalValueAsDouble);
            } catch (NumberFormatException e) {
                throw new AIMalfunctionException("AI returned invalid nutritional value for "
                        + nutritionalValueName.name() + ": " + nutritionalValueAsString);
            }
        }
        return nutritionalValues;
    }

    /**
     * Gets the constituents (e.g., allergens) of a given ingredient.
     *
     * @param ingredient the ingredient to check
     * @return a list of constituents found in the ingredient
     */
    public static List<Constituent> getIngredientConstituents(String ingredient) {
        Objects.requireNonNull(ingredient);
        if (ingredient.isBlank()) {
            throw new IllegalArgumentException("Ingredient must not be empty");
        }
        String checkConstituents = String.join(", ", Constituent.getAllValues().stream().map(Enum::name).toList());
        logger.info("Asking AI for constituents of ingredient: " + ingredient);
        String result = callAPI("Hat " + ingredient + " folgende Allergene und Ernährungsformen: "
                + checkConstituents + "?"
                + "Antworte nur mit den gefundenen Stoffen, durch Komma getrennt. Wenn keine, antworte mit 'Keine'.");
        List<Constituent> constituents = new ArrayList<>();
        for (Constituent constituent : Constituent.getAllValues()) {
            if (result.toLowerCase().contains(constituent.name().toLowerCase())) {
                constituents.add(constituent);
            }
        }
        return constituents;
    }

    /**
     * Calls the AI API with the given prompt and returns the response.
     *
     * @param prompt the prompt to send to the API
     * @return the response from the API
     */
    private static String callAPI(String prompt) {
        String apiKey = NutritionManager.getInstance().getProfile().getOpenRouterKey();
        if (apiKey == null || apiKey.isBlank()) {
            logger.warning("OpenRouter API key missing for current profile.");
            throw new AIMalfunctionException("API key not found in profile or invalid");
        }

        String jsonPayload = new JSONObject()
                .put("model", API_MODEL)
                .put("messages", new JSONArray().put(new JSONObject()
                        .put("role", "user")
                        .put("content", prompt)))
                .toString();

        try {
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL_CHAT))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                    .build();

            HttpResponse<String> response = HTTP.send(request, HttpResponse.BodyHandlers.ofString());
            JSONObject json = new JSONObject(response.body());
            if (json.has(ERROR_KEYWORD)) {
                logger.log(Level.SEVERE, "AI API returned an error: {0}",
                        json.getJSONObject(ERROR_KEYWORD).getString(MESSAGE_KEYWORD));
                throw new AIMalfunctionException("AI API error: "
                        + json.getJSONObject(ERROR_KEYWORD).getString(MESSAGE_KEYWORD));
            }
            return json.getJSONArray("choices").getJSONObject(0).getJSONObject(MESSAGE_KEYWORD).getString("content");
        } catch (JSONException e) {
            throw new AIMalfunctionException("AI API returned an unexpected response", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AIMalfunctionException(e.getMessage(), e);
        } catch (IOException e) {
            throw new AIMalfunctionException(e.getMessage(), e);
        }
    }

    /**
     * Validates the provided OpenRouter API key by making a GET request to the key
     * validation endpoint.
     *
     * @param apiKey the API key to validate
     * @return true if the key is valid, false if not
     */
    public static boolean validateAPIKey(String apiKey) {
        Objects.requireNonNull(apiKey, "API key must not be null");
        if (apiKey.isBlank()) {
            return false;
        }
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL_VERIFY_KEY))
                    .header("Authorization", "Bearer " + apiKey)
                    .GET()
                    .build();
            return HTTP.send(request, HttpResponse.BodyHandlers.discarding()).statusCode() == 200;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AIMalfunctionException(e.getMessage(), e);
        } catch (IOException e) {
            throw new AIMalfunctionException(e.getMessage(), e);
        }
    }

    /**
     * Suggests new ingredient alternatives that do not contain the specified forbidden constituent.
     *
     * @param ingredient      the original ingredient containing the forbidden constituent
     * @param forbidden             the forbidden constituent to avoid in alternatives
     * @param amountInGrams   the amount in grams for each suggested alternative
     * @return a map of suggested ingredient names to their quantities in grams
     */
    public static Map<String, Double> getNewIngredientSuggestions(
            Ingredient ingredient,
            Set<Constituent> forbidden,
            double amountInGrams) {
        Objects.requireNonNull(ingredient, "Ingredient must not be null");
        Objects.requireNonNull(forbidden, "Forbidden constituent must not be null");
        String joinedForbidden = forbidden.stream()
                .map(Enum::name)
                .collect(Collectors.joining(", "));

        String prompt = """
            Die Zutat %s enthält unerwünschte Eigenschaften: %s.
            
            Regeln:
            1. Falls die unerwünschten Eigenschaften VEGAN oder VEGETARIAN enthalten,
            bedeutet dies, dass die Zutat nicht vegan bzw. vegetarisch ist,
            aber die Alternativen sollten vegan bzw. vegetarisch sein.
            2. Falls die unerwünschten Eigenschaften ein Allergen enthalten (z.B. GLUTEN, NUSS, LACTOSE),
            sollten die Alternativen diese Allergene nicht enthalten.
            
            Bitte schlage 3 geeignete Alternativen vor, die diesen Regeln entsprechen.
            
            Format:
            Name, Name2, ...
            
            Beispiel:
            Hafermilch, Reismilch, Sojajoghurt
            
            Regeln:
            - Antwort NUR in diesem Listenformat.
            - Umlaute als ae, oe, ue, ss.
            """.formatted(ingredient.getName(), joinedForbidden);

        logger.info("Asking AI for replacement of " + ingredient);
        String aiResponse = callAPI(prompt);
        logger.info("Found replacements");
        
        Map<String, Double> result = new HashMap<>();

        try {
            String[] items = aiResponse.split(",");
            for (String rawItem : items) {
                String name = rawItem.trim();
                if (!name.isBlank()) {
                    result.put(name, amountInGrams);
                    logger.info("Added " + name);
                }
            }

        } catch (Exception e) {
            throw new AIMalfunctionException("AI returned invalid ingredient suggestion format: " + aiResponse, e);
        }

        return result;
    }
}