# Test Concept for Enum `NutritionalValue.java`

## 1. Introduction

The enum `NutritionalValue` describes the different nutritional values an ingredient can have.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                             | Description                                                |
|------------------------------------|------------------------------------------------------------|
| `toString(NutritionalValue value)` | returns the string representation of the nutritional value |
| `getUnit(NutritionalValue value)`  | returns the unit of the nutritional value                  |
| `getAllValues()`                   | returns all nutritional values                             |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `toOutputString(NutritionalValue value)`

| Equivalence Class | Inputs                           | Expected Output        | Testname                        |
|-------------------|----------------------------------|------------------------|---------------------------------|
| valid value       | `NutritionalValue.CALORIES`      | "Kalorien"             | `testToOutputStringValidValues` |
| valid value       | `NutritionalValue.FAT`           | "Fett"                 | `testToOutputStringValidValues` |
| valid value       | `NutritionalValue.CARBOHYDRATES` | "Kohlenhydrate"        | `testToOutputStringValidValues` |
| valid value       | `NutritionalValue.PROTEIN`       | "Eiweiss"              | `testToOutputStringValidValues` |
| valid value       | `NutritionalValue.FIBER`         | "Ballaststoffe"        | `testToOutputStringValidValues` |
| valid value       | `NutritionalValue.SUGAR`         | "Zucker"               | `testToOutputStringValidValues` |
| null              | `null`                           | `NullPointerException` | `testToOutputStringNull`        |

#### Method: `getUnit(NutritionalValue value)`

| Equivalence Class | Inputs                           | Expected Output        | Testname                 |
|-------------------|----------------------------------|------------------------|--------------------------|
| valid value       | `NutritionalValue.CALORIES`      | "kcal"                 | `testGetUnitValidValues` |
| valid value       | `NutritionalValue.FAT`           | "g"                    | `testGetUnitValidValues` |
| valid value       | `NutritionalValue.CARBOHYDRATES` | "g"                    | `testGetUnitValidValues` |
| valid value       | `NutritionalValue.PROTEIN`       | "g"                    | `testGetUnitValidValues` |
| valid value       | `NutritionalValue.FIBER`         | "g"                    | `testGetUnitValidValues` |
| valid value       | `NutritionalValue.SUGAR`         | "g"                    | `testGetUnitValidValues` |
| null              | `null`                           | `NullPointerException` | `testGetUnitNull`        |

#### Method: `getAllValues()`

| Equivalence Class | Inputs | Expected Output            | Testname           |
|-------------------|--------|----------------------------|--------------------|
| all Items         | –      | all items are returned     | `testGetAllValues` |
| correct order     | –      | items are in correct order | `testGetAllValues` |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `NutritionalValue.java` is completely tested with unit tests.