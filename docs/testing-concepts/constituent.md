# Test Concept for Enum `Constituent.java`

## 1. Introduction

The enum `Constituents` describes the different constituents an ingredient can have.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                     | Description                                       |
|----------------------------|---------------------------------------------------|
| `getAllValues()`           | returns all constituents                          |
| `ALLERGENS`                | returns all allergen constituents                 |
| `DIETARY_PREFERENCES`      | returns all dietary preference constituents       |
| `toString()`               | returns the name of the constituent               |
| `getEmoji()`               | returns the emoji of the constituent              |
| `getIconColor()`           | returns the icon color of the constituent         |
| `fromString(String value)` | returns the constituent matching the name         |
| `isDietaryPreference()`    | checks if the constituent is a dietary preference |
| `isAllergen()`             | checks if the constituent is an allergen          |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `getAllValues()`

| Equivalence Class | Inputs | Expected Output            | Testname                             |
|-------------------|--------|----------------------------|--------------------------------------|
| all Items         |        | all items are returned     | `testGetAllValuesContainsAllInOrder` |
| correct order     |        | items are in correct order | `testGetAllValuesContainsAllInOrder` |
| unmodifiable list |        | list cannot be modified    | `testGetAllValuesUnmodifiable`       |

#### Method: `ALLERGENS`

| Equivalence Class | Inputs | Expected Output         | Testname                            |
|-------------------|--------|-------------------------|-------------------------------------|
| correct allergens |        | returns all allergens   | `testAllergensContainsCorrectItems` |
| unmodifiable list |        | list cannot be modified | `testAllergensUnmodifiable`         |

#### Method: `DIETARY_PREFERENCES`

| Equivalence Class           | Inputs | Expected Output         | Testname                             |
|-----------------------------|--------|-------------------------|--------------------------------------|
| correct dietary preferences |        | returns all preferences | `testDietaryPreferencesCorrectItems` |
| unmodifiable list           |        | list cannot be modified | `testDietaryPreferencesUnmodifiable` |

#### Method: `toString()`

| Equivalence Class | Inputs           | Expected Output | Testname                 |
|-------------------|------------------|-----------------|--------------------------|
| valid item        | all Constituents | correct String  | `testToStringFormatting` |

#### Method: `getEmoji()`

| Equivalence Class | Inputs           | Expected Output             | Testname           |
|-------------------|------------------|-----------------------------|--------------------|
| valid item        | all Constituents | correct Emoji               | `testGetEmoji`     |
| null              | null             | throws NullPointerException | `testGetEmojiNull` |

#### Method: `getIconColor()`

| Equivalence Class | Inputs           | Expected Output             | Testname               |
|-------------------|------------------|-----------------------------|------------------------|
| valid item        | all Constituents | correct Color               | `testGetIconColor`     |
| null              | null             | throws NullPointerException | `testGetIconColorNull` |

#### Method: `fromString(String value)`

| Equivalence Class | Inputs       | Expected Output          | Testname                    |
|-------------------|--------------|--------------------------|-----------------------------|
| Valid Name        | "Sellerie"   | Matching Enum            | `testFromString`            |
| Invalid Name      | ""           | IllegalArgumentException | `testFromStringInvalidName` |
| Null Name         | null         | NullPointerException     | `testFromStringNullName`    |
| Whitespace Name   | " "          | IllegalArgumentException | `testFromStringEmptyName`   |
| Trimmed Name      | " Sellerie " | MatchingEnum             | `testFromString`            |

#### Method: `isDietaryPreference()`

| Equivalence Class  | Inputs            | Expected Output | Testname                  |
|--------------------|-------------------|-----------------|---------------------------|
| dietary preference | all dietary prefs | true            | `testIsDietaryPreference` |
| non-dietary pref   | all others        | false           | `testIsDietaryPreference` |

#### Method: `isAllergen()`

| Equivalence Class | Inputs        | Expected Output | Testname         |
|-------------------|---------------|-----------------|------------------|
| allergen          | all allergens | true            | `testIsAllergen` |
| non-allergen      | all others    | false           | `testIsAllergen` |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `Constituent.java` is completely tested with unit tests.