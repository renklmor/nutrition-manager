package ch.zhaw.it.pm3.nutritionmanager.dao;

import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.model.Ingredient;
import com.fasterxml.jackson.core.type.TypeReference;

/**
 * DAO for loading and saving Ingredient data using JSON persistence.
 */
public class IngredientDao {
    private static final Logger logger = Logger.getLogger(IngredientDao.class.getName());
    private final JsonAccessor json = new JsonAccessor();
    // Overridable so tests never touch the real ingredient cache.
    private static final String INGREDIENTS_JSON_PATH =
            System.getProperty("nutritionmanager.ingredients", "data/ingredients/ingredients.json");

    /**
     * Loads all ingredients from the default JSON location.
     *
     * @return list of ingredients
     * @throws IOException if reading the file fails
     */
    public List<Ingredient> load() throws IOException {
        logger.info("Loading ingredients.json");
        List<Ingredient> ingredients = json.load(INGREDIENTS_JSON_PATH, new TypeReference<List<Ingredient>>() {});
        logger.info("ingredients.json have been loaded");
        return ingredients;
    }

    /**
     * Saves all ingredients to the default JSON location.
     *
     * @param ingredients list of ingredients to write
     * @throws IOException if writing to the file fails
     */
    public void save(List<Ingredient> ingredients) throws IOException {
        json.save(INGREDIENTS_JSON_PATH, ingredients);
    }
}
