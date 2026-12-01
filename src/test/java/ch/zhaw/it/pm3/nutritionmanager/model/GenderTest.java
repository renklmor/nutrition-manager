package ch.zhaw.it.pm3.nutritionmanager.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GenderTest {
    @Test
    @DisplayName("toString returns correct string representation")
    void testToString() {
        assertEquals("Weiblich", Gender.FEMALE.toString(), 
            "toString should return the correct string representation(Weiblich)");
        assertEquals("Männlich", Gender.MALE.toString(), 
            "toString should return the correct string representation(Männlich)");
        assertEquals("Divers", Gender.DIVERSE.toString(), 
            "toString should return the correct string representation(Divers)");
    }
}
