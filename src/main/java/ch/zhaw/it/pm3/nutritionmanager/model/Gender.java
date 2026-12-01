package ch.zhaw.it.pm3.nutritionmanager.model;

/**
 * Enumeration representing different gender options.
 * Each gender has a German display name.
 */
public enum Gender {
    MALE("Männlich"),
    FEMALE("Weiblich"),
    DIVERSE("Divers");

    private final String name;

    Gender(String name) {
        this.name = name;
    }

    /**
     * Returns a string representation of the activity level.
     *
     * @return string representation
     */
    @Override
    public String toString() {
        return name;
    }
}
