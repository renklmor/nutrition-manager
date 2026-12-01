# Test Concept for Enum `Activity.java`

## 1. Introduction

The enum `Activity` describes the different activity levels a user can have.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method               | Description                                       |
|----------------------|---------------------------------------------------|
| `getDescription()`   | returns the string description of the activity    |
| `getName()`          | returns the name of the activity                  |
| `getAllValues()`     | returns all activity levels                       |
| `toString()`         | returns the string representation of the activity |
| `getBMRMultiplier()` | returns the BMR multiplier for the activity level |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `getDescription()`

| Equivalence Class | Inputs          | Expected Output            | Testname             |
|-------------------|-----------------|----------------------------|----------------------|
| Valid Values      | ALL enum values | Corresponding descriptions | `testGetDescription` |

#### Method: `getName()`

| Equivalence Class | Inputs          | Expected Output     | Testname      |
|-------------------|-----------------|---------------------|---------------|
| Valid Values      | ALL enum values | Corresponding names | `testGetName` |

#### Method: `getAllValues()`

| Equivalence Class | Inputs | Expected Output            | Testname           |
|-------------------|--------|----------------------------|--------------------|
| all Items         | –      | all items are returned     | `testGetAllValues` |
| correct order     | –      | items are in correct order | `testGetAllValues` |
| immutable list    | –      | returned list is immutable | `testGetAllValues` |

#### Method: `toString()`

| Equivalence Class | Inputs          | Expected Output            | Testname       |
|-------------------|-----------------|----------------------------|----------------|
| Valid Values      | ALL enum values | Corresponding descriptions | `testToString` | 

#### Method: `getBMRMultiplier()`

| Equivalence Class | Inputs          | Expected Output               | Testname               |
|-------------------|-----------------|-------------------------------|------------------------|
| Valid Values      | ALL enum values | Corresponding BMR multipliers | `testGetBMRMultiplier` |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `Activity.java` is completely tested with unit tests.