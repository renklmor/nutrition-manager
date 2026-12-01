package ch.zhaw.it.pm3.nutritionmanager.controller.command;

import java.util.Objects;

import ch.zhaw.it.pm3.nutritionmanager.controller.DialogueUtilityClass;
import ch.zhaw.it.pm3.nutritionmanager.controller.MainController;
import ch.zhaw.it.pm3.nutritionmanager.exception.AIMalfunctionException;
import ch.zhaw.it.pm3.nutritionmanager.model.FoodBible;
import ch.zhaw.it.pm3.nutritionmanager.model.Ingredient;
import ch.zhaw.it.pm3.nutritionmanager.model.NutritionManager;
import ch.zhaw.it.pm3.nutritionmanager.model.Recipe;
import javafx.application.Platform;

/**
 * Command to replace an ingredient in a recipe.
 */
public class ReplaceIngredientCommand implements Command {
    
    private final MainController controller;
    private final Ingredient oldIngredient;
    private final String newName;
    private final double grams;
    
    /**
     * Creates a new ReplaceIngredientCommand.
     *
     * @param controller the main controller, must not be null
     * @param oldIngredient the ingredient to replace, must not be null
     * @param newName the name of the new ingredient, must not be null or empty
     * @param grams the quantity in grams, must be positive
     * @throws NullPointerException if controller, oldIngredient, or newName is null
     * @throws IllegalArgumentException if newName is empty or grams is not positive
     */
    public ReplaceIngredientCommand(MainController controller, Ingredient oldIngredient, 
                                     String newName, double grams) {
        this.controller = Objects.requireNonNull(controller, "Controller must not be null");
        this.oldIngredient = Objects.requireNonNull(oldIngredient, "Old ingredient must not be null");
        this.newName = Objects.requireNonNull(newName, "New ingredient name must not be null");
        if (newName.trim().isEmpty()) {
            throw new IllegalArgumentException("New ingredient name must not be empty");
        }
        if (grams <= 0) {
            throw new IllegalArgumentException("Grams must be positive, got: " + grams);
        }
        this.grams = grams;
    }

    /**
     * Executes the ingredient replacement command.
     * Replaces the old ingredient with the new one in the current recipe,
     * updates the UI, and handles any AI malfunctions.
     */
    @Override
    public void execute() {
        try {
            Ingredient newIngredient = FoodBible.getOrAddIngredient(newName);
            Recipe recipe = NutritionManager.getInstance().getCurrentRecipe();
            recipe.replaceIngredient(oldIngredient, newIngredient, grams);
            NutritionManager.getInstance().setRecipe(recipe);
            Platform.runLater(() -> {
                controller.showRecipeInfo(recipe);
                controller.showConstituents(recipe);
                controller.showConflictingIngredients(recipe);
                controller.showNutritionalValues(recipe);
            });
            controller.clearIngredientSuggestionGrid();
        } catch (AIMalfunctionException ex) {
            controller.clearIngredientSuggestionGrid();
            String errorMessage = DialogueUtilityClass.ERROR_INGREDIENT_REPLACEMENT + ex.getMessage();
            controller.showIngredientReplacementError(errorMessage);
        }
    }
}

