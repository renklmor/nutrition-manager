package ch.zhaw.it.pm3.nutritionmanager.model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import ch.zhaw.it.pm3.nutritionmanager.dao.IngredientDao;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

class FoodBibleTest {

    private static final Map<NutritionalValue, Double> emptyNutrients = new EnumMap<>(NutritionalValue.class);
    private static MockedStatic<AIUtility> aiUtilityMock;
    private static final Path ingredientsFile = Path.of(
            System.getProperty("nutritionmanager.ingredients", "data/ingredients/ingredients.json"));
    private static final Path backupDir = ingredientsFile.resolveSibling("ingredients_backup");
    private static final Path backupFile = backupDir.resolve("ingredients.json");

    @BeforeAll
    static void setup() throws IOException {
        Files.createDirectories(backupDir);

        if (Files.exists(ingredientsFile)) {
            Files.move(ingredientsFile, backupFile);
        }

        aiUtilityMock = mockStatic(AIUtility.class);
        aiUtilityMock.when(() -> AIUtility.getNutritionalValues(anyString()))
                .thenReturn(emptyNutrients);
        aiUtilityMock.when(() -> AIUtility.getIngredientConstituents(anyString()))
                .thenReturn(List.of(Constituent.GLUTEN));

        FoodBible.getOrAddIngredient("Salz");
    }

    @AfterEach
    void cleanup() {
        FoodBible.clear();
    }

    @AfterAll
    static void teardown() throws IOException {
        aiUtilityMock.close();
        Files.deleteIfExists(ingredientsFile);
        if (Files.exists(backupFile)) {
            Files.move(backupFile, ingredientsFile);
        }
    }

    @Test
    @DisplayName("Private constructor should be callable via reflection")
    void testStaticInitialization() throws Exception {
        Constructor<FoodBible> constructor = FoodBible.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        FoodBible instance = constructor.newInstance();
        assertNotNull(instance, "Instance should not be null");
        assertNotNull(FoodBible.getOrAddIngredient("Salz"), "FoodBible should be initialized properly");
    }

    @Test
    @DisplayName("Get existing ingredient returns a new instance (not the same object)")
    void testGetOrAddIngredientExists() {
        Ingredient known = FoodBible.getOrAddIngredient("Salz");
        known.addNutritionalValue(NutritionalValue.CARBOHYDRATES, 1000.0);
        Ingredient again = FoodBible.getOrAddIngredient("Salz");

        assertNotSame(known, again, "Should not return the same object instance for repeated calls");
        assertEquals(known.getName(), again.getName(), "Both instances should represent the same ingredient name");
    }


    @Test
    @DisplayName("Get ingredient adds new ingredient if not existing, and populates nutrients & constituents")
    void testGetOrAddIngredientAddsNew() {
        Ingredient newIng = FoodBible.getOrAddIngredient("DRachenfrucht");
        assertNotNull(newIng, "New ingredient should not be null");
        assertEquals("Drachenfrucht", newIng.getName(), "Ingredient name should be capitalized correctly");
        aiUtilityMock.verify(() -> AIUtility.getIngredientConstituents("Drachenfrucht"), times(1));
    }

    @Test
    @DisplayName("Get ingredient with empty string throws IllegalArgumentException")
    void testGetOrAddIngredientEmptyString() {
        assertThrows(IllegalArgumentException.class, () -> FoodBible.getOrAddIngredient(""),
                "Expected IllegalArgumentException for empty string");
    }

    @Test
    @DisplayName("Get ingredient with null throws NullPointerException")
    void testGetOrAddIngredientNull() {
        assertThrows(NullPointerException.class, () -> FoodBible.getOrAddIngredient(null),
                "Expected NullPointerException for null input");
    }

    @Test
    @DisplayName("Ingredient retrieval should be case-insensitive")
    void testGetOrAddIngredientCaseInsensitive() {
        Ingredient lower = FoodBible.getOrAddIngredient("salz");
        Ingredient upper = FoodBible.getOrAddIngredient("SALZ");
        assertEquals(lower.getName(), upper.getName(), "Ingredient names should match regardless of case");
        assertEquals(lower.getNutritionalValues(), upper.getNutritionalValues(),
                "Nutritional values should match regardless of case");
        assertEquals(lower.getConstituents(), upper.getConstituents(), "Constituents should match regardless of case");
    }

    @Test
    @DisplayName("Test JSON parsing and persistence of ingredients")
    void testJsonParsing() throws IOException {

        aiUtilityMock.when(() -> AIUtility.getNutritionalValues("Banane"))
                .thenReturn(Map.of(
                        NutritionalValue.CARBOHYDRATES, 1000.0,
                        NutritionalValue.FAT, 3.3
                ));
        aiUtilityMock.when(() -> AIUtility.getIngredientConstituents("Banane"))
                .thenReturn(List.of(Constituent.GLUTEN, Constituent.VEGAN));

        FoodBible.getOrAddIngredient("Banane");

        IngredientDao ingredientDao = new IngredientDao();
        ingredientDao.save(FoodBible.ingredients);

        FoodBible.clear();

        assertTrue(Files.exists(ingredientsFile), "File was not created.");

        assertTrue(Files.size(ingredientsFile) > 0, "File is empty.");

        FoodBible.ingredients.addAll(ingredientDao.load());

        aiUtilityMock.clearInvocations();

        FoodBible.getOrAddIngredient("Banane");

        assertTrue(FoodBible.getOrAddIngredient("Banane")
                .getConstituents().contains(Constituent.GLUTEN), "Banane does not contain GLUTEN.");
        assertTrue(FoodBible.getOrAddIngredient("Banane")
                .getConstituents().contains(Constituent.VEGAN), "Banane does not contain VEGAN.");
        assertEquals(1000.0,
                FoodBible.getOrAddIngredient("Banane")
                        .getNutritionalValues().get(NutritionalValue.CARBOHYDRATES), "Carbohydrates value mismatch.");
        assertEquals(3.3,
                FoodBible.getOrAddIngredient("Banane")
                        .getNutritionalValues().get(NutritionalValue.FAT), "Fat value mismatch.");
        assertDoesNotThrow(
                () -> aiUtilityMock.verify(() -> AIUtility.getNutritionalValues("Banane"), never()),
                "Ingredient was not cleared properly from FoodBible.");

    }

    @Test
    @DisplayName("Clear should remove all ingredients from the FoodBible")
    void testClearMethod() {
        FoodBible.getOrAddIngredient("Banane");
        FoodBible.clear();
        aiUtilityMock.clearInvocations();
        FoodBible.getOrAddIngredient("Banane");
        aiUtilityMock.verify(() -> AIUtility.getNutritionalValues("Banane"), atLeastOnce());
    }
}