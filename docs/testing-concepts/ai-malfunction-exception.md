# Test Concept for Exception `AIMalfunctionException.java`

## 1. Introduction

The exception `AIMalfunctionException` is used to indicate that an AI system has encountered a malfunction.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                                                    | Description                        |
|-----------------------------------------------------------|------------------------------------|
| `AIMalfunctionException(String message)`                  | constructor of the class           |
| `AIMalfunctionException(String message, Throwable cause)` | constructor with message and cause |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `AIMalfunctionException(String message)`

| Equivalence Class | Inputs        | Expected Output                                   | Testname                          |
|-------------------|---------------|---------------------------------------------------|-----------------------------------|
| valid message     | `"AI faulty"` | Exception created successfully with given message | `testConstructorWithValidMessage` |
| empty string      | `""`          | `IllegalArgumentException`                        | `testConstructorWithEmptyMessage` |
| null              | `null`        | `NullPointerException`                            | `testConstructorWithNullMessage`  |

#### Method: `AIMalfunctionException(String message, Throwable cause)`

| Equivalence Class         | Inputs                   | Expected Output                                   | Testname                                      |
|---------------------------|--------------------------|---------------------------------------------------|-----------------------------------------------|
| valid message             | `"AI faulty"`, exception | Exception created successfully with given message | `testConstructorWithValidMessageAndCause`     |
| empty string              | `""`, exception          | `IllegalArgumentException`                        | `testConstructorWithEmptyMessageAndCause`     |
| null                      | `null`, exception        | `NullPointerException`                            | `testConstructorWithNullMessageAndCause`      |
| valid message, null cause | `"AI faulty"`, `null`    | `NullPointerException`                            | `testConstructorWithValidMessageAndNullCause` |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `AIMalfunctionException.java` is completely tested with unit tests.