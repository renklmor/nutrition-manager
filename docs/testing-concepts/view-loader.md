# Test Concept for Enum `ViewLoader.java`

## 1. Introduction

The enum `ViewLoader` describes the different view loaders.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                   | Description                                    |
|--------------------------|------------------------------------------------|
| `getViewLoaderManager()` | returns the correct ViewLoaderManager instance |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `getViewLoaderManager()`

| Equivalence Class | Inputs          | Expected Output     | Testname                   |
|-------------------|-----------------|---------------------|----------------------------|
| Valid Values      | ALL enum values | Correct ViewLoaders | `testGetViewLoaderManager` |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `ViewLoader.java` is completely tested with unit tests.