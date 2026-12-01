package ch.zhaw.it.pm3.nutritionmanager.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;

import ch.zhaw.it.pm3.nutritionmanager.exception.IngredientNotFoundException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

/**
 * Unit tests for the Recipe class.
 * Test coverage follows the test concept specification.
 */
@DisplayName("Recipe Class Unit Tests")
class RecipeTest {

    private Ingredient sugar;
    private Ingredient flour;
    private Recipe defaultRecipe;
    private MockedStatic<FoodBible> foodBibleMock;

    @BeforeEach
    void setUp() {
        sugar = new Ingredient("Zucker");
        flour = new Ingredient("Mehl");
        foodBibleMock = Mockito.mockStatic(FoodBible.class);
        foodBibleMock.when(() -> FoodBible.getOrAddIngredient(Mockito.anyString()))
                .thenAnswer(invocation -> new Ingredient((String) invocation.getArgument(0)));
        Ingredient tomato = new Ingredient("Tomate");
        tomato.addNutritionalValue(NutritionalValue.CALORIES, 20.0);
        tomato.addNutritionalValue(NutritionalValue.PROTEIN, 1.0);
        Ingredient cheese = new Ingredient("Käse");
        cheese.addNutritionalValue(NutritionalValue.CALORIES, 400.0);
        cheese.addNutritionalValue(NutritionalValue.PROTEIN, 25.0);
        defaultRecipe = new Recipe("Salat");
        defaultRecipe.addIngredient(tomato, 200.0);
        defaultRecipe.addIngredient(cheese, 50.0);
    }

    @AfterEach
    void tearDown() {
        foodBibleMock.close();
    }

    @Test
    @DisplayName("Constructor with valid recipe text – should correctly parse and store ingredients")
    void testConstructorValid() {
        Recipe recipe = new Recipe("Rezept Text");
        assertNotNull(recipe, "Recipe instance should not be null after creation.");
        assertEquals("Rezept Text", recipe.getOriginalText(), "Original text should be stored correctly.");
    }

    @Test
    @DisplayName("Constructor with empty text – should throw IllegalArgumentException")
    void testConstructorEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new Recipe(""),
                "Empty recipe text should throw IllegalArgumentException.");
    }

    @Test
    @DisplayName("Constructor with null text – should throw NullPointerException")
    void testConstructorNull() {
        assertThrows(NullPointerException.class, () -> new Recipe(null),
                "Null recipe text should throw NullPointerException.");
    }

    @Test
    @DisplayName("Add valid ingredient – should correctly add it to the map with given quantity")
    void testAddIngredientValid() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(sugar, 100.0);
        assertEquals(1, recipe.getIngredientMap().size(),
                "Ingredient map should contain one entry after adding an ingredient.");
        assertEquals(100.0, recipe.getIngredientMap().get(sugar),
                "Ingredient amount should match the added quantity.");
    }

    @Test
    @DisplayName("Add same ingredient twice – should sum the quantities")
    void testAddIngredientAlreadyExists() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(sugar, 100.0);
        recipe.addIngredient(sugar, 50.0);
        assertEquals(150.0, recipe.getIngredientMap().get(sugar),
                "Adding the same ingredient again should sum the quantities.");
    }

    @Test
    @DisplayName("Add null ingredient – should throw NullPointerException")
    void testAddIngredientNull() {
        Recipe recipe = new Recipe("Rezept Text");
        assertThrows(NullPointerException.class, () -> recipe.addIngredient(null, 100.0),
                "Adding a null ingredient should throw NullPointerException.");
    }

    @Test
    @DisplayName("Add ingredient with negative amount – should throw IllegalArgumentException")
    void testAddIngredientNegative() {
        Recipe recipe = new Recipe("Rezept Text");
        assertThrows(IllegalArgumentException.class, () -> recipe.addIngredient(sugar, -5),
                "Adding ingredient with negative amount should throw IllegalArgumentException.");
    }

    @Test
    @DisplayName("Remove existing ingredient – should remove it from the map")
    void testRemoveIngredientValid() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(flour, 200.0);
        recipe.removeIngredient(flour);
        assertFalse(recipe.getIngredientMap().containsKey(flour),
                "Removed ingredient should no longer be present in the map.");
    }

    @Test
    @DisplayName("Remove non-existent ingredient – should throw IngredientNotFoundException")
    void testRemoveIngredientNotFound() {
        Recipe recipe = new Recipe("Rezept Text");
        assertThrows(IngredientNotFoundException.class, () -> recipe.removeIngredient(flour),
                "Removing a non-existent ingredient should throw IngredientNotFoundException.");
    }

    @Test
    @DisplayName("Remove null ingredient – should throw NullPointerException")
    void testRemoveIngredientNull() {
        Recipe recipe = new Recipe("Rezept Text");
        assertThrows(NullPointerException.class, () -> recipe.removeIngredient(null),
                "Removing a null ingredient should throw NullPointerException.");
    }

    @Test
    @DisplayName("Get ingredient set when recipe has ingredients – should return correct set of all ingredients")
    void testGetIngredientSetWithIngredients() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(sugar, 50.0);
        recipe.addIngredient(flour, 150.0);
        Set<Ingredient> set = recipe.getIngredientKeySet();
        assertEquals(2, set.size(), "Ingredient set should contain two ingredients.");
        assertTrue(set.contains(sugar), "Ingredient set should contain 'Zucker'.");
        assertTrue(set.contains(flour), "Ingredient set should contain 'Mehl'.");
    }

    @Test
    @DisplayName("Get ingredient set when recipe is empty – should return an empty set")
    void testGetIngredientSetEmpty() {
        Recipe recipe = new Recipe("Rezept Text");
        assertTrue(recipe.getIngredientKeySet().isEmpty(),
                "Ingredient set should be empty for a new recipe with no ingredients.");
    }

    @Test
    @DisplayName("Get ingredient set – should return an unmodifiable set")
    void testGetIngredientSetUnmodifiable() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(sugar, 100.0);
        Set<Ingredient> set = recipe.getIngredientKeySet();
        assertThrows(UnsupportedOperationException.class, () -> set.add(flour),
                "Returned ingredient set should be unmodifiable.");
    }

    @Test
    @DisplayName("Get original recipe text – should return the exact text provided in the constructor")
    void testGetOriginalText() {
        Recipe recipe = new Recipe("Originaler Text");
        assertEquals("Originaler Text", recipe.getOriginalText(),
                "getOriginalText() should return the text passed to the constructor.");
    }

    @Test
    @DisplayName("Get ingredient map – should return correct ingredients and amounts")
    void testGetIngredients() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(flour, 100.0);
        Map<Ingredient, Double> map = recipe.getIngredientMap();
        assertEquals(1, map.size(), "Ingredient map should contain one entry.");
        assertEquals(100.0, map.get(flour),
                "Ingredient map should correctly return the stored amount for 'Mehl'.");
    }

    @Test
    @DisplayName("Get ingredient map – should return an unmodifiable map")
    void testGetIngredientsUnmodifiable() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(flour, 50.0);
        Map<Ingredient, Double> map = recipe.getIngredientMap();
        assertThrows(UnsupportedOperationException.class, () -> map.put(sugar, 10.0),
                "Returned ingredient map should be unmodifiable.");
    }

    @Test
    @DisplayName("Calculate total calories for valid recipe with multiple ingredients")
    void testCalculateNutritionalValueValid() {
        Map<NutritionalValue, Double> nutritionalValues = defaultRecipe.calculateNutritionalValues();
        double expectedCalories = (200 * 20.0 / 100) + (50 * 400.0 / 100);
        assertEquals(expectedCalories, nutritionalValues.get(NutritionalValue.CALORIES),
                "Total calories should be correctly calculated for multiple ingredients");
    }

    @Test
    @DisplayName("Throw NullPointerException if recipe is null")
    void testCalculateNutritionalValueNullRecipe() {
        assertThrows(NullPointerException.class,
                () -> {
                    Recipe nullRecipe = null;
                    // noinspection DataFlowIssue
                    nullRecipe.calculateNutritionalValues();
                },
                "Passing null recipe should throw NullPointerException");
    }

    @Test
    @DisplayName("Total calories should be 0 if recipe contains no ingredients")
    void testCalculateNutritionalValueZeroQuantity() {
        Recipe emptyRecipe = new Recipe("Empty Salat");
        double totalCalories = emptyRecipe.calculateNutritionalValues().get(NutritionalValue.CALORIES);
        assertEquals(0.0, totalCalories, "This should be 0 for a recipe with no ingredients added");
    }

    @Test
    @DisplayName("Total calories should be 0 if ingredient has zero value for requested nutritional value")
    void testCalculateNutritionalValueZeroValue() {
        Ingredient carrot = new Ingredient("Karotte");
        carrot.addNutritionalValue(NutritionalValue.CALORIES, 0.0);
        Recipe zeroValueRecipe = new Recipe("ZeroValue");
        zeroValueRecipe.addIngredient(carrot, 100.0);
        double totalCalories = zeroValueRecipe.calculateNutritionalValues().get(NutritionalValue.CALORIES);
        assertEquals(0.0, totalCalories, "This should be 0 when the ingredient has zero calories");
    }

    @Test
    @DisplayName("Get constituent set when recipe has ingredients with constituents – should return correct set")
    void testGetConstituents() {
        sugar.addConstituent(Constituent.GLUTEN);
        flour.addConstituent(Constituent.GLUTEN);
        flour.addConstituent(Constituent.LACTOSE);
        defaultRecipe.addIngredient(sugar, 100.0);
        defaultRecipe.addIngredient(flour, 100.0);

        Set<Constituent> constituents = defaultRecipe.getConstituents();
        assertEquals(2, constituents.size(), "Constituent set should contain two unique constituents.");
        assertTrue(constituents.contains(Constituent.GLUTEN), "Constituent set should contain GLUTEN.");
        assertTrue(constituents.contains(Constituent.LACTOSE), "Constituent set should contain LACTOSE.");
    }

    @Test
    @DisplayName("Get constituent set when recipe is empty – should return an empty set")
    void testGetConstituentsEmpty() {
        Recipe recipe = new Recipe("Rezept Text");
        assertTrue(recipe.getConstituents().isEmpty(),
                "Constituent set should be empty for a new recipe with no ingredients.");
    }

    @Test
    @DisplayName("Get constituent set – should return an unmodifiable set")
    void testGetConstituentsUnmodifiable() {
        Recipe recipe = new Recipe("Rezept Text");
        sugar.addConstituent(Constituent.GLUTEN);
        recipe.addIngredient(sugar, 100.0);
        
        Set<Constituent> constituents = recipe.getConstituents();
        assertThrows(UnsupportedOperationException.class, 
                () -> constituents.add(Constituent.LACTOSE),
                "Returned constituent set should be unmodifiable.");
    }

    @Test
    @DisplayName("Replacing ingredient with valid new ingredient and quantity")
    void testReplaceIngredientValid() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(sugar, 100.0);
        Ingredient honey = new Ingredient("Honig");
        recipe.replaceIngredient(sugar, honey, 50.0);
        assertFalse(recipe.getIngredientMap().containsKey(sugar),
                "Old ingredient should be removed from the recipe.");
        assertTrue(recipe.getIngredientMap().containsKey(honey),
                "New ingredient should be added to the recipe.");
        assertEquals(50.0, recipe.getIngredientMap().get(honey),
                "New ingredient should have the correct quantity.");
    }

    @Test
    @DisplayName("Replace ingredient with 0 – should throw IllegalArgumentException")
    void testReplaceIngredientZeroQuantity() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(sugar, 100.0);
        Ingredient honey = new Ingredient("Honig");
        assertThrows(IllegalArgumentException.class, () ->
            recipe.replaceIngredient(sugar, honey, 0),
            "Replacing an ingredient with zero quantity should throw IllegalArgumentException.");
    }

    @Test
    @DisplayName("Replace ingredient with negative quantity – should throw IllegalArgumentException")
    void testReplaceIngredientNegative() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(sugar, 100.0);
        Ingredient honey = new Ingredient("Honig");
        assertThrows(IllegalArgumentException.class, () ->
            recipe.replaceIngredient(sugar, honey, -10.0),
            "Replacing an ingredient with negative quantity should throw IllegalArgumentException.");
    }

    @Test
    @DisplayName("Replace ingredient with itself – should throw IllegalArgumentException")
    void testReplaceIngredientSame() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(sugar, 100.0);
        assertThrows(IllegalArgumentException.class, () ->
            recipe.replaceIngredient(sugar, sugar, 50.0),
            "Replacing an ingredient with itself should throw IllegalArgumentException.");
    }

    @Test
    @DisplayName("Replace with null old ingredient – should throw NullPointerException")
    void testReplaceIngredientNullOld() {
        Recipe recipe = new Recipe("Rezept Text");
        Ingredient honey = new Ingredient("Honig");
        assertThrows(NullPointerException.class, () ->
            recipe.replaceIngredient(null, honey, 50.0),
            "Replacing a null old ingredient should throw NullPointerException.");
    }

    @Test
    @DisplayName("Replace with null new ingredient – should throw NullPointerException")
    void testReplaceIngredientNullNew() {
        Recipe recipe = new Recipe("Rezept Text");
        recipe.addIngredient(sugar, 100.0);
        assertThrows(NullPointerException.class, () ->
                        recipe.replaceIngredient(sugar, null, 50.0),
                "Replacing with a null new ingredient should throw NullPointerException.");
    }

    @Test
    @DisplayName("Replace non-existent old ingredient – should throw IngredientNotFoundException")
    void testReplaceIngredientNotFound() {
        Recipe recipe = new Recipe("Rezept Text");
        Ingredient honey = new Ingredient("Honig");
        Ingredient nonExistent = new Ingredient("NichtVorhanden");
        assertThrows(IngredientNotFoundException.class, () ->
                        recipe.replaceIngredient(nonExistent, honey, 50.0),
                "Replacing a non-existent old ingredient should throw IngredientNotFoundException.");
    }

    @Test
    @DisplayName("Equals with identical recipes – should return true")
    void testEqualsIdentical() {
        Ingredient tomato2 = new Ingredient("Tomate");
        tomato2.addNutritionalValue(NutritionalValue.CALORIES, 20.0);
        tomato2.addNutritionalValue(NutritionalValue.PROTEIN, 1.0);
        Ingredient cheese2 = new Ingredient("Käse");
        cheese2.addNutritionalValue(NutritionalValue.CALORIES, 400.0);
        cheese2.addNutritionalValue(NutritionalValue.PROTEIN, 25.0);
        Recipe recipe2 = new Recipe("Salat");
        recipe2.addIngredient(tomato2, 200.0);
        recipe2.addIngredient(cheese2, 50.0);

        assertTrue(defaultRecipe.equals(recipe2),
            "Recipes with identical original text and ingredients should be equal");
        assertEquals(defaultRecipe.hashCode(), recipe2.hashCode(), "Equal recipes should have equal hash codes");
    }

    @Test
    @DisplayName("Equals with same object reference – should return true")
    void testEqualsSameObject() {
        assertTrue(defaultRecipe.equals(defaultRecipe), "Recipe should equal itself");
    }

    @Test
    @DisplayName("Equals with null object – should return false")
    void testEqualsNull() {
        assertFalse(defaultRecipe.equals(null), "Recipe should not equal null");
    }

    @Test
    @DisplayName("Equals with different class – should return false")
    void testEqualsDifferentClass() {
        assertFalse(defaultRecipe.equals("not a recipe"), "Recipe should not equal different class");
    }

    @Test
    @DisplayName("Equals with different original text – should return false")
    void testEqualsDifferentOriginalText() {
        Ingredient tomato = new Ingredient("Tomate");
        tomato.addNutritionalValue(NutritionalValue.CALORIES, 20.0);
        tomato.addNutritionalValue(NutritionalValue.PROTEIN, 1.0);
        Ingredient cheese = new Ingredient("Käse");
        cheese.addNutritionalValue(NutritionalValue.CALORIES, 400.0);
        cheese.addNutritionalValue(NutritionalValue.PROTEIN, 25.0);

        
        Recipe differentTextRecipe = new Recipe("Different Recipe Text");
        differentTextRecipe.addIngredient(tomato, 200.0);
        differentTextRecipe.addIngredient(cheese, 50.0);
        assertFalse(defaultRecipe.equals(differentTextRecipe),
            "Recipes with different original text should not be equal");
    }

    @Test
    @DisplayName("Equals with different ingredients – should return false")
    void testEqualsDifferentIngredients() {
        // Create recipe with same original text but different ingredients
        Recipe differentIngredientsRecipe = new Recipe("Salat");
        differentIngredientsRecipe.addIngredient(sugar, 100.0);
        differentIngredientsRecipe.addIngredient(flour, 150.0);
        
        assertFalse(defaultRecipe.equals(differentIngredientsRecipe),
            "Recipes with different ingredients should not be equal");
    }

    @Test
    @DisplayName("Equals with different quantities – should return false")
    void testEqualsDifferentQuantities() {
        Ingredient tomato = new Ingredient("Tomate");
        tomato.addNutritionalValue(NutritionalValue.CALORIES, 20.0);
        tomato.addNutritionalValue(NutritionalValue.PROTEIN, 1.0);
        Ingredient cheese = new Ingredient("Käse");
        cheese.addNutritionalValue(NutritionalValue.CALORIES, 400.0);
        cheese.addNutritionalValue(NutritionalValue.PROTEIN, 25.0);

        Recipe differentQuantitiesRecipe = new Recipe("Salat");
        differentQuantitiesRecipe.addIngredient(tomato, 150.0);
        differentQuantitiesRecipe.addIngredient(cheese, 100.0);   
        assertFalse(defaultRecipe.equals(differentQuantitiesRecipe),
            "Recipes with different ingredient quantities should not be equal");
    }

    @Test
    @DisplayName("HashCode consistency – same object should return same hash code")
    void testHashCodeConsistent() {
        int hashCode1 = defaultRecipe.hashCode();
        int hashCode2 = defaultRecipe.hashCode();
        
        assertEquals(hashCode1, hashCode2, "Hash code should be consistent across multiple calls");
    }

    @Test
    @DisplayName("Get total nutritional values formatted with units – should return rounded values with units")
    void testGetTotalNutritionalValuesFormatted() {
        // defaultRecipe setUp contains tomato (200g) and cheese (50g) with calories and protein
        Map<NutritionalValue, String> formatted = defaultRecipe.getTotalNutritionalValues();
        // Calculate expected rounded calories as in other tests
        double expectedCalories = (200 * 20.0 / 100) + (50 * 400.0 / 100);
        long rounded = Math.round(expectedCalories);
        assertEquals(String.valueOf(rounded) + " " + NutritionalValue.getUnit(NutritionalValue.CALORIES),
                formatted.get(NutritionalValue.CALORIES), "Calories should be correctly formatted with unit");
        // Protein expected
        double expectedProtein = (200 * 1.0 / 100) + (50 * 25.0 / 100);
        long roundedProtein = Math.round(expectedProtein);
        assertEquals(String.valueOf(roundedProtein) + " " + NutritionalValue.getUnit(NutritionalValue.PROTEIN),
                formatted.get(NutritionalValue.PROTEIN), "Protein should be correctly formatted with unit");
    }

    @Test
    @DisplayName("GetTotalNutritionalValues covers all nutritional values and formatting")
    void testGetTotalNutritionalValuesAllValuesFormatted() {
        Ingredient full = new Ingredient("Voll");
        full.addNutritionalValue(NutritionalValue.CALORIES, 250.5);
        full.addNutritionalValue(NutritionalValue.PROTEIN, 10.2);
        full.addNutritionalValue(NutritionalValue.CARBOHYDRATES, 30.7);
        full.addNutritionalValue(NutritionalValue.SUGAR, 5.5);
        full.addNutritionalValue(NutritionalValue.FIBER, 2.8);
        full.addNutritionalValue(NutritionalValue.FAT, 15.9);

        Recipe recipe = new Recipe("Vollrezept");
        double grams = 150.0;
        recipe.addIngredient(full, grams);

        Map<NutritionalValue, String> formatted = recipe.getTotalNutritionalValues();

        for (NutritionalValue nv : NutritionalValue.getAllValues()) {
            double per100 = full.getNutritionalValues().getOrDefault(nv, 0.0);
            double scaled = per100 * (grams / 100.0);
            long rounded = Math.round(scaled);
            String expected = String.valueOf(rounded) + " " + NutritionalValue.getUnit(nv);
            assertEquals(expected, formatted.get(nv), "Formatted value for " + nv + " should match expected");
        }
    }

    @Test
    @DisplayName("Calculate daily intake percentages with complete profile – should use profile.dailyCalories")
    void testCalculateDailyIntakePercentagesWithProfile() {
        Profile profile = new Profile();
        profile.setAge(30);
        profile.setGender(Gender.MALE);
        profile.setWeight(80);
        profile.setHeight(180);
        profile.setActivity(Activity.MEDIUM);

        Map<NutritionalValue, Double> percentages = defaultRecipe.calculateDailyIntakePercentages(profile);
        assertNotNull(percentages, "Percentages map should not be null");
        assertTrue(percentages.containsKey(NutritionalValue.CALORIES), "Map should contain CALORIES");
        double pctCalories = percentages.get(NutritionalValue.CALORIES);
        assertTrue(pctCalories > 0.0, "Calories percentage should be greater than 0");
    }

    @Test
    @DisplayName("Calculate daily intake percentages with incomplete profile – should fallback to 2000 kcal")
    void testCalculateDailyIntakePercentagesFallbackToStandard() {
        Profile incomplete = new Profile();

        Map<NutritionalValue, Double> percentages = defaultRecipe.calculateDailyIntakePercentages(incomplete);
        double calories = defaultRecipe.calculateNutritionalValues().get(NutritionalValue.CALORIES);
        double expectedPct = (calories / 2000.0) * 100.0;
        double actualPct = percentages.get(NutritionalValue.CALORIES);
        assertEquals(expectedPct, actualPct, 0.0001,
                "Calories percentage should be calculated against 2000 kcal fallback");
    }

    @Test
    @DisplayName("Daily calories zero from profile should yield 0% for CALORIES")
    void testCalculateDailyIntakePercentagesDailyCaloriesZero() {
        Profile zeroCalProfile = new Profile() {
            @Override
            public double calculateDailyCalorieNeeds() {
                return 0.0;
            }
        };

        Map<NutritionalValue, Double> percentages = defaultRecipe.calculateDailyIntakePercentages(zeroCalProfile);
        assertNotNull(percentages, "Percentages map should not be null");
        assertEquals(0.0, percentages.get(NutritionalValue.CALORIES), 0.0001,
                "Calories percentage should be 0 when daily calorie needs are 0");
    }

    @Test
    @DisplayName("Zero standard daily intakes should yield 0% for corresponding nutrients")
    void testCalculateDailyIntakePercentagesStandardIntakeZero() {
        Profile profile = new Profile();
        profile.setAge(30);
        profile.setGender(Gender.MALE);
        profile.setWeight(80);
        profile.setHeight(180);
        profile.setActivity(Activity.MEDIUM);

        try (MockedStatic<Recipe> mockedRecipe = Mockito.mockStatic(Recipe.class)) {
            mockedRecipe.when(() -> Recipe.getStandardDailyIntake(NutritionalValue.PROTEIN)).thenReturn(0.0);
            mockedRecipe.when(() -> Recipe.getStandardDailyIntake(NutritionalValue.FAT)).thenReturn(0.0);
            mockedRecipe.when(() -> Recipe.getStandardDailyIntake(NutritionalValue.CARBOHYDRATES)).thenReturn(0.0);
            mockedRecipe.when(() -> Recipe.getStandardDailyIntake(NutritionalValue.SUGAR)).thenReturn(0.0);
            mockedRecipe.when(() -> Recipe.getStandardDailyIntake(NutritionalValue.FIBER)).thenReturn(0.0);

            Map<NutritionalValue, Double> percentages = defaultRecipe.calculateDailyIntakePercentages(profile);
            assertNotNull(percentages, "Percentages map should not be null");

            assertEquals(0.0, percentages.get(NutritionalValue.PROTEIN), 0.0001,
                    "Protein percentage should be 0 when standard daily intake for protein is 0");
            assertEquals(0.0, percentages.get(NutritionalValue.FAT), 0.0001,
                    "Fat percentage should be 0 when standard daily intake for fat is 0");
            assertEquals(0.0, percentages.get(NutritionalValue.CARBOHYDRATES), 0.0001,
                    "Carbohydrates percentage should be 0 when standard daily intake is 0");
            assertEquals(0.0, percentages.get(NutritionalValue.SUGAR), 0.0001,
                    "Sugar percentage should be 0 when standard daily intake is 0");
            assertEquals(0.0, percentages.get(NutritionalValue.FIBER), 0.0001,
                    "Fiber percentage should be 0 when standard daily intake is 0");
        }
    }

    @Test
    @DisplayName("getStandardDailyIntake CALORIES switch branch is reachable (reflection)")
    void testGetStandardDailyIntakeCaloriesCase() throws Exception {
        Method m = Recipe.class.getDeclaredMethod("getStandardDailyIntake", NutritionalValue.class);
        m.setAccessible(true);
        Object result = m.invoke(null, NutritionalValue.CALORIES);
        assertEquals(0.0, (Double) result, 0.0001,
                "Default standard daily intake for CALORIES should be 0.0");
    }

    @Test
    @DisplayName("addIngredient should throw NullPointerException with no message when ingredient is null")
    void testAddIngredientNullMessage() {
        Recipe recipe = new Recipe("Rezept Text");
        NullPointerException ex = assertThrows(NullPointerException.class, () -> recipe.addIngredient(null, 100.0),
                "Expected NullPointerException when adding null ingredient");
        assertNull(ex.getMessage(), "Expected null message from Objects.requireNonNull without custom message");
    }

    @Test
    @DisplayName("removeIngredient should throw NullPointerException with descriptive message when ingredient is null")
    void testRemoveIngredientNullMessage() {
        Recipe recipe = new Recipe("Rezept Text");
        NullPointerException ex = assertThrows(NullPointerException.class, () -> recipe.removeIngredient(null),
                "Expected NullPointerException when removing null ingredient");
        assertEquals("Ingredient cannot be null.", ex.getMessage(),
                "removeIngredient should propagate the message provided to Objects.requireNonNull");
    }

    @Test
    @DisplayName("calculateNutritionalValues returns zero for all NutritionalValue when recipe is empty")
    void testCalculateNutritionalValuesEmptyRecipeAllZeros() {
        Recipe empty = new Recipe("Empty");
        Map<NutritionalValue, Double> map = empty.calculateNutritionalValues();
        // Should contain an entry for every NutritionalValue and all should be 0.0
        int expectedSize = NutritionalValue.getAllValues().size();
        assertEquals(expectedSize, map.size(), "Map should contain all nutritional value keys");
        for (NutritionalValue nv : NutritionalValue.getAllValues()) {
            assertEquals(0.0, map.getOrDefault(nv, -1.0), 0.0001,
                    "For empty recipe, nutritional value " + nv + " should be 0.0");
        }
    }

    @Test
    @DisplayName("aggregateConstituents should collect constituents from all ingredients (loop coverage)")
    void testAggregateConstituentsMultipleIngredients() {
        Ingredient a = new Ingredient("A");
        a.addConstituent(Constituent.GLUTEN);
        a.addConstituent(Constituent.NUTS);

        Ingredient b = new Ingredient("B");
        b.addConstituent(Constituent.LACTOSE);
        b.addConstituent(Constituent.NUTS); // overlapping constituent to test dedup

        Ingredient c = new Ingredient("C");
        // c has no constituents to ensure loop handles empty sets

        Recipe recipe = new Recipe("Multi");
        recipe.addIngredient(a, 10.0);
        recipe.addIngredient(b, 20.0);
        recipe.addIngredient(c, 5.0);

        Set<Constituent> constituents = recipe.getConstituents();
        // Expect GLUTEN, NUTS, LACTOSE => 3 unique
        assertEquals(3, constituents.size(), "Should aggregate unique constituents from all ingredients");
        assertTrue(constituents.contains(Constituent.GLUTEN));
        assertTrue(constituents.contains(Constituent.NUTS));
        assertTrue(constituents.contains(Constituent.LACTOSE));
    }
}
