package ch.zhaw.it.pm3.nutritionmanager.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.controller.command.AnalyzeRecipeCommand;
import ch.zhaw.it.pm3.nutritionmanager.controller.command.CommandInvoker;
import ch.zhaw.it.pm3.nutritionmanager.controller.command.NavigateToProfileViewCommand;
import ch.zhaw.it.pm3.nutritionmanager.controller.command.ReplaceIngredientCommand;
import ch.zhaw.it.pm3.nutritionmanager.controller.loader.ViewLoaderManager;
import ch.zhaw.it.pm3.nutritionmanager.controller.observer.RecipeObserver;
import ch.zhaw.it.pm3.nutritionmanager.exception.AIMalfunctionException;
import ch.zhaw.it.pm3.nutritionmanager.exception.IngredientNotFoundException;
import ch.zhaw.it.pm3.nutritionmanager.model.AIUtility;
import ch.zhaw.it.pm3.nutritionmanager.model.Constituent;
import ch.zhaw.it.pm3.nutritionmanager.model.FoodBible;
import ch.zhaw.it.pm3.nutritionmanager.model.Ingredient;
import ch.zhaw.it.pm3.nutritionmanager.model.NutritionManager;
import ch.zhaw.it.pm3.nutritionmanager.model.NutritionalValue;
import ch.zhaw.it.pm3.nutritionmanager.model.Recipe;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

/**
 * Main controller that coordinates the application flow.
 */
public class MainController extends UtilityController implements RecipeObserver {
    private static final Logger logger = Logger.getLogger(MainController.class.getName());
    private static final NutritionManager nutMan = NutritionManager.getInstance();
    private static final String GUIDE_VIEW_PATH = "/ch/zhaw/it/pm3/nutritionmanager/GuideView.fxml";
    private static final String GUIDE_VIEW_TITLE = "NutritionManager Anleitung";

    private static final double DEFAULT_TEXT_AREA_HEIGHT = 200.0;
    private static final double LINE_HEIGHT = 22.0;
    private static final double HEIGHT_PADDING = 32.0;
    private static final double WIDTH_PADDING = 24.0;
    private static final double CHAR_WIDTH = 8.0;
    private static final double GUIDE_POPUP_WIDTH_FACTOR = 0.8;
    private static final double GUIDE_POPUP_HEIGHT_FACTOR = 0.8;

    @FXML
    private FlowPane allergenPane;
    @FXML
    private FlowPane dietaryPreferencePane;
    @FXML
    private TextArea recipeInputField;
    @FXML
    private Label kcalValueLabel;
    @FXML
    private Label fatValueLabel;
    @FXML
    private Label carbsValueLabel;
    @FXML
    private Label proteinValueLabel;
    @FXML
    private Label sugarValueLabel;
    @FXML
    private Label fiberValueLabel;
    @FXML
    private ProgressBar kcalProgressBar;
    @FXML
    private ProgressBar fatProgressBar;
    @FXML
    private ProgressBar carbsProgressBar;
    @FXML
    private ProgressBar proteinProgressBar;
    @FXML
    private ProgressBar sugarProgressBar;
    @FXML
    private ProgressBar fiberProgressBar;
    @FXML
    private TextArea recipeInfoContainer;
    @FXML
    private FlowPane ingredientPane;
    @FXML
    private GridPane ingredientSuggestionGrid;
    @FXML
    private Button analyzeRecipeButton;
    @FXML
    private Label foodBibleErrorLabel;
    @FXML
    private TextFlow foodBibleErrorBox;
    @FXML
    private Text foodBibleErrorText;
    @FXML
    private VBox recipeInfoCard;
    @FXML
    private VBox constituentCard;
    @FXML
    private VBox nutritionCard;
    @FXML
    private VBox suggestionCard;

    /**
     * Default constructor.
     */
    public MainController() {
        // Default constructor
    }

    /**
     * Initializes the main controller. Sets up observers, UI components,
     * and loads the current recipe if available. Also handles FoodBible load errors.
     */
    public void initialize() {
        logger.info("Initializing main controller");
        nutMan.addRecipeObserver(this);

        show(recipeInfoCard);
        show(nutritionCard);
        show(constituentCard);
        show(suggestionCard);

        resetNutritionOverview();
        setupDynamicTextAreaHeight(recipeInputField);
        setupDynamicTextAreaHeight(recipeInfoContainer);

        Recipe currentRecipe = nutMan.getCurrentRecipe();
        if (currentRecipe != null) {
            Platform.runLater(() -> {
                recipeInputField.setText(currentRecipe.getOriginalText());
                showRecipeInfo(currentRecipe);
                showConstituents(currentRecipe);
                showNutritionalValues(currentRecipe);
                showConflictingIngredients(currentRecipe);
            });
        }

        if (FoodBible.hasLoadFailed()) {
            foodBibleErrorLabel.setText(DialogueUtilityClass.ERROR_FOODBIBLE_LOAD_FAILED);
            foodBibleErrorLabel.setVisible(true);
            foodBibleErrorLabel.setManaged(true);
        }
    }

    @FXML
    private void switchToProfileView(ActionEvent event) {
        NavigateToProfileViewCommand command = new NavigateToProfileViewCommand();
        CommandInvoker.execute(command);
    }

    @FXML
    private void showGuidePopUp(ActionEvent event) {
        logger.info("Opening modal popup");
        Stage parentStage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        Stage guideStage;
        double width = parentStage.getWidth() * GUIDE_POPUP_WIDTH_FACTOR;
        double height = parentStage.getHeight() * GUIDE_POPUP_HEIGHT_FACTOR;
        try {
            guideStage = ViewLoaderManager.showInNewStage(GUIDE_VIEW_PATH, GUIDE_VIEW_TITLE, width, height);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Could not load guide view {0}", e.getMessage());
            return;
        }
        ViewLoaderManager.turnStageIntoPopup(guideStage, parentStage,
                width, height);
        guideStage.show();
    }

    @FXML
    private void analyzeRecipe(ActionEvent event) {
        logger.info("Analyzing Recipe Button clicked");
        String recipeText = recipeInputField.getText();
        AnalyzeRecipeCommand command = new AnalyzeRecipeCommand(this, recipeText);
        CommandInvoker.execute(command);
    }

    private void setupDynamicTextAreaHeight(TextArea textArea) {
        textArea.textProperty().addListener((observable, oldValue,
                                             newValue) -> Platform.runLater(() -> updateTextAreaHeight(textArea)));

        textArea.widthProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.doubleValue() > 0) {
                Platform.runLater(() -> updateTextAreaHeight(textArea));
            }
        });

        Platform.runLater(() -> updateTextAreaHeight(textArea));
    }

    private void updateTextAreaHeight(TextArea textArea) {
        String text = textArea.getText();
        if (text == null || text.isEmpty()) {
            textArea.setPrefHeight(DEFAULT_TEXT_AREA_HEIGHT);
            return;
        }

        int lineCount = countDisplayLines(text, textArea.getWidth());
        double height = calculateHeightFromLines(lineCount);
        textArea.setPrefHeight(Math.max(DEFAULT_TEXT_AREA_HEIGHT, height));
    }

    private int countDisplayLines(String text, double width) {
        String[] lines = text.split("\n");

        if (width <= 0) {
            return Math.max(1, lines.length);
        }

        double availableWidth = width - WIDTH_PADDING;
        int charsPerLine = Math.max(1, (int) (availableWidth / CHAR_WIDTH));
        int lineCount = 0;

        for (String line : lines) {
            if (line.isEmpty()) {
                lineCount++;
            } else {
                int wrappedLines = (int) Math.ceil((double) line.length() / charsPerLine);
                lineCount += Math.max(1, wrappedLines);
            }
        }

        return lineCount;
    }

    private double calculateHeightFromLines(int lineCount) {
        return lineCount * LINE_HEIGHT + HEIGHT_PADDING;
    }


    @Override
    public void onRecipeChanged(Recipe recipe) {
        Platform.runLater(() -> {
            showRecipeInfo(recipe);
            showConstituents(recipe);
            showNutritionalValues(recipe);
            showConflictingIngredients(recipe);
        });
    }

    /**
     * Starts the recipe analysis process. Disables the analyze button
     * and runs the analysis in a background thread.
     *
     * @param recipeText the recipe text to analyze
     */
    public void startAnalysis(String recipeText) {
        logger.info("Starting Analysis");
        displayRecipeInfo(DialogueUtilityClass.INFO_ANALYZING_RECIPE);
        analyzeRecipeButton.setDisable(true);
        RecipeAnalysisHandler handler = new RecipeAnalysisHandler();
        Thread analysisThread = new Thread(() -> handler.analyze(recipeText));
        analysisThread.setDaemon(true);
        analysisThread.start();
    }

    /**
     * Extracts the ingredient name from the exception message.
     *
     * @param message the exception message
     * @return the ingredient name, or "unbekannt" if extraction fails
     */
    private String extractIngredientName(String message) {
        if (message != null && message.contains(": ")) {
            return message.substring(message.indexOf(": ") + 2);
        }
        return "unbekannt";
    }

    /**
     * Displays the unified recipe information in the recipeInfoContainer.
     * This method handles UI rendering only - data formatting is done in
     * NutritionManager.
     *
     * @param unifiedRecipe the formatted recipe string with ingredients
     */
    public void displayRecipeInfo(String unifiedRecipe) {
        Platform.runLater(() -> {
            Objects.requireNonNull(unifiedRecipe, "Unified recipe must not be null");

            if (DialogueUtilityClass.INFO_ENTER_RECIPE.equals(unifiedRecipe)) {
                showRecipeInfoMessage(foodBibleErrorBox, foodBibleErrorText, recipeInfoContainer, unifiedRecipe);
                return;
            }

            foodBibleErrorBox.setVisible(false);
            foodBibleErrorBox.setManaged(false);
            String displayText = unifiedRecipe.isEmpty()
                    ? DialogueUtilityClass.INFO_NO_RECIPE_INFO
                    : String.join("\n", NutritionManager.displayResults(unifiedRecipe));
            recipeInfoContainer.setText(displayText);
        });
    }

    /**
     * Show unified recipe information in the recipeInfoContainer.
     * This method handles UI rendering only - data formatting is done in
     * NutritionManager.
     *
     * @param recipe the recipe to display
     */
    public void showRecipeInfo(Recipe recipe) {
        Objects.requireNonNull(recipe, "Recipe must not be null");
        String unifiedRecipe = NutritionManager.formatRecipeToString(recipe);
        if (unifiedRecipe.isEmpty()) {
            recipeInfoContainer.setText("Keine Rezeptinformationen verfügbar");
            return;
        }
        List<String> formattedLines = NutritionManager.displayResults(unifiedRecipe);
        recipeInfoContainer.setText(String.join("\n", formattedLines));
    }

    /**
     * Displays a concise error message in the recipe information area.
     *
     * @param errorBox      the TextFlow container that hosts the error message
     * @param errorText     the Text node to set the message into
     * @param infoContainer the TextArea displaying recipe information
     * @param message       the message to show
     */
    public void showRecipeInfoMessage(TextFlow errorBox, Text errorText, TextArea infoContainer, String message) {
        Objects.requireNonNull(errorBox);
        Objects.requireNonNull(errorText);
        Objects.requireNonNull(infoContainer);
        Objects.requireNonNull(message);
        errorText.setText(message);
        errorBox.getStyleClass().removeAll("error-warning-box");
        errorBox.getStyleClass().add("error-warning-box");
        errorBox.setVisible(true);
        errorBox.setManaged(true);
        infoContainer.setText("");
    }

    /**
     * Shows an error message for ingredient replacement failures.
     *
     * @param errorMessage the error message to display
     */
    public void showIngredientReplacementError(String errorMessage) {
        Objects.requireNonNull(errorMessage);
        showRecipeInfoMessage(foodBibleErrorBox, foodBibleErrorText, recipeInfoContainer, errorMessage);
    }

    /**
     * Clears the ingredient suggestion grid.
     */
    public void clearIngredientSuggestionGrid() {
        ingredientSuggestionGrid.getChildren().clear();
    }

    /**
     * Shows the recipe info card.
     */
    public void showRecipeInfoCard() {
        show(recipeInfoCard);
    }


    /**
     * Shows ingredients that conflict with the user's profile.
     *
     * @param recipe the recipe to check and show its conflicted ingredients
     */
    public void showConflictingIngredients(Recipe recipe) {
        Objects.requireNonNull(recipe, "Recipe must not be null");
        Set<Ingredient> ingredients = recipe.getIngredientKeySet();
        ingredientPane.getChildren().clear();
        show(suggestionCard);
        for (Ingredient ing : ingredients) {
            if (!nutMan.isConflictingIngredient(ing)) {
                continue;
            }
            Button b = new Button(ing.getName());
            b.getStyleClass().add("ingredient-button");
            b.setOnAction(e -> loadAlternativesFor(ing));
            ingredientPane.getChildren().add(b);
        }
    }

    /**
     * Loads alternative ingredient suggestions for a given ingredient.
     *
     * @param ingredient the ingredient to find alternatives for
     */
    private void loadAlternativesFor(Ingredient ingredient) {
        ingredientSuggestionGrid.getChildren().clear();
        Label loadingLabel = new Label(DialogueUtilityClass.INFO_SEARCHING_ALTERNATIVES + ingredient.getName() + " …");
        loadingLabel.getStyleClass().add("section-header");
        ingredientSuggestionGrid.add(loadingLabel, 0, 0);

        Thread t = new Thread(() -> {
            try {
                Set<Constituent> forbiddenConstituents = nutMan.getProfile().getSelectedConstituents();

                Map<String, Double> suggestions =
                        AIUtility.getNewIngredientSuggestions(
                                ingredient,
                                forbiddenConstituents,
                                nutMan.getCurrentRecipe().getIngredientMap().get(ingredient)
                        );
                Platform.runLater(() -> showAlternativeSuggestions(suggestions, ingredient));

            } catch (Exception ex) {
                Platform.runLater(() -> {
                    ingredientSuggestionGrid.getChildren().clear();
                    Label noAlternativesLabel = new Label(DialogueUtilityClass.INFO_NO_ALTERNATIVES);
                    noAlternativesLabel.getStyleClass().add("no-alternatives-label");
                    ingredientSuggestionGrid.add(noAlternativesLabel, 0, 0);
                });
            }
        });
        t.setDaemon(true);
        t.start();
    }

    /**
     * Shows alternative ingredient suggestions in the UI.
     *
     * @param suggestions        map of ingredient names to their quantities in grams
     * @param originalIngredient the original ingredient being replaced
     */
    private void showAlternativeSuggestions(Map<String, Double> suggestions, Ingredient originalIngredient) {
        ingredientSuggestionGrid.getChildren().clear();

        Label header = new Label(DialogueUtilityClass.LABEL_ALTERNATIVES + " " + originalIngredient.getName());
        header.getStyleClass().add("section-header");
        ingredientSuggestionGrid.add(header, 0, 0);

        int row = 1;

        for (Map.Entry<String, Double> entry : suggestions.entrySet()) {
            String name = entry.getKey();
            double grams = entry.getValue();

            Button btn = new Button(name);
            btn.getStyleClass().add("ingredient-button");

            btn.setOnAction(e -> replaceIngredientInRecipe(originalIngredient, name, grams));

            ingredientSuggestionGrid.add(btn, 0, row);
            row++;
        }
    }

    /**
     * Shows the constituents based on the given recipe.
     *
     * @param recipe the recipe to extract constituents from
     */
    public void showConstituents(Recipe recipe) {
        Objects.requireNonNull(recipe);
        allergenPane.getChildren().clear();
        dietaryPreferencePane.getChildren().clear();
        Set<Constituent> recipeConstituents = recipe.getConstituents();
        Set<Constituent> profileConstituents = nutMan.getProfile().getSelectedConstituents();
        show(constituentCard);
        for (Constituent recConst : recipeConstituents) {
            VBox frame = createConstituentFrame(recConst, false);
            if (profileConstituents.contains(recConst)) {
                frame.getStyleClass().add(SELECTED);
            }
            if (recConst.isAllergen()) {
                allergenPane.getChildren().add(frame);
            } else if (recConst.isDietaryPreference()) {
                dietaryPreferencePane.getChildren().add(frame);
            }
        }
    }

    /**
     * Shows the nutritional values of given recipe on the specified UI labels.
     * Also displays the percentage of daily intake for each nutritional value using progress bars.
     *
     * @param recipe the recipe to extract nutritional values from
     */
    public void showNutritionalValues(Recipe recipe) {
        Objects.requireNonNull(recipe);
        final Map<NutritionalValue, String> formatted = recipe.getTotalNutritionalValues();
        show(nutritionCard);

        Map<NutritionalValue, Double> dailyIntakePercentages = null;
        try {
            dailyIntakePercentages = recipe.calculateDailyIntakePercentages(nutMan.getProfile());
        } catch (NullPointerException e) {
            logger.log(Level.WARNING, "Could not calculate daily intake percentages: {0}", e.getMessage());
        }

        String cal = formatted.getOrDefault(NutritionalValue.CALORIES,
                "0 " + NutritionalValue.getUnit(NutritionalValue.CALORIES));
        kcalValueLabel.setText(cal);
        setProgressBar(kcalProgressBar, dailyIntakePercentages, NutritionalValue.CALORIES);

        String fat = formatted.getOrDefault(NutritionalValue.FAT,
                "0 " + NutritionalValue.getUnit(NutritionalValue.FAT));
        fatValueLabel.setText(fat);
        setProgressBar(fatProgressBar, dailyIntakePercentages, NutritionalValue.FAT);

        String carbs = formatted.getOrDefault(NutritionalValue.CARBOHYDRATES,
                "0 " + NutritionalValue.getUnit(NutritionalValue.CARBOHYDRATES));
        carbsValueLabel.setText(carbs);
        setProgressBar(carbsProgressBar, dailyIntakePercentages, NutritionalValue.CARBOHYDRATES);

        String protein = formatted.getOrDefault(NutritionalValue.PROTEIN,
                "0 " + NutritionalValue.getUnit(NutritionalValue.PROTEIN));
        proteinValueLabel.setText(protein);
        setProgressBar(proteinProgressBar, dailyIntakePercentages, NutritionalValue.PROTEIN);

        String sugar = formatted.getOrDefault(NutritionalValue.SUGAR,
                "0 " + NutritionalValue.getUnit(NutritionalValue.SUGAR));
        sugarValueLabel.setText(sugar);
        setProgressBar(sugarProgressBar, dailyIntakePercentages, NutritionalValue.SUGAR);

        String fiber = formatted.getOrDefault(NutritionalValue.FIBER,
                "0 " + NutritionalValue.getUnit(NutritionalValue.FIBER));
        fiberValueLabel.setText(fiber);
        setProgressBar(fiberProgressBar, dailyIntakePercentages, NutritionalValue.FIBER);
    }

    /**
     * Sets the progress bar value based on daily intake percentage.
     * Progress is clamped between 0.0 and 1.0 (0% to 100%).
     *
     * @param progressBar      the progress bar to update
     * @param percentages      the map of daily intake percentages, may be null
     * @param nutritionalValue the nutritional value type
     */
    private void setProgressBar(ProgressBar progressBar,
                                Map<NutritionalValue, Double> percentages,
                                NutritionalValue nutritionalValue) {
        Objects.requireNonNull(progressBar);
        Objects.requireNonNull(percentages);
        if (!percentages.containsKey(nutritionalValue)) {
            progressBar.setProgress(0.0);
            return;
        }
        double percentage = percentages.get(nutritionalValue);
        double progress = Math.min(percentage / 100.0, 1.0);
        progressBar.setProgress(progress);
    }

    /**
     * Replaces an old ingredient in the current recipe with a new ingredient.
     *
     * @param oldIngredient the ingredient to be replaced
     * @param newName       the name of the new ingredient
     * @param grams         the quantity of the new ingredient in grams
     */
    public void replaceIngredientInRecipe(Ingredient oldIngredient, String newName, double grams) {
        ReplaceIngredientCommand command = new ReplaceIngredientCommand(this, oldIngredient, newName, grams);
        CommandInvoker.execute(command);
    }

    /**
     * Clears the recipe information components in the UI.
     */
    public void clearRecipeInfo() {
        List<Node> recipeInfoNodes = List.of(
                allergenPane,
                dietaryPreferencePane,
                recipeInfoContainer,
                ingredientPane,
                ingredientSuggestionGrid
        );
        recipeInfoNodes.forEach(this::clearComponent);
    }


    /**
     * Generic method to clear different types of JavaFX components.
     *
     * @param component the component to clear
     */
    private void clearComponent(Node component) {
        switch (component) {
            case Pane pane -> pane.getChildren().clear();
            case Label label -> label.setText("");
            case TextArea textArea -> textArea.setText("");
            default -> logger.log(Level.WARNING, "Couldn't clear component: {0}", component.getId());
        }
    }

    /**
     * Shows a node by making it visible and managed.
     *
     * @param node the node to show
     */
    public void show(Node node) {
        node.setManaged(true);
        node.setVisible(true);
    }

    /**
     * Resets the nutritional overview to zero values.
     */
    public void resetNutritionOverview() {
        kcalValueLabel.setText("0 " + NutritionalValue.getUnit(NutritionalValue.CALORIES));
        fatValueLabel.setText("0 " + NutritionalValue.getUnit(NutritionalValue.FAT));
        carbsValueLabel.setText("0 " + NutritionalValue.getUnit(NutritionalValue.CARBOHYDRATES));
        proteinValueLabel.setText("0 " + NutritionalValue.getUnit(NutritionalValue.PROTEIN));
        sugarValueLabel.setText("0 " + NutritionalValue.getUnit(NutritionalValue.SUGAR));
        fiberValueLabel.setText("0 " + NutritionalValue.getUnit(NutritionalValue.FIBER));

        resetProgressBars(List.of(kcalProgressBar, fatProgressBar, carbsProgressBar,
                proteinProgressBar, sugarProgressBar, fiberProgressBar));
    }

    /**
     * Resets multiple progress bars to zero.
     *
     * @param progressBars the list of progress bars to reset
     */
    private void resetProgressBars(List<ProgressBar> progressBars) {
        for (ProgressBar bar : progressBars) {
            if (bar != null) {
                bar.setProgress(0.0);
            }
        }
    }


    /**
     * Inner class to handle recipe analysis using the template method pattern.
     */
    private class RecipeAnalysisHandler extends RecipeAnalysisTemplate {
        @Override
        protected void doAnalysis(String recipeText)
                throws AIMalfunctionException, IngredientNotFoundException {
            Recipe recipe = nutMan.analyzeRecipe(recipeText);
            String unifiedRecipe = NutritionManager.formatRecipeToString(recipe);
            Platform.runLater(() -> {
                displayRecipeInfo(unifiedRecipe);
                showConflictingIngredients(recipe);
            });
        }

        @Override
        protected void handleAiError(AIMalfunctionException e) {
            logger.log(Level.SEVERE, "AI API error: {0}", e.getMessage());
            String userMessage = DialogueUtilityClass.mapAiErrorMessage(e);
            Platform.runLater(() -> showRecipeInfoMessage(foodBibleErrorBox,
                    foodBibleErrorText, recipeInfoContainer, userMessage));
        }

        @Override
        protected void handleIngredientError(IngredientNotFoundException e) {
            logger.log(Level.WARNING, "Ingredient not found during analysis: {0}", e.getMessage());
            String ingredientName = extractIngredientName(e.getMessage());
            String errorMessage = DialogueUtilityClass.getIngredientNotFoundMessage(ingredientName);
            Platform.runLater(() -> showRecipeInfoMessage(foodBibleErrorBox,
                    foodBibleErrorText, recipeInfoContainer, errorMessage));
        }

        @Override
        protected void cleanup() {
            Platform.runLater(() -> analyzeRecipeButton.setDisable(false));
        }
    }
}