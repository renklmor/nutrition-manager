package ch.zhaw.it.pm3.nutritionmanager.controller;

import ch.zhaw.it.pm3.nutritionmanager.exception.AIMalfunctionException;
import ch.zhaw.it.pm3.nutritionmanager.exception.IngredientNotFoundException;

/**
 * Abstract base class for recipe analysis handlers using the Template Method pattern.
 * Defines the skeleton of the analysis algorithm with error handling.
 */
public abstract class RecipeAnalysisTemplate {

    /**
     * Template method that defines the analysis workflow.
     *
     * @param recipeText the recipe text to analyze
     */
    public final void analyze(String recipeText) {
        try {
            doAnalysis(recipeText);
        } catch (AIMalfunctionException e) {
            handleAiError(e);
        } catch (IngredientNotFoundException e) {
            handleIngredientError(e);
        } finally {
            cleanup();
        }
    }

    /**
     * Performs the actual recipe analysis.
     *
     * @param recipeText the recipe text to analyze
     * @throws AIMalfunctionException if AI processing fails
     * @throws IngredientNotFoundException if an ingredient cannot be found
     */
    protected abstract void doAnalysis(String recipeText)
            throws AIMalfunctionException, IngredientNotFoundException;

    /**
     * Handles AI malfunction errors.
     *
     * @param e the AI malfunction exception
     */
    protected abstract void handleAiError(AIMalfunctionException e);

    /**
     * Handles ingredient not found errors.
     *
     * @param e the ingredient not found exception
     */
    protected abstract void handleIngredientError(IngredientNotFoundException e);

    /**
     * Performs cleanup operations after analysis.
     */
    protected abstract void cleanup();
}

