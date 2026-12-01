package ch.zhaw.it.pm3.nutritionmanager.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.dao.IngredientDao;
import ch.zhaw.it.pm3.nutritionmanager.exception.IngredientNotFoundException;

/**
 * Repository class for managing ingredient information.
 */
public final class FoodBible {
    private static final Logger logger = Logger.getLogger(FoodBible.class.getName());

    static final List<Ingredient> ingredients = new ArrayList<>();
    private static boolean loadFailed;
    private static final String PLURALREGEX = "(en|er|s|n|e){0,1}$";
    private static final IngredientDao dao = new IngredientDao();

    // Static initializer: load existing ingredients from storage on class load
    static {
        try {
            ingredients.addAll(dao.load());
        } catch (IOException e) {
            logger.log(Level.WARNING, "Something went wrong: {0} ", e.getMessage());
            loadFailed = true;
        }
    }

    /**
     * Private constructor to prevent instantiation.
     */
    private FoodBible() {
        // Private constructor to prevent instantiation
    }

    /**
     * Gets an ingredient by name, adding it if it doesn't exist.
     * If the ingredient doesn't exist, it will be created with nutritional values
     * and constituents fetched from AIUtility.
     *
     * @param name the name of the ingredient
     * @return the ingredient
     */
    public static Ingredient getOrAddIngredient(String name) {
        logger.log(Level.FINE, "Fetching ingredient: {0}", name);
        Objects.requireNonNull(name, "name cannot be null");
        if (name.isBlank()) {
            throw new IllegalArgumentException("name cannot be empty or blank");
        }
        try {
            return new Ingredient(getIngredientByName(name));
        } catch (IngredientNotFoundException e) {
            logger.log(Level.FINEST, "Exception details: ", e);

            String normalizedName = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
            Map<NutritionalValue, Double> nutritionMap = AIUtility.getNutritionalValues(normalizedName);
            List<Constituent> constituentList = AIUtility.getIngredientConstituents(normalizedName);
            Ingredient ingredient = new Ingredient(normalizedName, nutritionMap, new HashSet<>(constituentList));

            return addIngredient(ingredient);
        }
    }

    /**
     * Retrieves an ingredient by its name using regex matching to account for plural forms.
     *
     * @param name the name of the ingredient
     * @return the ingredient if found
     * @throws IngredientNotFoundException if the ingredient is not found
     */
    private static Ingredient getIngredientByName(String name) {
        logger.info("Searching for ingredient " + name);
        String ingredientRegex = name.toLowerCase() + PLURALREGEX;
        for (Ingredient ingredient : ingredients) {
            if (ingredient.getName().toLowerCase().matches(ingredientRegex)) {
                return ingredient;
            }
        }
        logger.log(Level.WARNING, "Ingredient not found: {0}", name);
        throw new IngredientNotFoundException("Ingredient not found in FoodBible.");
    }

    /**
     * Adds the provided {@link Ingredient} to the food bible and persists the updated
     * collection to JSON storage.
     *
     * @param ingredient the ingredient to add (must be fully initialized)
     * @return a defensive copy of the added {@link Ingredient}
     */
    private static Ingredient addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
        logger.log(Level.INFO, "Added new ingredient: {0}", ingredient.getName());
        try {
            dao.save(ingredients);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Failed to store ingredients to JSON: {0}", e.getMessage());
        }
        return new Ingredient(ingredient);
    }

    /**
     * Clears all ingredients from the food bible.
     * This method removes all ingredients from the internal list.
     * Used only for testing.
     */
    public static void clear() {
        ingredients.clear();
    }

    /**
     * Checks if the FoodBible failed to load from JSON.
     *
     * @return true if loading failed, false otherwise
     */
    public static boolean hasLoadFailed() {
        return loadFailed;
    }

}