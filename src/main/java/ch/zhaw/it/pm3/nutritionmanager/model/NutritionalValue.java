package ch.zhaw.it.pm3.nutritionmanager.model;

import java.util.Arrays;
import java.util.Collection;

/**
 * Enum representing different nutritional values.
 */
public enum NutritionalValue {
    CALORIES,
    PROTEIN,
    CARBOHYDRATES,
    SUGAR,
    FIBER,
    FAT;

    /**
     * Converts a NutritionalValue enum to its string representation.
     *
     * @param value the NutritionalValue enum.
     * @return the string representation
     */
    public static String toOutputString(NutritionalValue value) {
        return switch (value) {
            case CALORIES -> "Kalorien";
            case PROTEIN -> "Eiweiss";
            case CARBOHYDRATES -> "Kohlenhydrate";
            case SUGAR -> "Zucker";
            case FIBER -> "Ballaststoffe";
            case FAT -> "Fett";
        };
    }

    /**
     * Gets the unit of measurement for a given NutritionalValue.
     *
     * @param value the NutritionalValue enum.
     * @return the unit of measurement as a string.
     */
    public static String getUnit(NutritionalValue value) {
        return switch (value) {
            case CALORIES -> "kcal";
            case PROTEIN, CARBOHYDRATES, SUGAR, FIBER, FAT -> "g";
        };
    }

    /**
     * Gets a collection of all NutritionalValue enums.
     *
     * @return a collection of all NutritionalValue enums.
     */
    public static Collection<NutritionalValue> getAllValues() {
        return Arrays.asList(NutritionalValue.values());
    }
}
