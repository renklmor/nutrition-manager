package ch.zhaw.it.pm3.nutritionmanager.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.controller.DialogueUtilityClass;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

/**
 * Represents a user profile with dietary preferences and API configuration.
 */
public class Profile {
    private static final Logger logger = Logger.getLogger(Profile.class.getName());
    private static final int AGE_MAX = 150;
    private static final int AGE_MIN = 14;
    private static final int WEIGHT_MAX = 1000;
    private static final int WEIGHT_MIN = 40;
    private static final int HEIGHT_MAX = 300;
    private static final int HEIGHT_MIN = 130;

    @JsonProperty("apiKey") @Getter
    private String openRouterKey;

    @JsonProperty("constituents") @Setter @NonNull
    private Set<Constituent> selectedConstituents;

    @Getter
    private int age;

    @Getter
    private String name;

    @Getter @Setter @NonNull
    private Gender gender;

    @Getter
    private int weight;

    @Getter
    private int height;

    @Getter @Setter @NonNull
    private Activity activity;

    /**
     * Default Constructor.
     */
    public Profile() {
        this.selectedConstituents = new HashSet<>();
    }

    /**
     * Constructor with parameters.
     *
     * @param openRouterKey the OpenRouter API key
     */
    public Profile(String openRouterKey) {
        setOpenRouterKey(openRouterKey);
        this.selectedConstituents = new HashSet<>();
    }

    /**
     * Sets the age of the user.
     *
     * @param age the age to set
     * @throws IllegalArgumentException if age is negative or unreasonably high
     */
    public void setAge(int age) {
        if (age < AGE_MIN) {
            logger.log(Level.WARNING, "Attempt to set age below minimum: {0} (minimum: {1})",
                    new Object[]{age, AGE_MIN});
            throw new IllegalArgumentException(String.format(DialogueUtilityClass.ERROR_AGE_TOO_LOW, AGE_MIN));
        }
        if (age > AGE_MAX) {
            logger.log(Level.WARNING, "Attempt to set age above limit: {0} (limit: {1})", new Object[]{age, AGE_MAX});
            throw new IllegalArgumentException(String.format(DialogueUtilityClass.ERROR_AGE_TOO_HIGH, AGE_MAX));
        }
        this.age = age;
    }

    /**
     * Sets the name of the user.
     *
     * @param name the name to set
     * @throws IllegalArgumentException if name is null or empty
     */
    public void setName(String name) {
        Objects.requireNonNull(name, DialogueUtilityClass.ERROR_NAME_EMPTY);
        if (name.trim().isEmpty()) {
            logger.log(Level.WARNING, "Attempt to set empty name: {0}", new Object[]{name});
            throw new IllegalArgumentException(DialogueUtilityClass.ERROR_NAME_EMPTY);
        }
        this.name = name.trim();
    }

    /**
     * Sets the weight of the user.
     *
     * @param weight the weight to set in kilograms
     * @throws IllegalArgumentException if weight is negative or unreasonably high
     */
    public void setWeight(int weight) {
        if (weight < WEIGHT_MIN) {
            logger.log(
                    Level.WARNING,
                    "Attempt to set weight below minimum: {0} (minimum: {1})",
                    new Object[]{weight, WEIGHT_MIN});
            throw new IllegalArgumentException(String.format(DialogueUtilityClass.ERROR_WEIGHT_TOO_LOW, WEIGHT_MIN));
        }
        if (weight > WEIGHT_MAX) {
            logger.log(
                    Level.WARNING,
                    "Attempt to set weight above limit: {0} (limit: {1})",
                    new Object[]{weight, WEIGHT_MAX});
            throw new IllegalArgumentException(String.format(DialogueUtilityClass.ERROR_WEIGHT_TOO_HIGH, WEIGHT_MAX));
        }
        this.weight = weight;
    }

    /**
     * Sets the height of the user.
     *
     * @param height the height to set in centimeters
     * @throws IllegalArgumentException if height is negative or unreasonably high
     */
    public void setHeight(int height) {
        if (height < HEIGHT_MIN) {
            logger.log(
                    Level.WARNING,
                    "Attempt to set height below minimum: {0} (minimum: {1})",
                    new Object[]{height, HEIGHT_MIN});
            throw new IllegalArgumentException(String.format(DialogueUtilityClass.ERROR_HEIGHT_TOO_LOW, HEIGHT_MIN));
        }
        if (height > HEIGHT_MAX) {
            logger.log(
                    Level.WARNING,
                    "Attempt to set height above limit: {0} (limit: {1})",
                    new Object[]{height, HEIGHT_MAX});
            throw new IllegalArgumentException(String.format(DialogueUtilityClass.ERROR_HEIGHT_TOO_HIGH, HEIGHT_MAX));
        }
        this.height = height;
    }

    /**
     * Sets the OpenRouter API key after validating it.
     *
     * @param openRouterKey the OpenRouter API key to set
     * @throws IllegalArgumentException if the API key is invalid
     */
    public final void setOpenRouterKey(String openRouterKey) {
        Objects.requireNonNull(openRouterKey, DialogueUtilityClass.ERROR_API_KEY_NULL);
        if (!AIUtility.validateAPIKey(openRouterKey)) {
            throw new IllegalArgumentException(DialogueUtilityClass.ERROR_API_KEY_INVALID);
        }
        this.openRouterKey = openRouterKey;
    }

    /**
     * Gets the set of constituents for this profile.
     *
     * @return set of constituents
     */
    public Set<Constituent> getSelectedConstituents() {
        return Collections.unmodifiableSet(selectedConstituents);
    }

    /**
     * Calculates the Basal Metabolic Rate (BMR) using the Mifflin-St Jeor formula.
     * Requires that gender, weight (kg), height (cm) and age are set.
     *
     * @return BMR in kcal/day
     * @throws IllegalStateException if required profile fields are missing
     */
    public double calculateBMR() {
        if (gender == null) {
            throw new IllegalStateException(DialogueUtilityClass.ERROR_GENDER_REQUIRED_FOR_BMR);
        }
        if (weight < WEIGHT_MIN || weight > WEIGHT_MAX) {
            throw new IllegalStateException(DialogueUtilityClass.ERROR_WEIGHT_INVALID_FOR_BMR);
        }
        if (height < HEIGHT_MIN || height > HEIGHT_MAX) {
            throw new IllegalStateException(
                String.format(DialogueUtilityClass.ERROR_HEIGHT_INVALID_FOR_BMR, HEIGHT_MIN, HEIGHT_MAX));
        }
        if (age < AGE_MIN) {
            throw new IllegalStateException(String.format(DialogueUtilityClass.ERROR_AGE_INVALID_FOR_BMR, AGE_MIN));
        }

        double bmr = 10.0 * weight + 6.25 * height - 5.0 * age;
        if (gender == Gender.MALE) {
            bmr += 5.0;
        } else {
            bmr -= 161.0;
        }
        return bmr;
    }

    /**
     * Calculates the estimated daily calorie needs based on BMR and activity level.
     *
     * @return estimated daily calorie needs in kcal/day
     */
    public double calculateDailyCalorieNeeds() {
        double bmr = calculateBMR();
        return bmr * activity.getBMRMultiplier();
    }

    /**
     * Compares this profile with the specified object for equality.
     * Two profiles are considered equal if they have the same age, weight, height,
     * name, gender, openRouterKey, selectedConstituents, and activity level.
     *
     * @param obj the object to be compared for equality with this profile
     * @return true if the specified object is equal to this profile, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Profile profile = (Profile) obj;
        return age == profile.age
            && weight == profile.weight
            && height == profile.height
            && Objects.equals(name, profile.name)
            && gender == profile.gender
            && Objects.equals(openRouterKey, profile.openRouterKey)
            && Objects.equals(selectedConstituents, profile.selectedConstituents)
            && activity == profile.activity;
    }

    /**
     * Returns a hash code value for this profile.
     * The hash code is calculated based on all fields used in the equals method
     * to ensure that equal objects have equal hash codes.
     *
     * @return a hash code value for this profile
     */
    @Override
    public int hashCode() {
        return Objects.hash(age, weight, height, name, gender, openRouterKey, selectedConstituents, activity);
    }
}
