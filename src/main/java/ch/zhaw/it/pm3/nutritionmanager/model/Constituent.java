package ch.zhaw.it.pm3.nutritionmanager.model;

import java.util.List;
import java.util.Objects;

import lombok.Getter;

/**
 * Enum representing possible constituents that can be part of an ingredient.
 * These include common allergens or dietary restrictions.
 */
public enum Constituent {
    CELERY("Sellerie", "🟢", "#32CD32"),
    CRUSTACEANS("Krebstiere", "🦐", "#FF6347"),
    EGGS("Eier", "🥚", "#F0E68C"),
    FISH("Fisch", "🐟", "#4682B4"),
    GLUTEN("Gluten", "🌾", "#D4AF37"),
    LACTOSE("Laktose", "🥛", "#87CEEB"),
    LUPIN("Lupinen", "🌸", "#FF69B4"),
    MOLLUSCS("Weichtiere", "🐌", "#A0522D"),
    MUSTARD("Senf", "🟠", "#FFD700"),
    NUTS("Nüsse", "🌰", "#8B4513"),
    PEANUTS("Erdnüsse", "🥜", "#D2691E"),
    SESAME("Sesam", "🌱", "#228B22"),
    SOY("Soja", "🟤", "#CD853F"),
    SULPHUR_DIOXIDE("Schwefeldioxid", "☁", "#B0C4DE"),
    VEGAN("Vegan", "🌱", "#228B22"),
    VEGETARIAN("Vegetarisch", "🥕", "#32CD32");

    public static final List<Constituent> ALLERGENS = List.of(
        CELERY, CRUSTACEANS, EGGS, FISH, GLUTEN, LACTOSE, LUPIN,
        MOLLUSCS, MUSTARD, NUTS, PEANUTS, SESAME, SOY, SULPHUR_DIOXIDE
    );
    public static final List<Constituent> DIETARY_PREFERENCES = List.of(VEGAN, VEGETARIAN);

    private final String displayName;
    @Getter
    private final String emoji;
    @Getter
    private final String iconColor;

    /**
     * Constructor for Constituent enum.
     *
     * @param displayName the display name of the constituent
     * @param emoji       the emoji representing the constituent
     * @param iconColor       the iconColor associated with the constituent
     */
    Constituent(String displayName, String emoji, String iconColor) {
        this.displayName = displayName;
        this.emoji = emoji;
        this.iconColor = iconColor;
    }

    /**
     * Returns all available constituents as a list of strings.
     *
     * @return list of constituents.
     */
    public static List<Constituent> getAllValues() {
        return List.of(values());
    }
    
    /**
     * Checks if this constituent is an allergen.
     *
     * @return true if this constituent is an allergen, false otherwise
     */
    public boolean isDietaryPreference() {
        return DIETARY_PREFERENCES.contains(this);
    }

    /**
     * Checks if this constituent is a dietary preference.
     *
     * @return true if this constituent is a dietary preference, false otherwise
     */
    public boolean isAllergen() {
        return ALLERGENS.contains(this);
    }

    /**
     * Returns the constituent name in a human-readable format
     * with the first letter capitalized and the rest in lowercase.
     *
     * @return formatted constituent name
     */
    @Override
    public String toString() {
        return displayName;
    }

    /**
     * Converts a string representation to a Constituent enum value.
     * Supports matching by display name.
     *
     * @param value the string value to convert
     * @return the corresponding Constituent enum value
     * @throws IllegalArgumentException if no matching constituent is found
     */
    public static Constituent fromString(String value) {
        Objects.requireNonNull(value);
        value = value.trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be empty");
        }

        for (Constituent constituent : values()) {
            if (constituent.displayName.equalsIgnoreCase(value)) {
                return constituent;
            }
        }

        throw new IllegalArgumentException("No constituent found for value: " + value);
    }
}