package ch.zhaw.it.pm3.nutritionmanager.model;

import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.exception.IngredientNotFoundException;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Represents a recipe with ingredients and their quantities.
 */
@EqualsAndHashCode
public class Recipe {
    private static final Logger logger = Logger.getLogger(Recipe.class.getName());
    @Getter
    private final String originalText;
    private final Map<Ingredient, Double> ingredients;


    /**
     * Constructor with parameters.
     *
     * @param originalText the original recipe text
     */
    public Recipe(String originalText) {
        Objects.requireNonNull(originalText, "Original text cannot be null.");
        if (Objects.equals(originalText, "")) {
            throw new IllegalArgumentException("Original text cannot be empty.");
        }
        this.originalText = originalText;
        this.ingredients = new HashMap<>();
    }


    /**
     * Adds an ingredient to the recipe.
     *
     * @param ingredient the ingredient to add
     * @param quantity   the quantity of the ingredient
     */
    public final void addIngredient(Ingredient ingredient, double quantity) {
        Objects.requireNonNull(ingredient);
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be non-negative");
        }

        if (ingredients.containsKey(ingredient)) {
            quantity += ingredients.get(ingredient);
        }
        
        ingredients.put(ingredient, quantity);
    }

    /**
     * Removes an ingredient from the recipe.
     *
     * @param ingredient the ingredient to remove
     */
    public void removeIngredient(Ingredient ingredient) {
        Objects.requireNonNull(ingredient, "Ingredient cannot be null.");
        if (!ingredients.containsKey(ingredient)) {
            throw new IngredientNotFoundException("Ingredient not found in the recipe.");
        }
        ingredients.remove(ingredient);
    }

    /**
     * Replaces an ingredient in the recipe with another ingredient.
     * The quantity of the old ingredient is transferred to the new one.
     *
     * @param oldIngredient the ingredient to replace
     * @param newIngredient the new ingredient
     * @param quantity      the quantity of the new ingredient
     */
    public void replaceIngredient(Ingredient oldIngredient, Ingredient newIngredient, double quantity) {
        Objects.requireNonNull(oldIngredient, "Old ingredient cannot be null.");
        Objects.requireNonNull(newIngredient, "New ingredient cannot be null.");

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if (oldIngredient.equals(newIngredient)) {
            throw new IllegalArgumentException("Old and new ingredients must be different.");
        }

        if (!ingredients.containsKey(oldIngredient)) {
            throw new IngredientNotFoundException("Ingredient "
                    + oldIngredient.getName() + " not found in the recipe.");
        }
        removeIngredient(oldIngredient);
        addIngredient(newIngredient, quantity);
    }

    /**
     * Retrieves an unmodifiable set of ingredients used in the recipe.
     *
     * @return a set containing the ingredients.
     */
    public Set<Ingredient> getIngredientKeySet() {
        return Collections.unmodifiableSet(ingredients.keySet());
    }

    /**
     * Retrieves an unmodifiable copy of the set of constituents.
     *
     * @return an unmodifiable set of constituents
     */
    public Set<Constituent> getConstituents() {
        return Collections.unmodifiableSet(aggregateConstituents());
    }

    /**
     * Retrieves an unmodifiable view of the ingredient map.
     * 

     * @return a map of ingredients and their corresponding quantities
     */
    public Map<Ingredient, Double> getIngredientMap() {
        return Collections.unmodifiableMap(ingredients);
    }

    /**
     * Calculates the total nutritional values for this recipe by summing each
     * ingredient's contribution.
     *
     * @return a mutable {@link java.util.Map} mapping each {@link NutritionalValue} to the aggregated total amount
     *     for the whole recipe (in the same units as the ingredient-level values)
     */
    public Map<NutritionalValue, Double> calculateNutritionalValues() {
        logger.log(Level.INFO, "Calculation nutritional values for recipe:\n{0}", originalText);
        if (ingredients.isEmpty()) {
            return NutritionalValue.getAllValues().stream()
                    .collect(HashMap::new, (map, value) -> map.put(value, 0.0), HashMap::putAll);
        }
        Map<NutritionalValue, Double> nutValMap = new EnumMap<>(NutritionalValue.class);
        for (Map.Entry<Ingredient, Double> entry : ingredients.entrySet()) {
            Ingredient ingredient = entry.getKey();
            Double quantity = entry.getValue();
            Map<NutritionalValue, Double> scaledNutValMap = ingredient.scaledNutritionalValues(quantity);
            for (NutritionalValue nutValue : NutritionalValue.getAllValues()) {
                double current = nutValMap.getOrDefault(nutValue, 0.0);
                double add = scaledNutValMap.getOrDefault(nutValue, 0.0);
                nutValMap.put(nutValue, current + add);
            }
        }
        return nutValMap;
    }

    /**
     * Returns the total nutritional values formatted with units as strings.
     * Example: CALORIES -> "123 kcal", FAT -> "4 g"
     *
     * @return map of nutritional value -> formatted string with unit
     */
    public Map<NutritionalValue, String> getTotalNutritionalValues() {
        Map<NutritionalValue, Double> values = calculateNutritionalValues();
        Map<NutritionalValue, String> formatted = new EnumMap<>(NutritionalValue.class);
        for (NutritionalValue nv : NutritionalValue.getAllValues()) {
            double v = values.getOrDefault(nv, 0.0);
            long rounded = Math.round(v);
            String unit = NutritionalValue.getUnit(nv);
            formatted.put(nv, rounded + " " + unit);
        }
        return formatted;
    }

    /**
     * Calculates the daily intake percentages for each nutritional value based on the provided profile.
     * Uses personalized daily calorie needs from the profile and standard recommended values for other nutrients.
     * If the profile is incomplete and cannot calculate BMR, uses a standard daily calorie value (2000 kcal).
     *
     * @param profile the user profile to calculate daily intake percentages against
     * @return a map of nutritional value -> percentage of daily intake (0-100+)
     */
    public Map<NutritionalValue, Double> calculateDailyIntakePercentages(Profile profile) {
        Objects.requireNonNull(profile, "Profile cannot be null");
        Map<NutritionalValue, Double> recipeValues = calculateNutritionalValues();
        Map<NutritionalValue, Double> percentages = new EnumMap<>(NutritionalValue.class);

        double dailyCalories;
        try {
            dailyCalories = profile.calculateDailyCalorieNeeds();
        } catch (IllegalStateException e) {
            logger.log(Level.WARNING, "Profile incomplete, using standard daily calorie value: {0}", e.getMessage());
            dailyCalories = 2000.0; 
        }
        
        double dailyProtein = getStandardDailyIntake(NutritionalValue.PROTEIN);
        double dailyFat = getStandardDailyIntake(NutritionalValue.FAT);
        double dailyCarbs = getStandardDailyIntake(NutritionalValue.CARBOHYDRATES);
        double dailySugar = getStandardDailyIntake(NutritionalValue.SUGAR);
        double dailyFiber = getStandardDailyIntake(NutritionalValue.FIBER);

        double calories = recipeValues.getOrDefault(NutritionalValue.CALORIES, 0.0);
        percentages.put(NutritionalValue.CALORIES, dailyCalories > 0 ? (calories / dailyCalories) * 100.0 : 0.0);

        double protein = recipeValues.getOrDefault(NutritionalValue.PROTEIN, 0.0);
        percentages.put(NutritionalValue.PROTEIN, dailyProtein > 0 ? (protein / dailyProtein) * 100.0 : 0.0);

        double fat = recipeValues.getOrDefault(NutritionalValue.FAT, 0.0);
        percentages.put(NutritionalValue.FAT, dailyFat > 0 ? (fat / dailyFat) * 100.0 : 0.0);

        double carbs = recipeValues.getOrDefault(NutritionalValue.CARBOHYDRATES, 0.0);
        percentages.put(NutritionalValue.CARBOHYDRATES, dailyCarbs > 0 ? (carbs / dailyCarbs) * 100.0 : 0.0);

        double sugar = recipeValues.getOrDefault(NutritionalValue.SUGAR, 0.0);
        percentages.put(NutritionalValue.SUGAR, dailySugar > 0 ? (sugar / dailySugar) * 100.0 : 0.0);

        double fiber = recipeValues.getOrDefault(NutritionalValue.FIBER, 0.0);
        percentages.put(NutritionalValue.FIBER, dailyFiber > 0 ? (fiber / dailyFiber) * 100.0 : 0.0);

        return percentages;
    }

    /**
     * Returns the standard daily recommended intake for a given nutritional value.
     * These are general recommendations for an average adult.
     *
     * @param nutritionalValue the nutritional value to get the daily intake for
     * @return the standard daily recommended intake in the appropriate unit
     */
    protected static double getStandardDailyIntake(NutritionalValue nutritionalValue) {
        return switch (nutritionalValue) {
            case PROTEIN, SUGAR -> 50.0;
            case FAT -> 70.0; 
            case CARBOHYDRATES -> 260.0;
            case FIBER -> 30.0;
            case CALORIES -> 0.0; 
        };
    }


    private Set<Constituent> aggregateConstituents() {
        logger.log(Level.FINE, "Aggregating constituents of recipe");
        Set<Constituent> constituents = new HashSet<>();
        for (Ingredient ingredient : ingredients.keySet()) {
            constituents.addAll(ingredient.getConstituents());
        }
        return constituents;
    }
}