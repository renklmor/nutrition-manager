# Test Concept for Class `Recipe.java`

## 1. Introduction

The `Recipe` class represents a recipe with ingredients and their quantities, allowing addition, removal, and retrieval
of ingredients.
Dependencies such as AIUtility are mocked in unit tests to isolate the Recipe logic from external API calls.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                                                                                   | Description                                                                          |
|------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------|
| `Recipe(String originalText)`                                                            | Constructor that initializes a recipe from text                                      |
| `addIngredient(Ingredient ingredient, double quantity)`                                  | Adds or updates an ingredient in the recipe                                          |
| `removeIngredient(Ingredient ingredient)`                                                | Removes an ingredient from the recipe                                                |
| `replaceIngredient(Ingredient oldIngredient, Ingredient newIngredient, double quantity)` | Replaces an existing ingredient with a new one and updates the quantity              |
| `getIngredientSet()`                                                                     | Returns an unmodifiable set of all ingredients                                       |
| `getConsituents()`                                                                       | Returns an unmodifiable set of all constituents from ingredients                     |
| `getOriginalText()`                                                                      | Returns the original recipe text                                                     |
| `getIngredients()`                                                                       | Returns the map of ingredients and quantities                                        |
| `calculateNutritionalValue(Recipe recipe, NutritionalValue requestedValue)`              | Calculates the total nutritional value of a recipe for a given nutritional component |
| `getTotalNutritionalValues()`                                                            | Returns formatted total nutritional values with units as strings                     |
| `calculateDailyIntakePercentages(Profile profile)`                                       | Calculates percentage of daily intake per nutritional value based on a Profile       |
| `equals(Object obj)`                                                                     | Compares this recipe with another object for equality                                |
| `hashCode()`                                                                             | Returns a hash code value for this recipe                                            |

### 3.2 Equivalence Classes & Tests

#### Method: `Recipe(String originalText)`

| Equivalence Class | Inputs        | Expected Output                         | Testname               |
|-------------------|---------------|-----------------------------------------|------------------------|
| valid recipe text | "recipe text" | Recipe object created with originalText | `testConstructorValid` |
| empty recipe text | ""            | throws `IllegalArgumentException`       | `testConstructorEmpty` |
| null recipe text  | null          | throws `NullPointerException`           | `testConstructorNull`  |

#### Method: `addIngredient(Ingredient ingredient, double quantity)`

| Equivalence Class                   | Inputs                  | Expected Output                        | Testname                         |
|-------------------------------------|-------------------------|----------------------------------------|----------------------------------|
| valid ingredient, positive quantity | Ingredient, 100         | ingredient added or updated            | `testAddIngredientValid`         |
| ingredient already exists           | existing Ingredient, 50 | ingredient quantity is increased by 50 | `testAddIngredientAlreadyExists` |
| null ingredient                     | null, 100               | throws `NullPointerException`          | `testAddIngredientNull`          |
| non-positive quantity               | Ingredient, 0 or -5     | throws `IllegalArgumentException`      | `testAddIngredientNonPositive`   |

#### Method: `removeIngredient(Ingredient ingredient)`

| Equivalence Class         | Inputs                  | Expected Output                      | Testname                       |
|---------------------------|-------------------------|--------------------------------------|--------------------------------|
| ingredient exists         | existing ingredient     | ingredient removed                   | `testRemoveIngredientValid`    |
| ingredient does not exist | non-existing ingredient | throws `IngredientNotFoundException` | `testRemoveIngredientNotFound` |
| null ingredient           | null                    | throws `NullPointerException`        | `testRemoveIngredientNull`     |

#### Method: `replaceIngredient(Ingredient oldIngredient, Ingredient newIngredient, double quantity)`

| Equivalence Class           | Inputs                                                | Expected Output                                                     | Testname                        |
|-----------------------------|-------------------------------------------------------|---------------------------------------------------------------------|---------------------------------|
| valid replacement           | existing ingredient, new ingredient, positive qty     | old ingredient replaced, new ingredient added with correct quantity | `testReplaceIngredientValid`    |
| zero quantity               | existing ingredient, new ingredient, 0                | throws `IllegalArgumentException`                                   | `testReplaceIngredientZero`     |
| negative quantity           | existing ingredient, new ingredient, -10              | throws `IllegalArgumentException`                                   | `testReplaceIngredientNegative` |
| same ingredient replacement | same ingredient as old and new                        | throws `IllegalArgumentException`                                   | `testReplaceIngredientSame`     |
| null old ingredient         | null, new ingredient, positive qty                    | throws `NullPointerException`                                       | `testReplaceIngredientNullOld`  |
| null new ingredient         | existing ingredient, null, positive qty               | throws `NullPointerException`                                       | `testReplaceIngredientNullNew`  |
| non-existing old ingredient | non-existing ingredient, new ingredient, positive qty | throws `IngredientNotFoundException`                                | `testReplaceIngredientNotFound` |

#### Method: `getIngredientSet()`

| Equivalence Class      | Inputs | Expected Output              | Testname                              |
|------------------------|--------|------------------------------|---------------------------------------|
| recipe has ingredients | none   | set of ingredients returned  | `testGetIngredientSetWithIngredients` |
| recipe empty           | none   | empty set returned           | `testGetIngredientSetEmpty`           |
| unmodifiable set check | none   | returned set is unmodifiable | `testGetIngredientSetUnmodifiable`    |

#### Method: `getConsituents()`

| Equivalence Class       | Inputs | Expected Output              | Testname                         |
|-------------------------|--------|------------------------------|----------------------------------|
| recipe has constituents | none   | set of constituents returned | `testGetConsituents`             |
| recipe empty            | none   | empty set returned           | `testGetConsituentsEmpty`        |
| unmodifiable set check  | none   | returned set is unmodifiable | `testGetConsituentsUnmodifiable` |

#### Method: `getOriginalText()`

| Equivalence Class | Inputs | Expected Output       | Testname              |
|-------------------|--------|-----------------------|-----------------------|
| any recipe        | none   | returns original text | `testGetOriginalText` |

#### Method: `getIngredients()`

| Equivalence Class | Inputs | Expected Output              | Testname                         |
|-------------------|--------|------------------------------|----------------------------------|
| any recipe        | none   | returns map of ingredients   | `testGetIngredients`             |
| any recipe        | none   | returned map is unmodifiable | `testGetIngredientsUnmodifiable` |

#### Method: `calculateNutritionalValue(Recipe recipe, NutritionalValue requestedValue)`

| Equivalence Class             | Inputs                                                 | Expected Output                                                | Testname                                    |
|-------------------------------|--------------------------------------------------------|----------------------------------------------------------------|---------------------------------------------|
| valid recipe with ingredients | Recipe with ingredients and quantities                 | Correct sum of nutritional values scaled by ingredient amounts | `testCalculateNutritionalValueValid`        |
| recipe is empty               | Recipe with no ingredients                             | 0.0                                                            | `testCalculateNutritionalValueEmpty`        |
| null recipe                   | null                                                   | NullPointerException                                           | `testCalculateNutritionalValueNullRecipe`   |
| null requested value          | valid Recipe                                           | NullPointerException                                           | `testCalculateNutritionalValueNullValue`    |
| ingredient with zero quantity | Recipe contains ingredient with 0g                     | Contribution of ingredient is 0, sum is correct                | `testCalculateNutritionalValueZeroQuantity` |
| ingredient with zero value    | Ingredient has 0 value for requested nutritional value | Contribution is 0, sum is correct                              | `testCalculateNutritionalValueZeroValue`    |

#### Method: `getTotalNutritionalValues()`

| Equivalence Class  | Inputs                             | Expected Output                                | Testname                                 |
|--------------------|------------------------------------|------------------------------------------------|------------------------------------------|
| recipe with values | recipe with ingredients and values | returns formatted strings with units (rounded) | `testGetTotalNutritionalValuesFormatted` |
| empty recipe       | recipe with no ingredients         | returns zeros formatted with units             | `testGetTotalNutritionalValuesEmpty`     |

#### Method: `calculateDailyIntakePercentages(Profile profile)`

| Equivalence Class           | Inputs                                   | Expected Output                                               | Testname                                         |
|-----------------------------|------------------------------------------|---------------------------------------------------------------|--------------------------------------------------|
| complete profile            | profile with valid age/weight/height...  | percentages computed using profile.calculateDailyCalorieNeeds | `testCalculateDailyIntakePercentagesWithProfile` |
| incomplete profile fallback | incomplete profile, cannot calculate BMR | percentages computed using fallback 2000 kcal daily calories  | `testCalculateDailyIntakePercentagesFallback`    |
| null profile                | null                                     | throws NullPointerException                                   | `testCalculateDailyIntakePercentagesNull`        |

#### Method: `equals(Object obj)`

| Equivalence Class       | Inputs                                                                  | Expected Output | Testname                          |
|-------------------------|-------------------------------------------------------------------------|-----------------|-----------------------------------|
| identical recipes       | Two recipes with same originalText and ingredients                      | true            | `testEqualsIdentical`             |
| same object reference   | Same recipe object                                                      | true            | `testEqualsSameObject`            |
| null object             | Recipe compared with null                                               | false           | `testEqualsNull`                  |
| different class         | Recipe compared with different class object                             | false           | `testEqualsDifferentClass`        |
| different original text | Recipes with different originalText, same ingredients                   | false           | `testEqualsDifferentOriginalText` |
| different ingredients   | Recipes with same originalText, different ingredients                   | false           | `testEqualsDifferentIngredients`  |
| different quantities    | Recipes with same originalText and ingredients but different quantities | false           | `testEqualsDifferentQuantities`   |

#### Method: `hashCode()`

| Equivalence Class | Inputs        | Expected Output                                  | Testname                 |
|-------------------|---------------|--------------------------------------------------|--------------------------|
| consistency check | Same recipe   | Same hash code across multiple calls             | `testHashCodeConsistent` |
| equal objects     | Equal recipes | Equal hash codes (tested in testEqualsIdentical) | `testEqualsIdentical`    |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `92%`
- Line Coverage: `99%`
- Branch Coverage: `86%`

## 5. Conclusion

The class `Recipe.java` is almost completely covered by unit tests, ensuring robustness and reliability of its core functionalities.
