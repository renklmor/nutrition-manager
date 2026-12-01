package ch.zhaw.it.pm3.nutritionmanager.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.controller.observer.RecipeObserver;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;


/**
 * Singleton class that manages nutrition-related operations,
 * including user profiles and recipe analysis.
 */
public final class NutritionManager {
    private static final Logger logger = Logger.getLogger(NutritionManager.class.getName());

    private static NutritionManager instance;

    @Setter
    @NonNull
    private Profile profile;
    @Getter
    private Recipe currentRecipe;

    private final List<RecipeObserver> recipeObservers = new ArrayList<>();

    /**
     * Private constructor to prevent instantiation of the NutritionManager class.
     * This constructor is typically used in singleton pattern implementations
     * or utility classes that should not be instantiated.
     */
    private NutritionManager() {

    }

    /**
     * Returns the singleton instance of NutritionManager.
     * Creates a new instance if none exists.
     *
     * @return the singleton NutritionManager instance
     */
    public static NutritionManager getInstance() {
        if (instance == null) {
            instance = new NutritionManager();
        }
        return instance;
    }

    /**
     * Clears the singleton instance by setting it to null.
     * This method is typically used for testing purposes to reset the singleton state.
     */
    public static void clear() {
        instance = null;
    }

    /**
     * Get the Profile.
     *
     * @return the Profile
     */
    public Profile getProfile() {
        Objects.requireNonNull(profile, "Profile not initialized");
        return profile;
    }

    /**
     * Sets a new Recipe.
     *
     * @param newRecipe the new Recipe to set
     */
    public void setRecipe(Recipe newRecipe) {
        Objects.requireNonNull(newRecipe, "Recipe cannot be null");
        this.currentRecipe = newRecipe;
        notifyRecipeObservers(newRecipe);
    }

    /**
     * Adds a recipe observer to the list of observers.
     *
     * @param observer the observer to be added; must not be null
     * @throws NullPointerException if the observer is null
     */
    public void addRecipeObserver(RecipeObserver observer) {
        Objects.requireNonNull(observer, "Observer cannot be null");
        recipeObservers.add(observer);
    }

    /**
     * Analyzes a recipe against a user profile.
     *
     * @param recipeText the recipe text to analyze
     * @return the analyzed Recipe object
     */
    public Recipe analyzeRecipe(String recipeText) {
        logger.info("Analyzing Recipe in NutMan");
        currentRecipe = new Recipe(recipeText);
        Map<String, Double> ingredientMap = AIUtility.getIngredientsFromRecipeText(recipeText);
        fillIngredientMap(ingredientMap);
        notifyRecipeObservers(currentRecipe);
        return currentRecipe;
    }

    /**
     * Fills the current recipe with ingredients from the provided map.
     * Skips null or empty ingredient names and normalizes names by trimming whitespace.
     * Asks the foodbible if the ingredient is already present.
     *
     * @param ingredientMap map of ingredient names to quantities
     */
    private void fillIngredientMap(Map<String, Double> ingredientMap) {
        if (ingredientMap == null || ingredientMap.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Double> entry : ingredientMap.entrySet()) {
            String normalizedName = entry.getKey() == null ? "" : entry.getKey().trim();
            if (normalizedName.isEmpty()) {
                continue;
            }
            Ingredient ingredient = FoodBible.getOrAddIngredient(normalizedName);
            currentRecipe.addIngredient(ingredient, entry.getValue());
        }
    }

    /**
     * Formats a quantity, removing .0 for whole numbers and trimming unnecessary
     * trailing zeros for decimal values while preserving precision.
     *
     * @param quantity the quantity to format; must not be null
     * @return formatted quantity string
     */
    private static String formatQuantity(Double quantity) {
        Objects.requireNonNull(quantity, "Quantity cannot be null");
        BigDecimal bd = BigDecimal.valueOf(quantity).stripTrailingZeros();
        return bd.toPlainString();
    }

    /**
     * Formats a Recipe's ingredients into a unified string representation.
     *
     * @param recipe the recipe to format
     * @return formatted string of ingredients
     */
    public static String formatRecipeToString(Recipe recipe) {
        Objects.requireNonNull(recipe, "Recipe cannot be null");
        List<String> formattedIngredients = new ArrayList<>();
        for (Map.Entry<Ingredient, Double> entry : recipe.getIngredientMap().entrySet()) {
            String formattedQuantity = formatQuantity(entry.getValue());
            if ("0".equals(formattedQuantity)) {
                formattedIngredients.add(entry.getKey().getName());
            } else {
                formattedIngredients.add(formattedQuantity + " g " + entry.getKey().getName());
            }
        }
        return String.join("\n", formattedIngredients);
    }

    /**
     * Formats text for display by splitting into lines and removing empty lines.
     * Splits the input text by newline characters, trims each line, and filters out empty lines.
     *
     * @param text the text to format (can be null or blank)
     * @return a list of non-empty trimmed lines, or an empty list if text is null or blank
     */
    public static List<String> displayResults(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        List<String> formattedLines = new ArrayList<>();
        String[] lines = text.split("\n");
        for (String line : lines) {
            String trimmedLine = line.trim();
            if (!trimmedLine.isEmpty()) {
                formattedLines.add(trimmedLine);
            }
        }
        return formattedLines;
    }

    /**
     * Notifies all registered recipe observers about a change in the given recipe.
     * If an exception occurs while notifying an observer, it logs a warning message.
     *
     * @param recipe the recipe that has changed and needs to be communicated to observers
     */
    private void notifyRecipeObservers(Recipe recipe) {
        for (RecipeObserver observer : recipeObservers) {
            observer.onRecipeChanged(recipe);
        }
    }

    /**
     * Checks if an ingredient conflicts with the user's nutritional profile.
     *
     * @param ingredient the ingredient to check
     * @return true if the ingredient conflicts with the profile, false otherwise
     */
    public boolean isConflictingIngredient(Ingredient ingredient) {
        Set<Constituent> profileConstituents = getProfile().getSelectedConstituents();
        Set<Constituent> ingredientConstituents = ingredient.getConstituents();

        for (Constituent profileConstituent : profileConstituents) {
            if ((profileConstituent == Constituent.VEGAN
                    && !ingredientConstituents.contains(Constituent.VEGAN))
                    || (profileConstituent == Constituent.VEGETARIAN
                    && !ingredientConstituents.contains(Constituent.VEGETARIAN))
                    || (profileConstituent != Constituent.VEGAN
                    && profileConstituent != Constituent.VEGETARIAN
                    && ingredientConstituents.contains(profileConstituent))) {
                return true;
            }
        }
        return false;
    }
}