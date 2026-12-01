package ch.zhaw.it.pm3.nutritionmanager.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collection;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the NutritionalValue enum.
 */
class NutritionalValueTest {

    @Test
    @DisplayName("toOutputString() – gibt für jedes Enum den richtigen Namen zurück")
    void testToOutputStringValidValues() {
        assertEquals("Kalorien",
                NutritionalValue.toOutputString(NutritionalValue.CALORIES),
                "Der Name für Kalorien sollte korrekt sein");
        assertEquals("Eiweiss",
                NutritionalValue.toOutputString(NutritionalValue.PROTEIN),
                "Der Name für Eiweiss sollte korrekt sein");
        assertEquals("Kohlenhydrate",
                NutritionalValue.toOutputString(NutritionalValue.CARBOHYDRATES),
                "Der Name für Kohlenhydrate sollte korrekt sein");
        assertEquals("Zucker",
                NutritionalValue.toOutputString(NutritionalValue.SUGAR),
                "Der Name für Zucker sollte korrekt sein");
        assertEquals("Ballaststoffe",
                NutritionalValue.toOutputString(NutritionalValue.FIBER),
                "Der Name für Ballaststoffe sollte korrekt sein");
        assertEquals("Fett",
                NutritionalValue.toOutputString(NutritionalValue.FAT),
                "Der Name für Fett sollte korrekt sein");
    }

    @Test
    @DisplayName("toOutputString() – null als Input führt zu NullPointerException")
    void testToOutputStringNull() {
        assertThrows(NullPointerException.class,
                () -> NutritionalValue.toOutputString(null),
                "Null als Input sollte eine NullPointerException werfen");
    }

    @Test
    @DisplayName("getUnit() – gibt korrekte Einheiten zurück")
    void testGetUnitValidValues() {
        assertEquals("kcal", NutritionalValue.getUnit(NutritionalValue.CALORIES),
                "Die Einheit für Kalorien sollte kcal sein");
        assertEquals("g", NutritionalValue.getUnit(NutritionalValue.PROTEIN),
                "Die Einheit für Eiweiss sollte g sein");
        assertEquals("g", NutritionalValue.getUnit(NutritionalValue.CARBOHYDRATES),
                "Die Einheit für Kohlenhydrate sollte g sein");
        assertEquals("g", NutritionalValue.getUnit(NutritionalValue.SUGAR),
                "Die Einheit für Zucker sollte g sein");
        assertEquals("g", NutritionalValue.getUnit(NutritionalValue.FIBER),
                "Die Einheit für Ballaststoffe sollte g sein");
        assertEquals("g", NutritionalValue.getUnit(NutritionalValue.FAT),
                "Die Einheit für Fett sollte g sein");
    }

    @Test
    @DisplayName("getUnit() – null als Input führt zu NullPointerException")
    void testGetUnitNull() {
        assertThrows(NullPointerException.class,
                () -> NutritionalValue.getUnit(null),
                "Null als Input sollte eine NullPointerException werfen");
    }

    @Test
    @DisplayName("getAllValues() – enthält alle Enum-Werte in richtiger Reihenfolge")
    void testGetAllValues() {
        Collection<NutritionalValue> expected = List.of(
                NutritionalValue.CALORIES,
                NutritionalValue.PROTEIN,
                NutritionalValue.CARBOHYDRATES,
                NutritionalValue.SUGAR,
                NutritionalValue.FIBER,
                NutritionalValue.FAT
        );

        Collection<NutritionalValue> actual = NutritionalValue.getAllValues();

        assertEquals(expected.size(), actual.size(),
                "Alle Enum-Werte sollten enthalten sein");
        assertIterableEquals(expected, actual,
                "Enum-Werte sollten in richtiger Reihenfolge zurückgegeben werden");
    }
}