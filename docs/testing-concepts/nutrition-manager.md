# Test Concept for Class `NutritionManager.java`

## 1. Introduction

The class `NutritionManager` loads the profile view.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                                           | Description                       |
|--------------------------------------------------|-----------------------------------|
| `getInstance()`                                  | returns the instance              |
| `getProfile()`                                   | returns the profile               |
| `setProfile()`                                   | sets the profile                  |
| `getCurrentRecipe()`                             | returns the current recipe        |
| `setRecipe()`                                    | sets the current recipe           |
| `addRecipeObserver(RecipeObserver observer)`     | adds a recipe observer            |
| `analyzeRecipe(String recipeText)`               | analyzes a recipe text            |
| `formatRecipeToString(Recipe recipe)`            | formats a recipe to string        |
| `displayResults(String text)`                    | splits and trims text into lines  |
| `isConflictingIngredient(Ingredient ingredient)` | checks ingredient against profile |

### 3.2 Equivalence Classes & Tests

#### Method: `getInstance()`

| Equivalence Class | Inputs | Expected Output      | Testname          |
|-------------------|--------|----------------------|-------------------|
| singleton exists  | none   | returns the instance | `testGetInstance` |

#### Method: `getProfile()`

| Equivalence Class | Inputs | Expected Output        | Testname                 |
|-------------------|--------|------------------------|--------------------------|
| profile set       | none   | returns the profile    | `testSetAndGetProfile`   |
| null profile      | none   | `NullPointerException` | `testGetProfileWithNull` |

#### Method: `setProfile()`

| Equivalence Class | Inputs        | Expected Output        | Testname                 |
|-------------------|---------------|------------------------|--------------------------|
| usual profile     | valid profile | sets the profile       | `testSetAndGetProfile`   |
| null profile      | null          | `NullPointerException` | `testSetProfileWithNull` |

#### Method: `getCurrentRecipe()`

| Equivalence Class | Inputs | Expected Output    | Testname                         |
|-------------------|--------|--------------------|----------------------------------|
| recipe set        | none   | returns the recipe | `testSetAndGetCurrentRecipe`     |
| no recipe set     | none   | returns null       | `testGetCurrentRecipeWhenNotSet` |

#### Method: `setRecipe()`

| Equivalence Class | Inputs       | Expected Output        | Testname                     |
|-------------------|--------------|------------------------|------------------------------|
| valid recipe      | valid recipe | sets the recipe        | `testSetAndGetCurrentRecipe` |
| null recipe       | null         | `NullPointerException` | `testSetRecipeWithNull`      |

#### Method: `addRecipeObserver(RecipeObserver observer)`

| Equivalence Class | Inputs         | Expected Output        | Testname                        |
|-------------------|----------------|------------------------|---------------------------------|
| valid observer    | valid observer | adds the observer      | `testAddRecipeObserver`         |
| null observer     | null           | `NullPointerException` | `testAddRecipeObserverWithNull` |

#### Method: `analyzeRecipe(String recipeText)`

| Equivalence Class | Inputs       | Expected Output         | Testname            |
|-------------------|--------------|-------------------------|---------------------|
| valid recipe text | valid text   | returns analysis result | `testAnalyzeRecipe` |
| empty recipe text | empty string | returns empty result    | `testAnalyzeRecipe` |

#### Method: `formatRecipeToString(Recipe recipe)`

| Equivalence Class | Inputs       | Expected Output          | Testname                   |
|-------------------|--------------|--------------------------|----------------------------|
| valid recipe      | valid recipe | returns formatted string | `testFormatRecipeToString` |
| null recipe       | null         | `NullPointerException`   | `testFormatRecipeWithNull` |

#### Method: `displayResults(String text)`

| Equivalence Class                 | Inputs                | Expected Output / Behavior               | Testname                                      |
|-----------------------------------|-----------------------|------------------------------------------|-----------------------------------------------|
| Null or blank input               | null / "   \n  "      | returns empty list                       | `testDisplayResultsNullOrBlank`               |
| Multi-line input with empty lines | text with blank lines | returns trimmed non-empty lines in order | `testDisplayResultsTrimsAndRemovesEmptyLines` |

#### Method: `isConflictingIngredient(Ingredient ingredient)`

| Equivalence Class                                   | Inputs                                                                     | Expected Output / Behavior                                       | Testname                                       |
|-----------------------------------------------------|----------------------------------------------------------------------------|------------------------------------------------------------------|------------------------------------------------|
| Profile contains forbidden allergen present in item | profile.selectedConstituents contains GLUTEN, ingredient contains GLUTEN   | returns true (conflict detected)                                 | `testIsConflictingIngredientTrue`              |
| Profile requirement satisfied (dietary preference)  | profile.selectedConstituents contains VEGAN, ingredient contains VEGAN     | returns false (no conflict)                                      | `testIsConflictingIngredientFalse`             |
| Profile has no selected constituents                | profile.selectedConstituents is empty                                      | returns false (nothing to check)                                 | `testIsConflictingIngredientWithEmptyProfile`  |
| Profile contains allergen but ingredient lacks it   | profile.selectedConstituents contains GLUTEN, ingredient lacks GLUTEN      | returns false (no conflict)                                      | `testIsConflictingIngredientNoAllergenPresent` |
| Profile requires VEGAN but ingredient is non-vegan  | profile.selectedConstituents contains VEGAN, ingredient is not VEGAN       | returns true (conflict because ingredient is missing VEGAN)      | `testIsConflictingIngredientVeganMissing`      |
| Profile requires VEGETARIAN but ingredient non-veg  | profile.selectedConstituents contains VEGETARIAN, ingredient not veg       | returns true (conflict because ingredient is missing VEGETARIAN) | `testIsConflictingIngredientVegetarianMissing` |
| Profile requires VEGETARIAN and ingredient is veg   | profile.selectedConstituents contains VEGETARIAN, ingredient is VEGETARIAN | returns false (no conflict)                                      | `testIsConflictingIngredientVegetarianPresent` |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `100%`
- Line Coverage: `100%`
- Branch Coverage: `100%`

## 5. Conclusion

The class `NutritionManager.java` is completely tested by unit tests.