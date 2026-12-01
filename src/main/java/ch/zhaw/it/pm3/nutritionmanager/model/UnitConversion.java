package ch.zhaw.it.pm3.nutritionmanager.model;

import lombok.Getter;

/**
 * Enum for unit conversions to grams.
 */
@Getter
public enum UnitConversion {
    GRAM("Gramm", 1.0),
    KILOGRAM("Kilogramm", 1000.0),
    MILLIGRAM("Milligramm", 0.001),
    OUNCE("Unze", 28.3495),
    POUND("Pfund", 453.592),
    TEASPOON("Teeloeffel", 4.0),
    TABLESPOON("Essloeffel", 14.0),
    CUP("Tasse", 240.0),
    LITER("Liter", 1000.0),
    DECILITER("Deciliter", 100.0),
    MILLILITER("Milliliter", 1.0),
    FLUID_OUNCE("fluessige Unze", 29.5735),
    GALLON("Gallone", 3785.41),
    QUART("Quart", 946.353),
    PINT("Pint", 473.176),
    PIECE("Stueck", 1.0),
    NONE("", 1.0);

    private final String unitName;
    private final double toGramFactor;

    /**
     * Constructor for the enum values.
     *
     * @param unitName the name of the unit
     * @param toGramFactor the conversion factor to grams
     */
    UnitConversion(String unitName, double toGramFactor) {
        this.unitName = unitName;
        this.toGramFactor = toGramFactor;
    }

    /**
     * Converts the given amount in string to grams.
     *
     * @param amountStr the amount string to convert
     *
     * @return the amount in grams.
     * @throws IllegalArgumentException if the provided amount cannot be parsed as a number
     */
    public double convertToGrams(String amountStr) {
        String[] splitText = amountStr.split(" ");
        try {
            double amount = Double.parseDouble(splitText[0]);
            return amount * toGramFactor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid amount: " + amountStr);
        }
    }

    /**
     * Parses a string to find the corresponding UnitConversion enum value.
     *
     * @param text the input string containing the unit
     * @return the corresponding UnitConversion enum value
     */
    public static UnitConversion fromString(String text) {
        String[] splitText = text.split(" ");
        UnitConversion unitToConvert = NONE;
        for (UnitConversion unit : UnitConversion.values()) {
            if (unit.getUnitName().equalsIgnoreCase(splitText[splitText.length - 1])) {
                unitToConvert = unit;
            }
        }
        return unitToConvert;
    }
}
