# Test Concept for Enum `ViewLoaderManager.java`

## 1. Introduction

The enum `ViewLoaderManager` is responsible for loading different views in the application.

## 2. Test Strategy

- **Test Level:** Unit Test
- **Test Tool:** JUnit Jupiter
- **Test Automation:** Automated

## 3. Test Scope

### 3.1 Methods to be Tested

| Method                               | Description                                    |
|--------------------------------------|------------------------------------------------|
| `ViewLoaderManager(String fxmlPath)` | creates a ViewLoader                           |
| `initialize(Stage stage)`            | creates the view system with the primary stage |
| `loadAndSwitchScene()`               | load and switch to this view                   |
| `getController()`                    | returns the loader currently                   |
| `getPrimaryStage()`                  | returns the primary stage                      |

### 3.2 Equivalence Classes & Tests

For each method, equivalence classes are identified:

#### Method: `ViewLoaderManager(String fxmlPath)`

| Equivalence Class | Inputs          | Expected Output            | Testname                         |
|-------------------|-----------------|----------------------------|----------------------------------|
| valid fxmlPath    | `MainView.fxml` | correct view               | `testConstructorWithValidPath`   |
| invalid fxmlPath  | `InvalidPath`   | `IllegalArgumentException` | `testConstructorWithInvalidPath` |
| null fxmlPath     | `null`          | `NullPointerException`     | `testConstructorWithNullPath`    |

#### Method: `initialize(Stage stage)`

| Equivalence Class | Inputs      | Expected Output            | Testname                       |
|-------------------|-------------|----------------------------|--------------------------------|
| valid stage       | valid Stage | initialized                | `testInitializeWithValidStage` |
| null stage        | `null`      | `IllegalArgumentException` | `testInitializeWithNullStage`  |

#### Method: `loadAndSwitchScene()`

| Equivalence Class | Inputs | Expected Output   | Testname                 |
|-------------------|--------|-------------------|--------------------------|
| initialized state | –      | scene is switched | `testLoadAndSwitchScene` |

#### Method: `getController()`

| Equivalence Class | Inputs | Expected Output        | Testname            |
|-------------------|--------|------------------------|---------------------|
| after load        | –      | returns current controller | `testGetController` |

#### Method: `getPrimaryStage()`

| Equivalence Class | Inputs | Expected Output       | Testname                       |
|-------------------|--------|-----------------------|--------------------------------|
| after initialize  | –      | returns primary stage | `testInitializeWithValidStage` |

## 4. Test Coverage

Test status was last updated on 08.12.2025.

- Method Coverage: `77%`
- Line Coverage: `53%`
- Branch Coverage: `20%`

## 5. Conclusion

The class `ViewLoaderManager.java` is partially tested.