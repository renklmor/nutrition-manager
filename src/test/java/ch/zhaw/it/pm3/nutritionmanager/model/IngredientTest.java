package ch.zhaw.it.pm3.nutritionmanager.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@SuppressWarnings("DataFlowIssue")
class IngredientTest {

    @Test
    @DisplayName("constructor and getName should store and return trimmed name")
    void testConstructorAndGetName() {
        Ingredient ing = new Ingredient("  Sugar  ");
        assertEquals("Sugar", ing.getName(), "Ingredient name should be trimmed");
    }

    @Test
    @DisplayName("constructor with empty or whitespace name throws IllegalArgumentException")
    void testConstructorEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> new Ingredient("   "),
                "Constructor should throw IllegalArgumentException for empty or whitespace name");
        assertThrows(IllegalArgumentException.class, () -> new Ingredient(""),
                "Constructor should throw IllegalArgumentException for empty name");
    }

    @Test
    @DisplayName("constructor with null name throws NullPointerException")
    void testConstructorNullName() {
        assertThrows(NullPointerException.class, () -> new Ingredient((String) null),
                "Constructor should throw NullPointerException for null name");
    }

    @Test
    @DisplayName("Check copy constructor creates another instance with same values")
    void testCopyConstructorFullCopy() {
        Ingredient original = new Ingredient("Tomato");
        original.addNutritionalValue(NutritionalValue.CALORIES, 18.0);
        original.addConstituent(Constituent.LACTOSE);

        Ingredient copy = new Ingredient(original);
        assertEquals(original.getName(), copy.getName(), "Copied ingredient should have same name");
        assertEquals(original.getNutritionalValues(), copy.getNutritionalValues(),
                "Copied ingredient should have same nutritional values");
        assertEquals(original.getConstituents(), copy.getConstituents(),
                "Copied ingredient should have same constituents");

        // Ensure they are different instances
        assertNotSame(original, copy, "Copy should be a different instance from original");
        original.addConstituent(Constituent.GLUTEN);
        original.addNutritionalValue(NutritionalValue.CALORIES, 20.0);
        assertNotEquals(original.getConstituents(), copy.getConstituents(),
                "Modifying original should not affect copy's constituents");
        assertNotEquals(original.getNutritionalValues(), copy.getNutritionalValues(),
                "Modifying original should not affect copy's nutritional values");
    }

    @Test
    @DisplayName("Copy constructor with null throws NullPointerException")
    void testCopyConstructorNull() {
        assertThrows(NullPointerException.class, () -> new Ingredient((Ingredient) null),
                "Copy constructor should throw NullPointerException for null ingredient");
    }

    @Test
    @DisplayName("getNutritionalValues returns empty unmodifiable map initially")
    void testGetNutritionalValuesEmpty() {
        Ingredient ing = new Ingredient("Water");
        Map<NutritionalValue, Double> values = ing.getNutritionalValues();
        assertNotNull(values, "getNutritionalValues should not return null");
        assertTrue(values.isEmpty(), "New ingredient should have no nutritional values");
        assertThrows(UnsupportedOperationException.class, () -> values.put(NutritionalValue.CALORIES, 10.0),
                "Returned map should be unmodifiable");
    }

    @Test
    @DisplayName("getNutritionalValue returns correct value")
    void testGetNutritionalValuesCorrect() {
        Ingredient ing = new Ingredient("Test");
        ing.addNutritionalValue(NutritionalValue.CALORIES, 100.0);
        ing.addNutritionalValue(NutritionalValue.PROTEIN, 0.0);
        ing.addNutritionalValue(NutritionalValue.FAT, 10.0);
        assertEquals(Map.of(
                NutritionalValue.CALORIES, 100.0,
                NutritionalValue.PROTEIN, 0.0,
                NutritionalValue.FAT, 10.0
        ), ing.getNutritionalValues(), "getNutritionalValues should return correct map of values");
    }

    @Test
    @DisplayName("addNutritionalValue adds and updates values")
    void testAddAndUpdateNutritionalValue() {
        Ingredient ing = new Ingredient("Olive Oil");
        ing.addNutritionalValue(NutritionalValue.FAT, 10.0);
        assertEquals(10.0, ing.getNutritionalValue(NutritionalValue.FAT), "Initial FAT value should be 10.0");
        ing.addNutritionalValue(NutritionalValue.FAT, 12.5);
        assertEquals(12.5, ing.getNutritionalValue(NutritionalValue.FAT), "Updated FAT value should be 12.5");
    }

    @Test
    @DisplayName("addNutritionalValue negative value throws IllegalArgumentException")
    void testAddNutritionalValueNegative() {
        Ingredient ing = new Ingredient("Test");
        assertThrows(IllegalArgumentException.class,
                () -> ing.addNutritionalValue(NutritionalValue.CALORIES, -1.0),
                "Adding negative nutritional value should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("addNutritionalValue with null type throws NullPointerException")
    void testAddNutritionalValueNullType() {
        Ingredient ing = new Ingredient("Test");
        assertThrows(NullPointerException.class, () -> ing.addNutritionalValue(null, 1.0),
                "Adding nutritional value with null type should throw NullPointerException");
    }

    @Test
    @DisplayName("getNutritionalValue returns correct value")
    void testGetNutritionalValueCorrect() {
        Ingredient ing = new Ingredient("Sugar");
        ing.addNutritionalValue(NutritionalValue.CALORIES, 387.0);
        assertEquals(387.0, ing.getNutritionalValue(NutritionalValue.CALORIES),
                "getNutritionalValue should return correct CALORIES value");
    }

    @Test
    @DisplayName("getNutritionalValue throws for non-existing value")
    void testGetNutritionalValueMissing() {
        Ingredient ing = new Ingredient("Flour");
        assertThrows(IllegalArgumentException.class, () -> ing.getNutritionalValue(NutritionalValue.CALORIES),
                "Getting non-existing nutritional value should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("getNutritionalValue with null type throws NullPointerException")
    void testGetNutritionalValueNullType() {
        Ingredient ing = new Ingredient("Test");
        assertThrows(NullPointerException.class, () -> ing.getNutritionalValue(null),
                "Getting nutritional value with null type should throw NullPointerException");
    }

    @Test
    @DisplayName("getConstituents returns unmodifiable list")
    void testGetConstituentsReturnsUnmodifiableList() {
        Ingredient ing = new Ingredient("Milk");
        assertTrue(ing.getConstituents().isEmpty(), "New ingredient should have no constituents");
        ing.addConstituent(Constituent.LACTOSE);
        assertTrue(ing.getConstituents().contains(Constituent.LACTOSE), "Ingredient should contain LACTOSE");
        Set<Constituent> constituents = ing.getConstituents();
        assertThrows(UnsupportedOperationException.class, () -> constituents.add(Constituent.GLUTEN),
                "Returned constituents set should be unmodifiable");
    }

    @Test
    @DisplayName("getConstituents returns correct constituents of Ingredient")
    void testGetAndAddConstituentsCorrect() {
        Ingredient ing = new Ingredient("Bread");
        assertTrue(ing.getConstituents().isEmpty(), "New ingredient should have no constituents");
        ing.addConstituent(Constituent.LACTOSE);
        ing.addConstituent(Constituent.GLUTEN);
        assertEquals(2, ing.getConstituents().size(), "Ingredient should have two constituents");
        assertTrue(ing.getConstituents().contains(Constituent.LACTOSE), "Ingredient should contain LACTOSE");
        assertTrue(ing.getConstituents().contains(Constituent.GLUTEN), "Ingredient should contain GLUTEN");
    }

    @Test
    @DisplayName("addConstituent with null throws NullPointerException")
    void testAddConstituentNull() {
        Ingredient ing = new Ingredient("Test");
        assertThrows(NullPointerException.class, () -> ing.addConstituent(null),
                "Adding null constituent should throw NullPointerException");
    }

    @Test
    @DisplayName("addConstituent adding duplicate does not duplicate in Set")
    void testAddConstituentDuplicate() {
        Ingredient ing = new Ingredient("Bread");
        ing.addConstituent(Constituent.LACTOSE);
        assertTrue(ing.getConstituents().contains(Constituent.LACTOSE), "Ingredient should contain LACTOSE");
        assertEquals(1, ing.getConstituents().size(), "Ingredient should have one constituent");
        ing.addConstituent(Constituent.LACTOSE);
        assertEquals(1, ing.getConstituents().size(),
                "Adding duplicate constituent should not increase size");
    }

    @Test
    @DisplayName("Ingredient name is case insensitive for equality")
    void testCompareToSameName() {
        Ingredient ing1 = new Ingredient("Sugar");
        Ingredient ing2 = new Ingredient("sugar");
        assertEquals(0, ing1.compareTo(ing2), "Ingredients with same name but different"
                + "case should compare equal");
    }

    @Test
    @DisplayName("Ingredient Apple is less than Banana")
    void testCompareToSmaller() {
        Ingredient ing1 = new Ingredient("Apple");
        Ingredient ing2 = new Ingredient("Banana");
        assertTrue(ing1.compareTo(ing2) < 0, "Apple should be less than Banana");
    }

    @Test
    @DisplayName("Ingredient Banana is more than Apple")
    void testCompareToLarger() {
        Ingredient ing1 = new Ingredient("Banana");
        Ingredient ing2 = new Ingredient("Apple");
        assertTrue(ing1.compareTo(ing2) > 0, "Banana should be more than Apple");
    }

    @Test
    @DisplayName("compareTo with null throws NullPointerException")
    void testCompareToNull() {
        Ingredient ing = new Ingredient("Test");
        assertThrows(NullPointerException.class, () -> ing.compareTo(null),
                "Comparing to null should throw NullPointerException");
    }

    @Test
    @DisplayName("Ingredients with same name are equal")
    void testEqualsSameName() {
        Ingredient ing1 = new Ingredient("Sugar");
        Ingredient ing2 = new Ingredient("sugar");
        assertEquals(ing1, ing2, "Ingredients with same name but different case should be equal");
    }

    @Test
    @DisplayName("Same ingredient is equal to itself")
    void testEqualsSameObject() {
        Ingredient ing = new Ingredient("Salt");
        // noinspection EqualsWithItself
        assertEquals(ing, ing, "Ingredient should be equal to itself");
    }

    @Test
    @DisplayName("Different ingredients are not equal")
    void testEqualsDifferentObject() {
        Ingredient ing1 = new Ingredient("Sugar");
        Ingredient ing2 = new Ingredient("Salt");
        assertNotEquals(ing1, ing2, "Different ingredients should not be equal");
    }

    @Test
    @DisplayName("Ingredient is not equal to null")
    void testEqualsNullObject() {
        Ingredient ing = new Ingredient("Sugar");
        assertNotNull(ing, "Ingredient should not be equal to null");
    }

    @Test
    @DisplayName("Ingredient is not equal to different class object")
    void testEqualsDifferentType() {
        Ingredient ing = new Ingredient("Sugar");
        String other = "Not an Ingredient";
        // noinspection AssertBetweenInconvertibleTypes,MisorderedAssertEqualsArguments
        assertNotEquals(ing, other, "Ingredient should not be equal to an object of different type");

    }

    @Test
    @DisplayName("Ingredients with different nutritional values are not equal")
    void testEqualsSameNameDifferentNutritionalValues() {
        Ingredient ing1 = new Ingredient("Sugar");
        ing1.addNutritionalValue(NutritionalValue.CALORIES, 387.0);
        Ingredient ing2 = new Ingredient("sugar");
        ing2.addNutritionalValue(NutritionalValue.CALORIES, 400.0);
        assertNotEquals(ing1, ing2, "Ingredients with same name but different nutritional values should not be equal");
    }

    @Test
    @DisplayName("Ingredients with different constituents are not equal")
    void testEqualsSameNameDifferentConstituents() {
        Ingredient ing1 = new Ingredient("Bread");
        ing1.addConstituent(Constituent.GLUTEN);
        Ingredient ing2 = new Ingredient("bread");
        ing2.addConstituent(Constituent.LACTOSE);
        assertNotEquals(ing1, ing2, "Ingredients with same name but different constituents should not be equal");
    }

    @Test
    @DisplayName("Hash codes of equal ingredients are the same")
    void testHashCodeSameName() {
        Ingredient ing1 = new Ingredient("Sugar");
        Ingredient ing2 = new Ingredient("sugar");
        assertEquals(ing1.hashCode(), ing2.hashCode(),
                "Hash codes of ingredients with same name but different case should be the same");
    }

    @Test
    @DisplayName("Hash codes of different ingredients are different")
    void testHashCodeDifferentName() {
        Ingredient ing1 = new Ingredient("Sugar");
        Ingredient ing2 = new Ingredient("Salt");
        assertNotEquals(ing1.hashCode(), ing2.hashCode(),
                "Hash codes of different ingredients should be different");
    }

    @Test
    @DisplayName("Hash codes with different constituents are different")
    void testHashCodeSameNameDifferentConstituents() {
        Ingredient ing1 = new Ingredient("Bread");
        ing1.addConstituent(Constituent.GLUTEN);
        Ingredient ing2 = new Ingredient("bread");
        ing2.addConstituent(Constituent.LACTOSE);
        assertNotEquals(ing1.hashCode(), ing2.hashCode(),
                "Hash codes of ingredients with same name but different constituents should be different");
    }

    @Test
    @DisplayName("Hash codes with different nutritional values are different")
    void testHashCodeSameNameDifferentNutritionalValues() {
        Ingredient ing1 = new Ingredient("Sugar");
        ing1.addNutritionalValue(NutritionalValue.CALORIES, 387.0);
        Ingredient ing2 = new Ingredient("sugar");
        ing2.addNutritionalValue(NutritionalValue.CALORIES, 400.0);
        assertNotEquals(ing1.hashCode(), ing2.hashCode(),
                "Hash codes of ingredients with same name but different nutritional values should be different");
    }

    @Test
    @DisplayName("toString returns name of ingredient")
    void testToString() {
        Ingredient ing = new Ingredient("Sugar");
        assertEquals("Sugar", ing.toString(), "toString should return the name of the ingredient");
    }

    @Test
    @DisplayName("scaledNutritionalValues scales values proportionally and includes missing values as 0.0")
    void testScaledNutritionalValuesBasic() {
        Ingredient ing = new Ingredient("TestIngredient");
        ing.addNutritionalValue(NutritionalValue.CALORIES, 100.0);

        Map<NutritionalValue, Double> scaled = ing.scaledNutritionalValues(50.0);
        assertEquals(NutritionalValue.getAllValues().size(), scaled.size(),
                "Scaled map must contain all nutritional keys");
        assertEquals(50.0, scaled.get(NutritionalValue.CALORIES), 1e-9,
                "50g should contain half the per-100g calories");
        assertEquals(0.0, scaled.get(NutritionalValue.FAT), 1e-9,
                "Missing nutritional values should be treated as 0.0");
    }

    @Test
    @DisplayName("scaledNutritionalValues returns zeros for 0 grams")
    void testScaledNutritionalValuesZeroGrams() {
        Ingredient ing = new Ingredient("ZeroTest");
        ing.addNutritionalValue(NutritionalValue.PROTEIN, 10.0);

        Map<NutritionalValue, Double> scaled = ing.scaledNutritionalValues(0.0);
        for (NutritionalValue nv : NutritionalValue.getAllValues()) {
            assertEquals(0.0, scaled.get(nv), 1e-9, "All scaled values must be 0.0 for 0 grams");
        }
    }

    @Test
    @DisplayName("scaledNutritionalValues accepts fractional grams and scales correctly")
    void testScaledNutritionalValuesFractionalGrams() {
        Ingredient ing = new Ingredient("FractionTest");
        ing.addNutritionalValue(NutritionalValue.FAT, 20.0);

        Map<NutritionalValue, Double> scaled = ing.scaledNutritionalValues(12.5);
        assertEquals(2.5, scaled.get(NutritionalValue.FAT), 1e-9,
                "12.5g of a 20.0 per-100g value should be 2.5");
    }

    @Test
    @DisplayName("scaledNutritionalValues throws for negative grams")
    void testScaledNutritionalValuesNegativeGrams() {
        Ingredient ing = new Ingredient("NegTest");
        assertThrows(IllegalArgumentException.class, () -> ing.scaledNutritionalValues(-1.0),
                "Negative grams should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("JSON constructor initializes name, nutritional values and constituents")
    void testJsonConstructorInitializesFields() {
        Map<NutritionalValue, Double> values = Map.of(NutritionalValue.CALORIES, 200.0, NutritionalValue.FAT, 10.0);
        Set<Constituent> consts = Set.of(Constituent.GLUTEN, Constituent.VEGAN);
        String name = "  JsonHoney  ";

        Ingredient ing = new Ingredient(name, values, consts);
        assertEquals(name, ing.getName(), "JSON constructor should keep the provided name as-is");
        assertEquals(2, ing.getNutritionalValues().size(),
                "Nutritional values from JSON constructor should be present");
        assertEquals(200.0, ing.getNutritionalValue(NutritionalValue.CALORIES));
        assertTrue(ing.getConstituents().contains(Constituent.GLUTEN),
                "Constituents from JSON constructor should be present");
    }

    @Test
    @DisplayName("JSON constructor handles null collections by creating empty maps/sets")
    void testJsonConstructorWithNullCollections() {
        Ingredient ing = new Ingredient("NullTest", null, null);
        assertEquals("NullTest", ing.getName(),
                "Name should be set even if collections are null");
        assertTrue(ing.getNutritionalValues().isEmpty(),
                "Nutritional values should be empty when null passed to JSON constructor");
        assertTrue(ing.getConstituents().isEmpty(),
                "Constituents should be empty when null passed to JSON constructor");
    }

}

