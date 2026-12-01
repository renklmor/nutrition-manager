package ch.zhaw.it.pm3.nutritionmanager.model;

import java.util.List;

import lombok.Getter;

/**
 * Enum representing activity levels.
 */
@Getter
public enum Activity {
    LOW("Niedrig", "Wenig aktiv\n1-2x pro Woche", 1.2),
    MEDIUM("Mittel", "Moderat aktiv\n3-5x pro Woche", 1.55),
    HIGH("Hoch", "Sehr aktiv\n6-7x pro Woche", 1.9);

    private final String name;
    private final String description;
    private final double multiplier;

    /**
     * Constructor for Activity enum.
     *
     * @param name        the name of the activity level
     * @param description the description of the activity level
     * @param multiplier  the BMR multiplier for the activity level
     */
    Activity(String name, String description, double multiplier) {
        this.name = name;
        this.description = description;
        this.multiplier = multiplier;
    }

    /**
     * Returns all activity levels as a list.
     *
     * @return list of all activity levels
     */
    public static List<Activity> getAllValues() {
        return List.of(Activity.values());
    }

    /**
     * Returns a string representation of the activity level.
     *
     * @return string representation
     */
    @Override
    public String toString() {
        return name + ", " + description;
    }

    /**
     * Returns the multiplier associated with the activity level.
     *
     * @return the activity multiplier
     */
    public double getBMRMultiplier() {
        return multiplier;
    }
}
