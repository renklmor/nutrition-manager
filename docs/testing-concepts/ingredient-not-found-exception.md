# Test Concept for Exception `IngredientNotFoundException.java`

## 1. Introduction

The exception `IngredientNotFoundException` is used if an ingredient can't be found.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                                        | Description              |
|-----------------------------------------------|--------------------------|
| `IngredientNotFoundException(String message)` | constructor of the class |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `IngredientNotFoundException(String message)`

| Equivalence Class | Inputs                   | Expected Output                                   | Testname                          |
|-------------------|--------------------------|---------------------------------------------------|-----------------------------------|
| valid message     | `"Ingredient not found"` | Exception created successfully with given message | `testConstructorWithValidMessage` |
| empty string      | `""`                     | `IllegalArgumentException`                        | `testConstructorWithEmptyMessage` |
| null              | `null`                   | `NullPointerException`                            | `testConstructorWithNullMessage`  |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `IngredientNotFoundException.java` is completely tested with unit tests.