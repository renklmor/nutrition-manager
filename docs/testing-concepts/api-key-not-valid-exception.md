# Test Concept for Exception `ApiKeyNotValidException.java`

## 1. Introduction

The exception `ApiKeyNotValidException` is used if the API key is not valid.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                                    | Description              |
|-------------------------------------------|--------------------------|
| `ApiKeyNotValidException(String message)` | constructor of the class |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `ApiKeyNotValidException(String message)`

| Equivalence Class | Inputs                   | Expected Output                                   | Testname                          |
|-------------------|--------------------------|---------------------------------------------------|-----------------------------------|
| valid message     | `"API key is not valid"` | Exception created successfully with given message | `testConstructorWithValidMessage` |
| empty string      | `""`                     | `IllegalArgumentException`                        | `testConstructorWithEmptyMessage` |
| null              | `null`                   | `NullPointerException`                            | `testConstructorWithNullMessage`  |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `ApiKeyNotValidException.java` is completely tested with unit tests.