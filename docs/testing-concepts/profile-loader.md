# Test Concept for Class `ProfileLoader.java`

## 1. Introduction

The class `ProfileLoader` loads the profile view.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method            | Description                                 |
|-------------------|---------------------------------------------|
| `ProfileLoader()` | calls ViewLoaderManager with the right fxml |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `ProfileLoader()`

| Equivalence Class | Inputs | Expected Output                             | Testname            |
|-------------------|--------|---------------------------------------------|---------------------|
| works             | none   | calls ViewLoaderManager with the right fxml | `testProfileLoader` |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `ProfileLoader.java` is completely tested with unit tests.