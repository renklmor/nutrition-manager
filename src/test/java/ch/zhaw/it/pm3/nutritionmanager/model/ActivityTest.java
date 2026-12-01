package ch.zhaw.it.pm3.nutritionmanager.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ActivityTest {

    @Test
    @DisplayName("Tests getDescription method of Activity enum")
    void testGetDescription() {
        assertEquals("Wenig aktiv\n1-2x pro Woche", Activity.LOW.getDescription(),
                "Description for LOW activity level is incorrect");
        assertEquals("Moderat aktiv\n3-5x pro Woche", Activity.MEDIUM.getDescription(),
                "Description for MEDIUM activity level is incorrect");
        assertEquals("Sehr aktiv\n6-7x pro Woche", Activity.HIGH.getDescription(),
                "Description for HIGH activity level is incorrect");
    }

    @Test
    @DisplayName("Tests getName method of Activity enum")
    void testGetName() {
        assertEquals("Niedrig", Activity.LOW.getName(),
                "Name for LOW activity level is incorrect");
        assertEquals("Mittel", Activity.MEDIUM.getName(),
                "Name for MEDIUM activity level is incorrect");
        assertEquals("Hoch", Activity.HIGH.getName(),
                "Name for HIGH activity level is incorrect");
    }

    @Test
    @DisplayName("Tests getAllValues method of Activity enum")
    void testGetAllValues() {
        List<Activity> activities = Activity.getAllValues();
        assertEquals(3, activities.size(), "There should be 3 activity levels");
        assertEquals(Activity.LOW, activities.get(0), "First activity level should be LOW");
        assertEquals(Activity.MEDIUM, activities.get(1), "Second activity level should be MEDIUM");
        assertEquals(Activity.HIGH, activities.get(2), "Third activity level should be HIGH");
        assertThrows(UnsupportedOperationException.class, () -> activities.add(Activity.LOW),
                "The returned list should be unmodifiable");
    }

    @Test
    @DisplayName("Tests toString method of Activity enum")
    void testToString() {
        assertEquals("Niedrig, Wenig aktiv\n1-2x pro Woche", Activity.LOW.toString(),
                "toString for LOW activity level is incorrect");
        assertEquals("Mittel, Moderat aktiv\n3-5x pro Woche", Activity.MEDIUM.toString(),
                "toString for MEDIUM activity level is incorrect");
        assertEquals("Hoch, Sehr aktiv\n6-7x pro Woche", Activity.HIGH.toString(),
                "toString for HIGH activity level is incorrect");
    }

    @Test
    @DisplayName("Tests getBMRMultiplier method of Activity enum")
    void testGetBMRMultiplier() {
        assertEquals(1.2, Activity.LOW.getBMRMultiplier(),
                "BMR Multiplier for LOW activity level is incorrect");
        assertEquals(1.55, Activity.MEDIUM.getBMRMultiplier(),
                "BMR Multiplier for MEDIUM activity level is incorrect");
        assertEquals(1.9, Activity.HIGH.getBMRMultiplier(),
                "BMR Multiplier for HIGH activity level is incorrect");
    }
}