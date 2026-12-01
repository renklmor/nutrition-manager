package ch.zhaw.it.pm3.nutritionmanager.controller.command;

import java.util.Objects;

import ch.zhaw.it.pm3.nutritionmanager.controller.DialogueUtilityClass;
import ch.zhaw.it.pm3.nutritionmanager.controller.MainController;

/**
 * Command to analyze a recipe. Clears previous recipe info,
 * resets nutrition overview, shows the recipe info card,
 * and starts analysis if recipe text is provided.
 */
public class AnalyzeRecipeCommand implements Command {
    
    private final MainController controller;
    private final String recipeText;
    
    /**
     * Creates a new AnalyzeRecipeCommand.
     *
     * @param controller the main controller, must not be null
     * @param recipeText the recipe text to analyze, must not be null
     * @throws NullPointerException if controller or recipeText is null
     */
    public AnalyzeRecipeCommand(MainController controller, String recipeText) {
        this.controller = Objects.requireNonNull(controller, "Controller must not be null");
        this.recipeText = Objects.requireNonNull(recipeText, "Recipe text must not be null");
    }

    /**
     * Executes the recipe analysis command.
     */
    @Override
    public void execute() {
        controller.clearRecipeInfo();
        controller.resetNutritionOverview();
        controller.showRecipeInfoCard();
        if (recipeText.isEmpty()) {
            controller.displayRecipeInfo(DialogueUtilityClass.INFO_ENTER_RECIPE);
            return;
        }
        controller.startAnalysis(recipeText);
    }
}

