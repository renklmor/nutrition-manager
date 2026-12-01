# Test Concept for Class `FoodBible.java`

## 1. Introduction

The class `FoodBible` is a repository managing ingredient information. It provides methods to retrieve ingredients by
name and adds new ingredients if they are not found. Not all fine exceptions can be tested, because some depend on
external behaviour.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated
- **Mocking Framework:** Mockito

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                            | Description                                                        |
|-----------------------------------|--------------------------------------------------------------------|
| `FoodBible()`                     | Private constructor – ensures proper initialization                |
| `getOrAddIngredient(String name)` | Retrieves an ingredient by name, or creates and adds it if missing |
| `storeFoodBibleInJSON()`          | Persists the repository into a JSON file                           |
| `loadFoodBibleFromJSON()`         | Loads ingredients from a JSON file back into the repository        |
| `clear()`                         | Clears the FoodBible (for testing purposes)                        |

### 3.2 Equivalence Classes & Tests

#### Method: `FoodBible()`

| Equivalence Class     | Inputs | Expected Output                                                          | Testname                   |
|-----------------------|--------|--------------------------------------------------------------------------|----------------------------|
| static initialization | none   | repository initialized successfully, known item (e.g. “Salt”) is present | `testStaticInitialization` |

#### Method: `getOrAddIngredient(String name)`

| Equivalence Class       | Inputs                           | Expected Output                                                             | Test Name                               |
|-------------------------|----------------------------------|-----------------------------------------------------------------------------|-----------------------------------------|
| Ingredient exists       | Valid existing name (“Salz”)     | Returns **new instance**, same logical data, not same reference             | `testGetOrAddIngredientExists`          |
| Ingredient missing      | New valid name (“Drachenfrucht”) | Creates new ingredient, normalized capitalization, calls mocked AIUtility   | `testGetOrAddIngredientAddsNew`         |
| Empty name              | `""`                             | Throws `IllegalArgumentException`                                           | `testGetOrAddIngredientEmptyString`     |
| Null name               | `null`                           | Throws `NullPointerException`                                               | `testGetOrAddIngredientNull`            |
| Case-insensitive lookup | “salz” vs. “SALZ”                | Retrieves identical data (name, nutrients, constituents) regardless of case | `testGetOrAddIngredientCaseInsensitive` |

#### Method: `storeFoodBibleInJSON()` & `loadFoodBibleFromJSON()`

| Equivalence Class         | Inputs                           | Expected Output                                                   | Test Name         |
|---------------------------|----------------------------------|-------------------------------------------------------------------|-------------------|
| JSON serialization & load | Repository with known ingredient | JSON file created, non-empty, correct reloading, values preserved | `testJsonParsing` |

#### Method: `clear()`

| Equivalence Class | Inputs | Expected Output                      | Test Name         |
|-------------------|--------|--------------------------------------|-------------------|
| Clear repository  | N/A    | Repository is empty after clear call | `testClearMethod` |

### 3.3 Mocking Behavior

| Dependency                                    | Mock Type   | Purpose                                       |
|-----------------------------------------------|-------------|-----------------------------------------------|
| `AIUtility.getNutritionalValues(Ingredient)`  | static mock | Prevents API call, verifies invocation count. |
| `AIUtility.getIngredientConstituents(String)` | static mock | Returns deterministic test data (`[GLUTEN]`). |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `86%`
- Line Coverage: `88%`
- Branch Coverage: `83%`

## 5. Conclusion

The class `FoodBible.java` is partially tested. Not all exception paths are covered due to external dependencies. The
tests ensure that the main functionalities of retrieving and adding ingredients, as well as JSON serialization, work