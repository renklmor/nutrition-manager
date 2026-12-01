package ch.zhaw.it.pm3.nutritionmanager.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;

import java.util.List;
import java.util.Map;
import java.util.Set;

import ch.zhaw.it.pm3.nutritionmanager.controller.observer.RecipeObserver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

/**
 * Unit tests for the NutritionManager class.
 */
class NutritionManagerTest {

    private NutritionManager nutMan = NutritionManager.getInstance();
    private MockedStatic<AIUtility> aiUtilityMock;

    @BeforeEach
    void setup() {
        aiUtilityMock = Mockito.mockStatic(AIUtility.class);
    }

    @AfterEach
    void tearDown() {
        aiUtilityMock.close();
        NutritionManager.clear();
    }

    @Test
    @DisplayName("Test singleton instance")
    void testGetInstance() {
        NutritionManager anotherInstance = NutritionManager.getInstance();
        assertEquals(nutMan, anotherInstance, "getInstance should return the same instance");
    }

    @Test
    @DisplayName("Test getProfile and setProfile")
    void testSetAndGetProfile() {
        Profile mockProfile = mock(Profile.class);
        nutMan.setProfile(mockProfile);
        assertEquals(mockProfile, nutMan.getProfile(), "getProfile should return the set Profile");
    }

    @Test
    @DisplayName("Test getProfile with null")
    void testGetProfileWithNull() {
        assertThrows(NullPointerException.class, () -> nutMan.getProfile(),
                "getProfile should throw NullPointerException when profile is not set");
    }

    @Test
    @DisplayName("Test getProfile with null")
    void testSetProfileWithNull() {
        assertThrows(NullPointerException.class, () -> nutMan.setProfile(null),
                "setProfile should throw NullPointerException when profile is null");
    }

    @Test
    @DisplayName("Test setRecipe and getCurrentRecipe")
    void testSetAndGetCurrentRecipe() {
        Recipe mockRecipe = mock(Recipe.class);
        nutMan.setRecipe(mockRecipe);
        assertEquals(mockRecipe, nutMan.getCurrentRecipe(), "getCurrentRecipe should return the set Recipe");
    }

    @Test
    @DisplayName("Test setRecipe with null")
    void testSetRecipeWithNull() {
        assertThrows(NullPointerException.class, () -> nutMan.setRecipe(null),
                "setRecipe should throw NullPointerException when recipe is null");
    }

    @Test
    @DisplayName("Test getCurrentRecipe when no recipe is set")
    void testGetCurrentRecipeWhenNotSet() {
        assertEquals(null, nutMan.getCurrentRecipe(),
                "getCurrentRecipe should return null when no recipe is set");
    }

    @Test
    @DisplayName("Analyze with invalid text rejected by AIUtility – should throw IllegalArgumentException")
    void testAnalyzeRecipeRejected() {
        aiUtilityMock.when(() -> AIUtility.getIngredientsFromRecipeText("🍕🚀"))
                .thenThrow(new IllegalArgumentException("Rezept Text abgelehnt."));
        assertThrows(IllegalArgumentException.class, () -> nutMan.analyzeRecipe("🍕🚀"),
                "Rejected recipe text should throw IllegalArgumentException.");
        aiUtilityMock.verify(() -> AIUtility.getIngredientsFromRecipeText("🍕🚀"), times(1));
    }

    @Test
    @DisplayName("Test testAddRecipeObserver with valid observer")
    void testAddRecipeObserver() {
        RecipeObserver mockObserver = mock(RecipeObserver.class);
        nutMan.addRecipeObserver(mockObserver);
        nutMan.setRecipe(new Recipe("Recipe"));
        Mockito.verify(mockObserver, times(1)).onRecipeChanged(nutMan.getCurrentRecipe());
    }

    @Test
    @DisplayName("Test addRecipeObserver with null observer")
    void testAddRecipeObserverWithNull() {
        assertThrows(NullPointerException.class, () -> nutMan.addRecipeObserver(null),
                "addRecipeObserver should throw NullPointerException when observer is null");
    }

    @Test
    @DisplayName("Analyze with valid text accepted by AIUtility")
    void testAnalyzeRecipeAccepted() {
        String recipeText = "2 eggs, 100g flour, 200ml milk";
        aiUtilityMock.when(() -> AIUtility.getIngredientsFromRecipeText(recipeText))
                .thenReturn(Map.of("Eier", 2.0));
        Recipe analyzedRecipe = nutMan.analyzeRecipe(recipeText);
        assertEquals(1, analyzedRecipe.getIngredientMap().size(),
                "analyzeRecipe should return Recipe with correct map");
        aiUtilityMock.verify(() -> AIUtility.getIngredientsFromRecipeText(recipeText), times(1));
    }

    @Test
    @DisplayName("Tests formatRecipeToString method")
    void testFormatRecipeToString() {
        Recipe recipe = new Recipe("Recipe");
        recipe.addIngredient(new Ingredient("Eier"), 0.0);
        recipe.addIngredient(new Ingredient("Mehl"), 100.0);
        String formatted = NutritionManager.formatRecipeToString(recipe);
        String expected = "100 g Mehl\n"
                + "Eier";
        assertEquals(expected, formatted, "formatRecipeToString should return correctly formatted string");
    }

    @Test
    @DisplayName("Tests formatRecipeToString with empty recipe")
    void testFormatRecipeWithNull() {
        Recipe recipe = new Recipe("Recipe");
        String formatted = NutritionManager.formatRecipeToString(recipe);
        String expected = "";
        assertEquals(expected, formatted, "formatRecipeToString should return empty string for empty recipe");
    }

    @Test
    @DisplayName("displayResults trims lines and removes empty lines")
    void testDisplayResultsTrimsAndRemovesEmptyLines() {
        String input = "  first line  \n\n  second line \n   \nthird line\n";
        List<String> res = NutritionManager.displayResults(input);
        assertEquals(3, res.size(), "displayResults should return three non-empty lines");
        assertEquals("first line", res.get(0), "first line should be trimmed correctly");
        assertEquals("second line", res.get(1), "second line should be trimmed correctly");
        assertEquals("third line", res.get(2), "third line should be trimmed correctly");
    }

    @Test
    @DisplayName("displayResults returns empty list for null or blank input")
    void testDisplayResultsNullOrBlank() {
        List<String> r1 = NutritionManager.displayResults(null);
        assertTrue(r1.isEmpty(), "displayResults(null) should return empty list");
        List<String> r2 = NutritionManager.displayResults("   \n  ");
        assertTrue(r2.isEmpty(), "displayResults(blank) should return empty list");
    }

    @Test
    @DisplayName("isConflictingIngredient returns true when profile forbids an ingredient")
    void testIsConflictingIngredientTrue() {
        Profile p = new Profile();
        p.setSelectedConstituents(Set.of(Constituent.GLUTEN));
        nutMan.setProfile(p);

        Ingredient bread = new Ingredient("Bread");
        bread.addConstituent(Constituent.GLUTEN);
        assertTrue(nutMan.isConflictingIngredient(bread),
                "Ingredient containing GLUTEN should conflict when profile selects GLUTEN");
    }

    @Test
    @DisplayName("isConflictingIngredient returns false when profile constraints are satisfied")
    void testIsConflictingIngredientFalse() {
        Profile p = new Profile();
        p.setSelectedConstituents(Set.of(Constituent.VEGAN));
        nutMan.setProfile(p);

        Ingredient tofu = new Ingredient("Tofu");
        tofu.addConstituent(Constituent.VEGAN);
        assertFalse(nutMan.isConflictingIngredient(tofu),
                "Ingredient that matches dietary preference VEGAN should not conflict");
    }

    @Test
    @DisplayName("isConflictingIngredient returns false when profile has no selected constituents")
    void testIsConflictingIngredientWithEmptyProfile() {
        Profile p = new Profile();
        p.setSelectedConstituents(Set.of());
        nutMan.setProfile(p);

        Ingredient water = new Ingredient("Water");
        assertFalse(nutMan.isConflictingIngredient(water),
                "Empty profile should not mark ingredient as conflicting");
    }

    @Test
    @DisplayName("isConflictingIngredient returns false when profile contains allergen but ingredient does not")
    void testIsConflictingIngredientNoAllergenPresent() {
        Profile p = new Profile();
        p.setSelectedConstituents(Set.of(Constituent.GLUTEN));
        nutMan.setProfile(p);

        Ingredient rice = new Ingredient("Rice");
        assertFalse(nutMan.isConflictingIngredient(rice),
                "Ingredient without allergen should not be conflicting");
    }

    @Test
    @DisplayName("isConflictingIngredient returns true when profile requires VEGAN and ingredient is non-vegan")
    void testIsConflictingIngredientVeganMissing() {
        Profile p = new Profile();
        p.setSelectedConstituents(Set.of(Constituent.VEGAN));
        nutMan.setProfile(p);

        Ingredient cheese = new Ingredient("Cheese");
        cheese.addConstituent(Constituent.LACTOSE);
        assertTrue(nutMan.isConflictingIngredient(cheese),
                "Non-vegan ingredient should conflict with a vegan profile");
    }

    @Test
    @DisplayName("isConflictingIngredient returns true when profile requires VEGETARIAN and ingredient is not")
    void testIsConflictingIngredientVegetarianMissing() {
        Profile p = new Profile();
        p.setSelectedConstituents(Set.of(Constituent.VEGETARIAN));
        nutMan.setProfile(p);

        Ingredient bacon = new Ingredient("Bacon");
        bacon.addConstituent(Constituent.NUTS);
        assertTrue(nutMan.isConflictingIngredient(bacon),
                "Non-vegetarian ingredient should conflict with a vegetarian profile");
    }

    @Test
    @DisplayName("isConflictingIngredient returns false when profile requires VEGETARIAN and ingredient is vegetarian")
    void testIsConflictingIngredientVegetarianPresent() {
        Profile p = new Profile();
        p.setSelectedConstituents(Set.of(Constituent.VEGETARIAN));
        nutMan.setProfile(p);

        Ingredient veggie = new Ingredient("VeggiePatty");
        veggie.addConstituent(Constituent.VEGETARIAN);
        assertFalse(nutMan.isConflictingIngredient(veggie),
                "Vegetarian ingredient should not conflict with vegetarian profile");
    }

}