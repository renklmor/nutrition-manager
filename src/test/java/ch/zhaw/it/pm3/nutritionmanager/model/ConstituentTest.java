package ch.zhaw.it.pm3.nutritionmanager.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@SuppressWarnings("DataFlowIssue") // Suppress warnings for immutable list tests
class ConstituentTest {

    @Test
    @DisplayName("getAllValues() contains all enum values in correct order")
    void testGetAllValuesContainsAllInOrder() {
        List<Constituent> expected = List.of(Constituent.CELERY, Constituent.CRUSTACEANS, Constituent.EGGS,
                Constituent.FISH, Constituent.GLUTEN, Constituent.LACTOSE, Constituent.LUPIN,
                Constituent.MOLLUSCS, Constituent.MUSTARD, Constituent.NUTS, Constituent.PEANUTS,
                Constituent.SESAME, Constituent.SOY, Constituent.SULPHUR_DIOXIDE,
                Constituent.VEGAN, Constituent.VEGETARIAN);

        List<Constituent> actual = Constituent.getAllValues();

        assertEquals(expected.size(), actual.size(), "All enum values should be present");
        assertIterableEquals(expected, actual, "Enum values should be returned in the correct order");
    }

    @Test
    @DisplayName("getAllValues() returns unmodifiable list (fixed-size)")
    void testGetAllValuesUnmodifiable() {
        List<Constituent> list = Constituent.getAllValues();
        assertThrows(UnsupportedOperationException.class, () -> list.add(Constituent.GLUTEN),
                "List should be unmodifiable");
    }

    @Test
    @DisplayName("ALLERGENS returns correct allergens")
    void testAllergensContainsCorrectItems() {
        List<Constituent> expected = List.of(Constituent.CELERY, Constituent.CRUSTACEANS, Constituent.EGGS,
                Constituent.FISH, Constituent.GLUTEN, Constituent.LACTOSE, Constituent.LUPIN,
                Constituent.MOLLUSCS, Constituent.MUSTARD, Constituent.NUTS, Constituent.PEANUTS,
                Constituent.SESAME, Constituent.SOY, Constituent.SULPHUR_DIOXIDE);

        List<Constituent> actual = Constituent.ALLERGENS;

        assertEquals(expected.size(), actual.size(), "All allergens should be present.");
        assertIterableEquals(expected, actual, "Enum values should be returned in the correct order.");
    }

    @Test
    @DisplayName("ALLERGENS returns unmodifiable list")
    void testAllergensUnmodifiable() {
        List<Constituent> list = Constituent.ALLERGENS;
        assertThrows(UnsupportedOperationException.class, () -> list.add(Constituent.GLUTEN),
                "Allergens list should be unmodifiable");
    }

    @Test
    @DisplayName("DIETARY_PREFERENCES returns correct dietary preferences")
    void testDietaryPreferencesCorrectItems() {
        List<Constituent> expected = List.of(Constituent.VEGAN, Constituent.VEGETARIAN);
        List<Constituent> actual = Constituent.DIETARY_PREFERENCES;

        assertEquals(expected.size(), actual.size(), "All dietary preferences should be present.");
        assertIterableEquals(expected, actual, "Enum values should be returned in the correct order.");
    }

    @Test
    @DisplayName("DIETARY_PREFERENCES returns unmodifiable list")
    void testDietaryPreferencesUnmodifiable() {
        List<Constituent> list = Constituent.DIETARY_PREFERENCES;
        assertThrows(UnsupportedOperationException.class, () -> list.add(Constituent.GLUTEN),
                "Dietary preferences list should be unmodifiable");
    }


    @Test
    @DisplayName("toString() returns human-readable name")
    void testToStringFormatting() {
        assertEquals("Sellerie", Constituent.CELERY.toString(), "CELERY should be formatted as 'Sellerie'");
        assertEquals("Krebstiere", Constituent.CRUSTACEANS.toString(),
                "CRUSTACEANS should be formatted as 'Krebstiere'");
        assertEquals("Eier", Constituent.EGGS.toString(), "EGGS should be formatted as 'Eier'");
        assertEquals("Fisch", Constituent.FISH.toString(), "FISH should be formatted as 'Fisch'");
        assertEquals("Gluten", Constituent.GLUTEN.toString(), "GLUTEN should be formatted as 'Gluten'");
        assertEquals("Laktose", Constituent.LACTOSE.toString(), "LACTOSE should be formatted as 'Laktose'");
        assertEquals("Lupinen", Constituent.LUPIN.toString(), "LUPIN should be formatted as 'Lupinen'");
        assertEquals("Weichtiere", Constituent.MOLLUSCS.toString(), "MOLLUSCS should be formatted as 'Weichtiere'");
        assertEquals("Senf", Constituent.MUSTARD.toString(), "MUSTARD should be formatted as 'Senf'");
        assertEquals("Nüsse", Constituent.NUTS.toString(), "NUTS should be formatted as 'Nüsse'");
        assertEquals("Erdnüsse", Constituent.PEANUTS.toString(), "PEANUTS should be formatted as 'Erdnüsse'");
        assertEquals("Sesam", Constituent.SESAME.toString(), "SESAME should be formatted as 'Sesam'");
        assertEquals("Soja", Constituent.SOY.toString(), "SOY should be formatted as 'Soja'");
        assertEquals("Schwefeldioxid", Constituent.SULPHUR_DIOXIDE.toString(),
                "SULPHUR_DIOXIDE should be formatted as 'Schwefeldioxid'");
        assertEquals("Vegan", Constituent.VEGAN.toString(), "VEGAN should be formatted as 'Vegan'");
        assertEquals("Vegetarisch", Constituent.VEGETARIAN.toString(),
                "VEGETARIAN should be formatted as 'Vegetarisch'");
    }

    @Test
    @DisplayName("getEmoji() returns correct emoji for each constituent")
    void testGetEmoji() {
        assertEquals("🟢", Constituent.CELERY.getEmoji(), "CELERY should return 🟢");
        assertEquals("🦐", Constituent.CRUSTACEANS.getEmoji(), "CRUSTACEANS should return 🦐");
        assertEquals("🥚", Constituent.EGGS.getEmoji(), "EGGS should return 🥚");
        assertEquals("🐟", Constituent.FISH.getEmoji(), "FISH should return 🐟");
        assertEquals("🌾", Constituent.GLUTEN.getEmoji(), "GLUTEN should return 🌾");
        assertEquals("🥛", Constituent.LACTOSE.getEmoji(), "LACTOSE should return 🥛");
        assertEquals("🌸", Constituent.LUPIN.getEmoji(), "LUPIN should return 🌸");
        assertEquals("🐌", Constituent.MOLLUSCS.getEmoji(), "MOLLUSCS should return 🐌");
        assertEquals("🟠", Constituent.MUSTARD.getEmoji(), "MUSTARD should return 🟠");
        assertEquals("🌰", Constituent.NUTS.getEmoji(), "NUTS should return 🌰");
        assertEquals("🥜", Constituent.PEANUTS.getEmoji(), "PEANUTS should return 🥜");
        assertEquals("🌱", Constituent.SESAME.getEmoji(), "SESAME should return 🌱");
        assertEquals("🟤", Constituent.SOY.getEmoji(), "SOY should return 🟤");
        assertEquals("☁", Constituent.SULPHUR_DIOXIDE.getEmoji(), "SULPHUR_DIOXIDE should return ☁");
        assertEquals("🌱", Constituent.VEGAN.getEmoji(), "VEGAN should return 🌱");
        assertEquals("🥕", Constituent.VEGETARIAN.getEmoji(), "VEGETARIAN should return 🥕");
    }

    @Test
    @DisplayName("getEmoji() returns exception for null")
    void testGetEmojiNull() {
        assertThrows(NullPointerException.class, () -> {
            Constituent nullConstituent = null;
            // noinspection DataFlowIssue,ResultOfMethodCallIgnored
            nullConstituent.getEmoji();
        }, "getEmoji() should throw NullPointerException for null");
    }

    @Test
    @DisplayName("getIconColor() returns correct color for each constituent")
    void testGetIconColor() {
        assertEquals("#32CD32", Constituent.CELERY.getIconColor(), "CELERY should return #32CD32");
        assertEquals("#FF6347", Constituent.CRUSTACEANS.getIconColor(),
                "CRUSTACEANS should return #FF6347");
        assertEquals("#F0E68C", Constituent.EGGS.getIconColor(), "EGGS should return #F0E68C");
        assertEquals("#4682B4", Constituent.FISH.getIconColor(), "FISH should return #4682B4");
        assertEquals("#D4AF37", Constituent.GLUTEN.getIconColor(), "GLUTEN should return #D4AF37");
        assertEquals("#87CEEB", Constituent.LACTOSE.getIconColor(), "LACTOSE should return #87CEEB");
        assertEquals("#FF69B4", Constituent.LUPIN.getIconColor(), "LUPIN should return #FF69B4");
        assertEquals("#A0522D", Constituent.MOLLUSCS.getIconColor(), "MOLLUSCS should return #A0522D");
        assertEquals("#FFD700", Constituent.MUSTARD.getIconColor(), "MUSTARD should return #FFD700");
        assertEquals("#8B4513", Constituent.NUTS.getIconColor(), "NUTS should return #8B4513");
        assertEquals("#D2691E", Constituent.PEANUTS.getIconColor(), "PEANUTS should return #D2691E");
        assertEquals("#228B22", Constituent.SESAME.getIconColor(), "SESAME should return #228B22");
        assertEquals("#CD853F", Constituent.SOY.getIconColor(), "SOY should return #CD853F");
        assertEquals("#B0C4DE", Constituent.SULPHUR_DIOXIDE.getIconColor(),
                "SULPHUR_DIOXIDE should return #B0C4DE");
        assertEquals("#228B22", Constituent.VEGAN.getIconColor(), "VEGAN should return #228B22");
        assertEquals("#32CD32", Constituent.VEGETARIAN.getIconColor(),
                "VEGETARIAN should return #32CD32");
    }

    @Test
    @DisplayName("getIconColor() returns exception for null")
    void testGetIconColorNull() {
        assertThrows(NullPointerException.class, () -> {
            Constituent nullConstituent = null;
            // noinspection DataFlowIssue,ResultOfMethodCallIgnored
            nullConstituent.getIconColor();
        }, "getIconColor() should throw NullPointerException for null");
    }

    @Test
    @DisplayName("fromString() with null name throws NullPointerException")
    void testFromString() {
        assertEquals(Constituent.CELERY,
                Constituent.fromString("Sellerie"), "fromString() should return Constituent.CELERY");
        assertEquals(Constituent.CELERY,
                Constituent.fromString("  Sellerie  "), "fromString() should trim whitespace");
    }

    @Test
    @DisplayName("fromString() with invalid name throws IllegalArgumentException")
    void testFromStringInvalidName() {
        assertThrows(IllegalArgumentException.class, () -> Constituent.fromString("InvalidName"),
                "fromString() with invalid name should throw IllegalArgumentException");
    }

    @Test
    @DisplayName("fromString() with null name throws NullPointerException")
    void testFromStringNullName() {
        assertThrows(NullPointerException.class, () -> Constituent.fromString(null),
                "fromString() with null name should throw NullPointerException");
    }

    @Test
    @DisplayName("fromString() with empty name throws IllegalArgumentException")
    void testFromStringEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> Constituent.fromString("   "),
                "fromString() should throw IllegalArgumentException for empty or whitespace name");
        assertThrows(IllegalArgumentException.class, () -> Constituent.fromString(""),
                "fromString() should throw IllegalArgumentException for empty name");
    }

    @Test
    @DisplayName("isDietaryPreference() returns correct values")
    void testIsDietaryPreference() {
        for (Constituent test : Constituent.DIETARY_PREFERENCES) {
            assertTrue(test.isDietaryPreference(), test + " should be a dietary preference");
        }
        for (Constituent test : Constituent.ALLERGENS) {
            assertFalse(test.isDietaryPreference(), test + " should not be a dietary preference");
        }
    }

    @Test
    @DisplayName("testIsAllergen() returns correct values")
    void testIsAllergen() {
        for (Constituent test : Constituent.ALLERGENS) {
            assertTrue(test.isAllergen(), test + " should be a dietary preference");
        }
        for (Constituent test : Constituent.DIETARY_PREFERENCES) {
            assertFalse(test.isAllergen(), test + " should not be an allergen");
        }
    }
}