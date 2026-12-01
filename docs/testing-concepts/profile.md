# Test Concept for Class `Profile.java`

## 1. Introduction

The Profile class represents a user profile with dietary preferences and an OpenRouter API key configuration.
For testing, the dependency on AIUtility (used for API key validation) will be mocked to isolate the Profile class
behavior.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                                                    | Description                                           |
|-----------------------------------------------------------|-------------------------------------------------------|
| `Profile()`                                               | Default constructor                                   |
| `Profile(String openRouterKey)`                           | Constructor with API key parameter                    |
| `getAge()`                                                | Retrieves the age                                     |
| `setAge(int age)`                                         | Sets the age                                          |
| `getName()`                                               | Retrieves the name                                    |
| `setName(String name)`                                    | Sets the name                                         |
| `getGender()`                                             | Retrieves the gender                                  |
| `setGender(Gender gender)`                                | Sets the gender                                       |
| `getWeight()`                                             | Retrieves the weight                                  |
| `setWeight(int weight)`                                   | Sets the weight                                       |
| `getHeight()`                                             | Retrieves the height                                  |
| `setHeight(int height)`                                   | Sets the height                                       |
| `getActivity()`                                           | Retrieves the activity level                          |
| `setActivity(Activity activity)`                          | Sets the activity level                               |
| `getOpenRouterKey()`                                      | Retrieves the stored OpenRouter API key               |
| `setOpenRouterKey(String openRouterKey)`                  | Sets and validates the OpenRouter API key             |
| `getSelectedConstituents()`                               | Retrieves selected dietary constituents               |
| `setSelectedConstituents(List<Constituent> constituents)` | Sets selected dietary constituents                    |
| `loadFromJSON(String path)`                               | Loads profile data from a JSON file                   |
| `saveToJSON(String path)`                                 | Saves profile data to a JSON file                     |
| `calculateBMR()`                                          | Calculates basal metabolic rate (BMR)                 |
| `calculateDailyCalorieNeeds()`                            | Calculates daily calorie needs using BMR and activity |
| `equals(Object obj)`                                      | Compares two Profile objects for equality             |
| `hashCode()`                                              | Generates hash code for the Profile                   |

### 3.2 Equivalence Classes & Tests

#### Method: `Profile()`

| Equivalence Class | Inputs | Expected Output               | Testname                 |
|-------------------|--------|-------------------------------|--------------------------|
| default values    | none   | creates profile with defaults | `testDefaultConstructor` |

#### Method: `Profile(String openRouterKey)`

| Equivalence Class | Inputs       | Expected Output                   | Testname                    |
|-------------------|--------------|-----------------------------------|-----------------------------|
| valid API key     | "validKey"   | sets key successfully             | `testSetOpenRouterKeyValid` |
| invalid API key   | "invalidKey" | throws `IllegalArgumentException` | `testConstructorInvalidKey` |
| null input        | null         | throws `NullPointerException`     | `testSetOpenRouterKeyNull`  |

#### Method: `getAge()`

| Equivalence Class | Inputs | Expected Output | Testname            |
|-------------------|--------|-----------------|---------------------|
| default age       | none   | returns 0       | `testGetAgeDefault` |

#### Method: `setAge(int age)`

| Equivalence Class    | Inputs | Expected Output                   | Testname              |
|----------------------|--------|-----------------------------------|-----------------------|
| valid age            | 25     | sets age successfully             | `testSetAgeValid`     |
| negative age         | -5     | throws `IllegalArgumentException` | `testSetAgeNegative`  |
| excessively high age | 200    | throws `IllegalArgumentException` | `testSetAgeExcessive` |

#### Method: `getName()`

| Equivalence Class | Inputs | Expected Output | Testname             |
|-------------------|--------|-----------------|----------------------|
| default name      | none   | returns null    | `testGetNameDefault` |

#### Method: `setName(String name)`

| Equivalence Class | Inputs  | Expected Output                   | Testname           |
|-------------------|---------|-----------------------------------|--------------------|
| valid name        | "Alice" | sets name successfully            | `testSetNameValid` |
| empty name        | ""      | throws `IllegalArgumentException` | `testSetNameEmpty` |
| null input        | null    | throws `NullPointerException`     | `testSetNameNull`  |

#### Method: `getGender()`

| Equivalence Class | Inputs | Expected Output | Testname               |
|-------------------|--------|-----------------|------------------------|
| default gender    | none   | returns null    | `testGetGenderDefault` |

#### Method: `setGender(Gender gender)`

| Equivalence Class | Inputs | Expected Output               | Testname             |
|-------------------|--------|-------------------------------|----------------------|
| valid gender      | "MALE" | sets gender successfully      | `testSetGenderValid` |
| null input        | null   | throws `NullPointerException` | `testSetGenderNull`  |

#### Method: `getWeight()`

| Equivalence Class | Inputs | Expected Output | Testname               |
|-------------------|--------|-----------------|------------------------|
| default weight    | none   | returns 0       | `testGetWeightDefault` |

#### Method: `setWeight(int weight)`

| Equivalence Class | Inputs | Expected Output                   | Testname                 |
|-------------------|--------|-----------------------------------|--------------------------|
| valid weight      | 70     | sets weight successfully          | `testSetWeightValid`     |
| negative weight   | -10    | throws `IllegalArgumentException` | `testSetWeightNegative`  |
| zero weight       | 0      | throws `IllegalArgumentException` | `testSetWeightZero`      |
| excessive weight  | 9999   | throws `IllegalArgumentException` | `testSetWeightExcessive` |

#### Method: `getHeight()`

| Equivalence Class | Inputs | Expected Output | Testname               |
|-------------------|--------|-----------------|------------------------|
| default height    | none   | returns 0       | `testGetHeightDefault` |

#### Method: `setHeight(int height)`

| Equivalence Class | Inputs | Expected Output                   | Testname                 |
|-------------------|--------|-----------------------------------|--------------------------|
| valid height      | 175    | sets height successfully          | `testSetHeightValid`     |
| negative height   | -20    | throws `IllegalArgumentException` | `testSetHeightNegative`  |
| zero height       | 0      | throws `IllegalArgumentException` | `testSetHeightZero`      |
| excessive height  | 400    | throws `IllegalArgumentException` | `testSetHeightExcessive` |

#### Method: `getActivity()`

| Equivalence Class | Inputs | Expected Output | Testname                 |
|-------------------|--------|-----------------|--------------------------|
| default activity  | none   | returns null    | `testGetActivityDefault` |

#### Method: `setActivity(Activity activity)`

| Equivalence Class | Inputs     | Expected Output               | Testname               |
|-------------------|------------|-------------------------------|------------------------|
| valid activity    | "MODERATE" | sets activity successfully    | `testSetActivityValid` |
| null input        | null       | throws `NullPointerException` | `testSetActivityNull`  |

#### Method: `getOpenRouterKey()`

| Equivalence Class   | Inputs     | Expected Output | Testname                    |
|---------------------|------------|-----------------|-----------------------------|
| after valid key set | "validKey" | returns the key | `testSetOpenRouterKeyValid` |

#### Method: `setOpenRouterKey(String openRouterKey)`

| Equivalence Class | Inputs       | Expected Output                                                      | Testname                      |
|-------------------|--------------|----------------------------------------------------------------------|-------------------------------|
| valid API key     | "validKey"   | sets key successfully                                                | `testSetOpenRouterKeyValid`   |
| invalid API key   | "invalidKey" | throws `IllegalArgumentException`, old key remains stored in profile | `testSetOpenRouterKeyInvalid` |
| null input        | null         | throws `NullPointerException`                                        | `testSetOpenRouterKeyNull`    |

#### Method: `getSelectedConstituents()`

| Equivalence Class    | Inputs | Expected Output           | Testname                                  |
|----------------------|--------|---------------------------|-------------------------------------------|
| default constituents | none   | returns empty list        | `testGetSelectedConstituentsDefault`      |
| unmodifiable list    | none   | returns unmodifiable list | `testGetSelectedConstituentsUnmodifiable` |

#### Method: `setSelectedConstituents(List<Constituent> constituents)`

| Equivalence Class  | Inputs          | Expected Output                | Testname                           |
|--------------------|-----------------|--------------------------------|------------------------------------|
| valid constituents | [GLUTEN, VEGAN] | sets constituents successfully | `testSetSelectedConstituentsValid` |
| empty list         | []              | sets empty list successfully   | `testSetSelectedConstituentsEmpty` |
| null input         | null            | throws `NullPointerException`  | `testSetSelectedConstituentsNull`  |

#### Method: `loadFromJSON(String path)`

| Equivalence Class   | Inputs             | Expected Output                 | Testname                   |
|---------------------|--------------------|---------------------------------|----------------------------|
| valid JSON file     | "validPath.json"   | loads profile data successfully | `testLoadFromJSONValid`    |
| invalid JSON format | "invalidPath.json" | no exception, no profile        | `testLoadFromJSONInvalid`  |
| non-existent file   | "noFile.json"      | no exception, no profile        | `testLoadFromJSONNotFound` |
| path null           | null               | throws `NullPointerException`   | `testLoadFromJSONNull`     |

#### Method: `saveToJSON(String path)`

| Equivalence Class | Inputs           | Expected Output                 | Testname                |
|-------------------|------------------|---------------------------------|-------------------------|
| valid path        | "output.json"    | saves profile data successfully | `testSaveToJSONValid`   |
| invalid path      | "/invalid/path/" | throws `IOException`            | `testSaveToJSONInvalid` |
| path null         | null             | throws `NullPointerException`   | `testSaveToJSONNull`    |

#### Method: `calculateBMR()`

| Equivalence Class        | Inputs                                 | Expected Output                       | Testname                        |
|--------------------------|----------------------------------------|---------------------------------------|---------------------------------|
| valid male               | gender=MALE, valid weight/height/age   | returns correct BMR (Mifflin-St Jeor) | `testCalculateBMRValidMale`     |
| valid female             | gender=FEMALE, valid weight/height/age | returns correct BMR (Mifflin-St Jeor) | `testCalculateBMRValidFemale`   |
| missing gender           | gender=null                            | throws `IllegalStateException`        | `testCalculateBMRMissingGender` |
| invalid weight (too low) | weight below min                       | throws `IllegalStateException`        | `testCalculateBMRInvalidWeight` |
| invalid height (too low) | height below min                       | throws `IllegalStateException`        | `testCalculateBMRInvalidHeight` |
| invalid age (too low)    | age below min                          | throws `IllegalStateException`        | `testCalculateBMRInvalidAge`    |

#### Method: `calculateDailyCalorieNeeds()`

| Equivalence Class | Inputs                          | Expected Output                   | Testname                         |
|-------------------|---------------------------------|-----------------------------------|----------------------------------|
| valid inputs      | valid profile with activity set | returns BMR * activity multiplier | `testCalculateDailyCalorieNeeds` |

### Method: `equals(Object obj)`

| Equivalence Class                       | Inputs                                    | Expected Output                      | Testname                           |
|-----------------------------------------|-------------------------------------------|--------------------------------------|------------------------------------|
| same object                             | a == a                                    | returns true                         | `testEqualsSameObject`             |
| null comparison                         | obj == null                               | returns false                        | `testEqualsNull`                   |
| different class                         | obj of different type                     | returns false                        | `testEqualsDifferentClass`         |
| identical profiles                      | all fields equal                          | returns true                         | `testEqualsIdenticalProfiles`      |
| different profiles                      | any field differs (age/name/etc.)         | returns false                        | `testEqualsDifferentProfiles`      |
| different openRouterKey                 | identical except API key                  | returns false                        | `testEqualsDifferentOpenRouterKey` |
| different selectedConstituents          | identical except selectedConstituents     | returns false                        | `testEqualsDifferentConstituents`  |
| both names null and otherwise identical | name == null for both, other fields equal | returns true                         | `testEqualsBothNamesNull`          |
| symmetry and transitivity checks        | three identical profiles a,b,c            | equality is symmetric and transitive | `testEqualsSymmetryTransitivity`   |

#### Method: `hashCode()`

| Equivalence Class | Inputs                    | Expected Output                | Testname                       |
|-------------------|---------------------------|--------------------------------|--------------------------------|
| equal objects     | two identical profiles    | same hash code                 | `testHashCodeEqualObjects`     |
| different objects | two different profiles    | typically different hash codes | `testHashCodeDifferentObjects` |
| consistency       | same profile called twice | same hash code both times      | `testHashCodeConsistent`       |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `Profile.java` is completely tested with unit tests.
