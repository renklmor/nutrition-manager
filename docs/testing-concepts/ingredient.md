# Test Concept for Class `Ingredient.java`

## 1. Introduction

The class `Ingredient` describes the different constituents an ingredient can have.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                                                                                                    | Description                                       |
|-----------------------------------------------------------------------------------------------------------|---------------------------------------------------|
| `Ingredient(String name)`                                                                                 | Constructor of this class                         |
| `Ingredient(Ingredient original)`                                                                         | Copy constructor of this class                    |
| `Ingredient(String name, Map<NutritionalValue, Double> nutritionalValues, Set<Constituent> constituents)` | Constructor with all parameters                   |
| `getName()`                                                                                               | Returns the name of the ingredient                |
| `getNutritionalValues()`                                                                                  | Returns the nutritional values of the ingredient  |
| `addNutritionalValue(NutritionalValue type, double value)`                                                | Adds a nutritional value to the ingredient        |
| `getConstituents()`                                                                                       | Returns the constituents of the ingredient        |
| `addConstituent(Constituent constituent)`                                                                 | Adds a constituent to the ingredient              |
| `getNutritionalValue(NutritionalValue type)`                                                              | Returns the value of a specific nutritional value |
| `compareTo(Ingredient other)`                                                                             | Compares this ingredient to another               |
| `equals(Object obj)`                                                                                      | Checks equality between this and another object   |
| `hashCode()`                                                                                              | Returns the hash code of this ingredient          |
| `toString()`                                                                                              | Returns string representation of the ingredient   |
| `scaledNutritionalValues(double grams)`                                                                   | Returns scaled nutritional values                 |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `Ingredient(String name)`

| Equivalence Class | Inputs    | Expected Output          | Testname                    |
|-------------------|-----------|--------------------------|-----------------------------|
| Valid Name        | "Sugar"   | Instance of Ingredient   | `testConstructorAndGetName` |
| Invalid Name      | ""        | IllegalArgumentException | `testConstructorEmptyName`  |
| Null Name         | null      | NullPointerException     | `testConstructorNullName`   |
| Whitespace Name   | " "       | IllegalArgumentException | `testConstructorEmptyName`  |
| Trimmed Name      | " Sugar " | Instance of "Sugar"      | `testConstructorAndGetName` |

#### Method: `Ingredient(Ingredient original)`

| Equivalence Class | Inputs           | Expected Output      | Testname                      |
|-------------------|------------------|----------------------|-------------------------------|
| Full Copy         | Valid Ingredient | Full Copy created    | `testCopyConstructorFullCopy` |
| Null Ingredient   | null             | NullPointerException | `testCopyConstructorNull`     |

#### Method: `Ingredient(String name, Map<NutritionalValue, Double> nutritionalValues, Set<Constituent> constituents)`

| Equivalence Class | Inputs     | Expected Output        | Testname                                 |
|-------------------|------------|------------------------|------------------------------------------|
| Valid Parameters  | valid info | Instance of Ingredient | `testJsonConstructorInitializesFields`   |
| Null Name         | null       | NullPointerException   | `testJsonConstructorWithNullCollections` |

#### Method: `getName()`

| Equivalence Class | Inputs         | Expected Output | Testname                |
|-------------------|----------------|-----------------|-------------------------|
| Any Ingredient    | Any Ingredient | "Sugar"         | `constructorAndGetName` |

#### Method: `getNutritionalValues()`

| Equivalence Class      | Inputs                               | Expected Output  | Testname                          |
|------------------------|--------------------------------------|------------------|-----------------------------------|
| no NutritionalValues   | Ingredient with no NutritionalValues | empty Map        | `testGetNutritionalValuesEmpty`   |
| with NutritionalValues | Ingredient with NutritionalValues    | Map with values  | `testGetNutritionalValuesCorrect` |
| unmodifiable Map       | Ingredient with NutritionalValues    | unmodifiable Map | `testGetNutritionalValuesEmpty`   |

#### Method: `addNutritionalValue(NutritionalValue type, double value)`

| Equivalence Class          | Inputs                          | Expected Output          | Testname                           |
|----------------------------|---------------------------------|--------------------------|------------------------------------|
| Valid NutritionalValue     | Valid NutritionalValue, 10.0    | NutritionalValue added   | `testAddAndUpdateNutritionalValue` |
| Null NutritionalValue      | null, 10.0                      | NullPointerException     | `testAddNutritionalValueNullType`  |
| Negative Value             | Valid NutritionalValue, -5.0    | IllegalArgumentException | `testAddNutritionalValueNegative`  |
| Duplicate NutritionalValue | Existing NutritionalValue, 12.5 | Value updated            | `testAddAndUpdateNutritionalValue` |

#### Method: `getConsituents()`

| Equivalence Class  | Inputs                          | Expected Output     | Testname                                    |
|--------------------|---------------------------------|---------------------|---------------------------------------------|
| Any Ingredient     | Any Ingredient                  | Set of Constituents | `testGetAndAddConstituentsCorrect`          |
| Empty Constituents | Ingredient with no Constituents | empty Set           | `testGetAndAddConstituentsCorrect`          |
| Unmodifiable Set   | Ingredient with Constituents    | unmodifiable Set    | `testGetConstituentsReturnsUnmodifiableSet` |

#### Method: `addConstituent(Constituent constituent)`

| Equivalence Class     | Inputs               | Expected Output                          | Testname                           |
|-----------------------|----------------------|------------------------------------------|------------------------------------|
| Valid Constituent     | Valid Constituent    | Constituent added                        | `testGetAndAddConstituentsCorrect` |
| Null Constituent      | null                 | NullPointerException                     | `testAddConstituentNull`           |
| Duplicate Constituent | Existing Constituent | Constituent only once in Constituent Set | `testAddConstituentDuplicate`      |

#### Method: `getNutritionalValue(NutritionalValue type)`

| Equivalence Class             | Inputs                        | Expected Output           | Testname                          |
|-------------------------------|-------------------------------|---------------------------|-----------------------------------|
| Existing NutritionalValue     | Existing NutritionalValue     | Value of NutritionalValue | `testGetNutritionalValueCorrect`  |
| Non-existing NutritionalValue | Non-existing NutritionalValue | IllegalArgumentException  | `testGetNutritionalValueMissing`  |
| Null NutritionalValue         | null                          | NullPointerException      | `testGetNutritionalValueNullType` |

#### Method: `compareTo(Ingredient other)`

| Equivalence Class | Inputs                                     | Expected Output      | Testname                |
|-------------------|--------------------------------------------|----------------------|-------------------------|
| Same Name         | Ingredients with same name but capitalized | 0                    | `testCompareToSameName` |
| Smaller Name      | This name < Other name                     | Negative int         | `testCompareToSmaller`  |
| Larger Name       | This name > Other name                     | Positive int         | `testCompareToLarger`   |
| Null Ingredient   | null                                       | NullPointerException | `testCompareToNull`     |

#### Method: `equals(Object obj)`

| Equivalence Class                      | Inputs                                                              | Expected Output | Testname                                       |
|----------------------------------------|---------------------------------------------------------------------|-----------------|------------------------------------------------|
| Same Ingredient                        | Same Ingredient object                                              | true            | `testEqualsSameObject`                         |
| Same Name                              | Different Ingredient object with same name                          | true            | `testEqualsSameName`                           |
| Different Ingredient                   | Different Ingredient object                                         | false           | `testEqualsDifferentObject`                    |
| Null Object                            | null                                                                | false           | `testEqualsNullObject`                         |
| Different Type                         | Different type object                                               | false           | `testEqualsDifferentType`                      |
| Same Name, different NutritionalValues | Different Ingredient with same name but different NutritionalValues | true            | `testEqualsSameNameDifferentNutritionalValues` |
| Same Name, different Constituents      | Different Ingredient with same name but different Constituents      | true            | `testEqualsSameNameDifferentConstituents`      |

#### Method: `hashCode()`

| Equivalence Class           | Inputs                                                     | Expected Output     | Testname                                         |
|-----------------------------|------------------------------------------------------------|---------------------|--------------------------------------------------|
| Same Name                   | Ingredients with same name                                 | Same hash code      | `testHashCodeSameName`                           |
| Different Name              | Ingredients with different names                           | Different hash code | `testHashCodeDifferentName`                      |
| Different Constituents      | Ingredients with same name but different Constituents      | Same hash code      | `testHashCodeSameNameDifferentConstituents`      |
| Different NutritionalValues | Ingredients with same name but different NutritionalValues | Same hash code      | `testHashCodeSameNameDifferentNutritionalValues` |

#### Method: `toString()`

| Equivalence Class | Inputs         | Expected Output       | Testname                   |
|-------------------|----------------|-----------------------|----------------------------|
| Any Ingredient    | Any Ingredient | String representation | `testToStringContainsName` |

#### Method: `scaledNutritionalValues(double grams)`

| Equivalence Class              | Input                          | Expected Output / Behavior                      | Testname                                     |
|--------------------------------|--------------------------------|-------------------------------------------------|----------------------------------------------|
| Positive grams, present values | grams > 0, some values present | Each present per-100g value scaled by grams/100 | `testScaledNutritionalValuesBasic`           |
| Zero grams                     | grams = 0                      | All returned values are 0.0                     | `testScaledNutritionalValuesZeroGrams`       |
| Fractional grams               | fractional grams e.g. 12.5     | Values scaled proportionally (floating math)    | `testScaledNutritionalValuesFractionalGrams` |
| Negative grams                 | grams < 0                      | throws `IllegalArgumentException`               | `testScaledNutritionalValuesNegativeGrams`   |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `Ingredient.java` is completely tested with unit tests.