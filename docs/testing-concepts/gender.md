# Test Concept for Enum `Gender.java`

## 1. Introduction

The enum `Gender` describes the different genders a user can have.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method             | Description                                       |
|--------------------|---------------------------------------------------|
| `toString()`       | returns the stringRepresentation of the gender    |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `toString()`

| Equivalence Class | Inputs          | Expected Output            | Testname       |
|-------------------|-----------------|----------------------------|----------------|
| Valid Values      | ALL enum values | Corresponding names        | `testToString` | 

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `Gender.java` is completely tested with unit tests.