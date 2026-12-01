package ch.zhaw.it.pm3.nutritionmanager.controller.observer;

import ch.zhaw.it.pm3.nutritionmanager.model.Recipe;

/**
 * Observer interface for recipe changes.
 */
public interface RecipeObserver {

    /**
     * Called when a recipe is changed.
     *
     * @param recipe the updated recipe
     */
    void onRecipeChanged(Recipe recipe);
}