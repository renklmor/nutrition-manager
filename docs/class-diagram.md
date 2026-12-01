```mermaid
classDiagram
direction BT

class App {
  - int SCENE_WIDTH
  - int SCENE_HEIGHT
  - Logger logger
  + start(Stage) void
  + main(String[]) void
}

namespace Controller {
    class MainController {
        - GridPane ingredientSuggestionGrid
        - FlowPane constituentPane
        - TextArea recipeInfoContainer
        - Label proteinValueLabel
        - Label fatValueLabel
        - NutritionManager nutMan
        - Label kcalValueLabel
        - ProgressBar carbsProgressBar
        - ProgressBar proteinProgressBar
        - TextArea recipeInputField
        - Logger logger
        - Label carbsValueLabel
        - ProgressBar fatProgressBar
        + MainController() 
        + onRecipeChanged(Recipe) void
        + initialize() void
    }

    class ProfileController {
      - FlowPane dietaryPreferenceContainer
      - Profile profile
      - FlowPane allergenContainer
      - ToggleGroup genderToggleGroup
      - ToggleGroup activityToggleGroup
      - String SELECTED
      - HBox activityRadioContainer
      - TextField nameField
      - TextField apiKeyField
      - HBox genderOptionsContainer
      - TextField heightField
      - NutritionManager nutMan
      - TextField ageField
      - TextField weightField
      - Label errorLabel
      - Logger logger
      - double SPACING
      + ProfileController() 
      + initialize() void
    }

    class UtilityController {
        - Logger logger
        # String SELECTED
        + UtilityController() 
    }
}

namespace Controller.Loader {
    class MainLoader {
        - String MAIN_VIEW_PATH
        + MainLoader() 
    }

    class ProfileLoader {
      - String PROFILE_VIEW_PATH
      + ProfileLoader() 
    }

    class ViewLoader {
    <<enumeration>>
      - ViewLoaderManager viewLoaderManager
      +  PROFILE
      +  MAIN
      + valueOf(String) ViewLoader
      + getViewLoaderManager() ViewLoaderManager
      + values() ViewLoader[]
    }

    class ViewLoaderManager {
      - Stage primaryStage
      - FXMLLoader loader
      - Logger logger
      - String fxmlPath
      + getController() Object
      + getPrimaryStage() Stage
      + initialize(Stage) void
      + loadAndSwitchScene() void
    }
}

namespace Controller.Observer {
    class RecipeObserver {
    <<Interface>>
        + onRecipeChanged(Recipe) void
    }
}

namespace Model {
    class AIUtility {
      - String API_URL_VERIFY_KEY
      - String API_MODEL
      - String API_URL_CHAT
      - String API_KEY
      + int ARGUMENTS_PER_INGREDIENT
      + getNutritionalValues(String) Map~NutritionalValue, Double~
      + getNewIngredientSuggestions(String, String) Map~String, Double~
      + getIngredientsFromRecipeText(String) Map~String, Double~
      + getIngredientConstituents(String) List~Constituent~
      + validateAPIKey(String) boolean
    }

    class Activity {
    <<enumeration>>
      +  HIGH
      +  MEDIUM
      +  LOW
      + getDescription() String
      + getName() String
      + getAllValues() List~Activity~
      + toString() String
      + values() Activity[]
      + valueOf(String) Activity
    }

    class Constituent {
    <<enumeration>>
      - String displayName
      - String emoji
      - String color
      +  NUTS
      +  GLUTEN
      +  LACTOSE
      +  SESAME
      +  CELERY
      +  FISH
      +  VEGAN
      +  SULPHUR_DIOXIDE
      +  CRUSTACEANS
      +  SOY
      +  VEGETARIAN
      +  MUSTARD
      +  MOLLUSCS
      +  PEANUTS
      +  LUPIN
      +  EGGS
      + valueOf(String) Constituent
      + ALLERGENS List~Constituent~
      + getAllValues() List~Constituent~
      + getIconColor() String
      + values() Constituent[]
      + toString() String
      + fromString(String) Constituent
      + DIETARY_PREFERENCES List~Constituent~
      + getEmoji() String
    }

    class FoodBible {
      - List~Ingredient~ ingredients
      - Logger logger
      - Path storageFolder
      - String INGREDIENTS_JSON_FILENAME
      + FoodBible() 
      + storeFoodBibleInJSON() void
      + getOrAddIngredient(String) Ingredient
      + ensureStorageFolderExists() void
      + clear() void
      + loadFoodBibleFromJSON() void
    }

    class Gender {
    <<enumeration>>
      - String name
      +  DIVERSE
      +  MALE
      +  FEMALE
      + values() Gender[]
      + valueOf(String) Gender
      + toString() String
    }

    class Ingredient {
      - Map~NutritionalValue, Double~ nutritionalValues
      - Set~Constituent~ constituents
      - String name
      + Ingredient() 
      + Ingredient(Ingredient) 
      + Ingredient(String) 
      + getName() String
      + getNutritionalValue(NutritionalValue) Double
      + hashCode() int
      + getNutritionalValues() Map~NutritionalValue, Double~
      + equals(Object) boolean
      + addConstituent(Constituent) void
      + getConstituents() Set~Constituent~
      + toString() String
      + compareTo(Ingredient) int
      + addNutritionalValue(NutritionalValue, double) void
    }

    class NutritionManager {
      - Recipe currentRecipe
      - Logger logger
      - Profile profile
      - List~RecipeObserver~ recipeObservers
      - NutritionManager instance
      + NutritionManager() 
      + getInstance() NutritionManager
      + displayNutrition() void
      + getCurrentRecipe() Recipe
      + getProfile() Profile
      + generateRecommendations(Recipe, Profile) void
      + setProfile(Profile) void
      + addRecipeObserver(RecipeObserver) void
      + formatRecipeToString(Recipe) String
      + setRecipe(Recipe) void
      + clear() void
      + displayResults(Recipe, Profile) void
      + displayResults(String) List~String~
      + removeRecipeObserver(RecipeObserver) void
      + analyzeRecipe(String) Recipe
    }

    class NutritionalValue {
    <<enumeration>>
      +  PROTEIN
      +  FIBER
      +  FAT
      +  CARBOHYDRATES
      +  SUGAR
      +  CALORIES
      + valueOf(String) NutritionalValue
      + values() NutritionalValue[]
      + toOutputString(NutritionalValue) String
      + getUnit(NutritionalValue) String
      + getAllValues() Collection~NutritionalValue~
    }

    class Profile {
      - int weight
      - int AGE_MAX
      - String PERSON_JSON_FILENAME
      - Set~Constituent~ selectedConstituents
      - String openRouterKey
      - int age
      - int WEIGHT_MAX
      - int WEIGHT_MIN
      - int HEIGHT_MAX
      - int HEIGHT_MIN
      - Activity activity
      - int AGE_MIN
      - int height
      - String name
      - Logger logger
      - Path storageFolder
      - Gender gender
      + String PROFILE_JSON_PATH
      + Profile(String, String, int, Gender, int, int, Activity, List~Constituent~) 
      + Profile(String) 
      + Profile() 
      + getName() String
      + getHeight() int
      + hasConstituent(Constituent) boolean
      + getWeight() int
      + loadFromJSON(String) Profile?
      + setWeight(int) void
      + getActivity() Activity
      + getAge() int
      + setOpenRouterKey(String) void
      + getSelectedConstituents() Set~Constituent~
      + setHeight(int) void
      + setAge(int) void
      + removeConstituent(Constituent) void
      + addConstituent(Constituent) void
      + setSelectedConstituents(List~Constituent~) void
      + saveToJSON(String) void
      + setGender(Gender) void
      + setName(String) void
      + getOpenRouterKey() String
      + getGender() Gender
      + setActivity(Activity) void
    }

    class Recipe {
      - Double GRAMS_PER_NUTRITIONAL_VALUE
      - Map~Ingredient, Double~ ingredients
      - Logger logger
      - String originalText
      + Recipe(String) 
      + getOriginalText() String
      + getIngredients() Set~Ingredient~
      + getConstituents() Set~Constituent~
      + replaceIngredient(Ingredient, Ingredient, double) void
      + getIngredientMap() Map~Ingredient, Double~
      + addIngredient(Ingredient, double) void
      + calculateNutritionalValues() Map~NutritionalValue, Double~
      + removeIngredient(Ingredient) void
    }
}

FoodBible --> Ingredient
Ingredient --> Constituent
Ingredient --> NutritionalValue
MainController --> NutritionManager
MainController --> UtilityController
MainLoader --> ViewLoaderManager
NutritionManager --> Profile
NutritionManager --> Recipe
NutritionManager --> RecipeObserver
Profile --> Activity
Profile --> Constituent
Profile --> Gender
ProfileController --> NutritionManager
ProfileController --> Profile
ProfileController --> UtilityController
ProfileLoader --> ViewLoaderManager
Recipe --> Ingredient
ViewLoader --> ViewLoaderManager
App --> ViewLoader
App --> ProfileLoader
FoodBible --> AIUtility
ProfileController --> ViewLoader
MainController --> ViewLoader
```