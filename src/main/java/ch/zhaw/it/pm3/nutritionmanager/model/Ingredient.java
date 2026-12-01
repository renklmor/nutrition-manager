package ch.zhaw.it.pm3.nutritionmanager.model;

import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

/**
 * Represents an ingredient used in recipes or meals.
 * Contains name, nutritional values (per 100g) and possible constituents.
 */
public class Ingredient implements Comparable<Ingredient> {
    @Getter
    private final String name;
    private final Map<NutritionalValue, Double> nutritionalValues;
    private final Set<Constituent> constituents;

    /**
     * Constructor for JSON deserialization.
     *
     * @param name              ingredient name
     * @param nutritionalValues map of nutritional values per 100g
     * @param constituents      set of constituents (e.g. allergens)
     */
    @JsonCreator
    public Ingredient(
            @JsonProperty("name") String name,
            @JsonProperty("nutritionalValues") Map<NutritionalValue, Double> nutritionalValues,
            @JsonProperty("constituents") Set<Constituent> constituents) {

        this.name = name;
        this.nutritionalValues = new EnumMap<>(NutritionalValue.class);
        if (nutritionalValues != null) {
            this.nutritionalValues.putAll(nutritionalValues);
        }

        this.constituents = new HashSet<>();
        if (constituents != null) {
            this.constituents.addAll(constituents);
        }
    }

    /**
     * Creates a new Ingredient with the given name.
     *
     * @param name ingredient name
     */
    public Ingredient(String name) {
        Objects.requireNonNull(name, "Ingredient name cannot be null.");
        name = name.trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Ingredient name cannot be empty or whitespace.");
        }
        this.name = name;
        this.nutritionalValues = new EnumMap<>(NutritionalValue.class);
        this.constituents = new HashSet<>();
    }

    /**
     * Copy constructor to create a new Ingredient based on an existing one.
     *
     * @param original the original ingredient to copy
     */
    public Ingredient(Ingredient original) {
        this.name = original.name;
        this.nutritionalValues = new EnumMap<>(original.nutritionalValues);
        this.constituents = new HashSet<>(original.constituents);
    }

    /**
     * Returns an unmodifiable view of the nutritional values per 100g.
     *
     * @return map of nutritional values
     */
    public Map<NutritionalValue, Double> getNutritionalValues() {
        return Collections.unmodifiableMap(nutritionalValues);
    }

    /**
     * Adds or updates a nutritional value per 100g.
     *
     * @param type  the nutritional value type (e.g. CALORIES, FAT)
     * @param value the amount of the nutritional value
     */
    public void addNutritionalValue(NutritionalValue type, double value) {
        Objects.requireNonNull(type, "Nutritional value type cannot be null.");
        if (value < 0) {
            throw new IllegalArgumentException("Nutritional value cannot be negative.");
        }
        this.nutritionalValues.put(type, value);
    }

    /**
     * Returns an unmodifiable view of the constituents.
     * Prevents external modification of the internal set.
     *
     * @return set of constituents
     */
    public Set<Constituent> getConstituents() {
        return Collections.unmodifiableSet(constituents);
    }

    /**
     * Adds a constituent (e.g. allergen or dietary element) to this ingredient.
     *
     * @param constituent the constituent to add
     */
    public void addConstituent(Constituent constituent) {
        Objects.requireNonNull(constituent, "Constituent cannot be null.");
        this.constituents.add(constituent);
    }

    /**
     * Returns the value for a specific nutritional type.
     *
     * @param type the nutritional value type (e.g. CALORIES, FAT)
     * @return the value, or {@code null} if not present
     */
    public Double getNutritionalValue(NutritionalValue type) {
        Objects.requireNonNull(type, "Nutritional value type cannot be null.");
        if (!nutritionalValues.containsKey(type)) {
            throw new IllegalArgumentException("Nutritional value not found: " + type);
        }
        return nutritionalValues.get(type);
    }

    /**
     * Returns a map containing all nutritional values scaled to the provided grams.
     * Missing values are treated as 0.0.
     *
     * @param grams the quantity in grams
     * @return a map with all {@link NutritionalValue} keys and their scaled amounts
     */
    public Map<NutritionalValue, Double> scaledNutritionalValues(double grams) {
        if (grams < 0) {
            throw new IllegalArgumentException("Grams must be positive");
        }
        Map<NutritionalValue, Double> scaled = new EnumMap<>(NutritionalValue.class);
        for (NutritionalValue value : NutritionalValue.getAllValues()) {
            double v;
            Double per100 = nutritionalValues.get(value);
            v = per100 == null ? 0.0 : (per100 * (grams / 100.0));
            scaled.put(value, v);
        }
        return scaled;
    }

    /**
     * Compares this ingredient to another by name (case-insensitive).
     *
     * @param other the ingredient to compare with
     * @return a negative integer, zero, or a positive integer as this ingredient
     *         is less than, equal to, or greater than the specified ingredient
     */
    @Override
    public int compareTo(Ingredient other) {
        Objects.requireNonNull(other, "Compared ingredient cannot be null.");
        return this.name.compareToIgnoreCase(other.name);
    }

    /**
     * Indicates whether this ingredient is equal to another object.
     * Two ingredients are considered equal if their names (case-insensitive),
     * nutritional values, and constituents are all equal.
     *
     * @param obj the object to compare with
     * @return true if all fields match, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ingredient other)) {
            return false;
        }

        if (!this.name.equalsIgnoreCase(other.name)) {
            return false;
        }

        for (NutritionalValue valueType : NutritionalValue.getAllValues()) {
            Double thisValue = this.nutritionalValues.get(valueType);
            Double otherValue = other.nutritionalValues.get(valueType);
            if (!Objects.equals(thisValue, otherValue)) {
                return false;
            }
        }

        Set<String> thisConstituents = this.constituents.stream()
                .map(Constituent::toString)
                .collect(Collectors.toSet());

        Set<String> otherConstituents = other.constituents.stream()
                .map(Constituent::toString)
                .collect(Collectors.toSet());

        return Objects.equals(thisConstituents, otherConstituents);
    }

    /**
     * Returns a hash code based on name, nutritional values (via getAllValues),
     * and constituent display names (via toString()).
     *
     * @return hash code for this ingredient
     */
    @Override
    public int hashCode() {
        List<Double> nutritionList = NutritionalValue.getAllValues().stream()
                .map(nutritionalValues::get)
                .toList();

        Set<String> constituentNames = constituents.stream()
                .map(Constituent::toString)
                .collect(Collectors.toSet());

        return Objects.hash(
                name.toLowerCase(),
                nutritionList,
                constituentNames);
    }

    /**
     * Returns the ingredient name as its string representation.
     *
     * @return the ingredient name
     */
    @Override
    public String toString() {
        return name;
    }
}