package ch.zhaw.it.pm3.nutritionmanager;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.controller.DialogueUtilityClass;
import ch.zhaw.it.pm3.nutritionmanager.controller.loader.ViewLoader;
import ch.zhaw.it.pm3.nutritionmanager.controller.loader.ViewLoaderManager;
import ch.zhaw.it.pm3.nutritionmanager.controller.loader.WelcomeLoader;
import ch.zhaw.it.pm3.nutritionmanager.dao.ProfileDao;
import ch.zhaw.it.pm3.nutritionmanager.model.NutritionManager;
import ch.zhaw.it.pm3.nutritionmanager.model.Profile;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 * Main application class for the Nutrition Manager.
 */
public class App extends Application {
    private static final Logger logger = Logger.getLogger(App.class.getName());
    private static final int SCENE_WIDTH = 1080;
    private static final int SCENE_HEIGHT = 700;

    /**
     * The main entry point for the application.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Starts the JavaFX application by initializing controllers and launching the main application window.
     *
     * @param primaryStage the primary stage for this application, onto which the application scene can be set
     */
    @Override
    public void start(Stage primaryStage) {
        logger.info("Initializing JavaFX application");
        ViewLoaderManager.initialize(primaryStage);
        try {
            initializeApplication();
        } catch (IOException e) {
            logger.log(Level.WARNING, "Couldn''t initialize Application: {0}", e.getMessage());
            Platform.exit();
        }
        addLogoToStage(primaryStage);
        primaryStage.setTitle("Nutrition Manager");
        primaryStage.setMinWidth(SCENE_WIDTH);
        primaryStage.setMinHeight(SCENE_HEIGHT);
        primaryStage.setResizable(false);
        
        primaryStage.setOnCloseRequest(event -> {
            boolean shouldExit = showExitConfirmationDialog();
            if (!shouldExit) {
                event.consume(); 
            }
        });
        
        primaryStage.show();
        logger.fine("JavaFX application started successfully");
    }

    /**
     * Initializes application components and loads the Profile Setup scene.
     *
     * @throws IOException if view resources cannot be loaded
     */
    private static void initializeApplication() throws IOException {
        logger.fine("Initializing application components");

        logger.finest("Initializing domain components");
        NutritionManager nutritionManager = NutritionManager.getInstance();
        ProfileDao profileDao = new ProfileDao();
        Profile profile = profileDao.load();
        if (profile == null) {
            logger.info("No valid profile found in JSON, creating new empty profile");
            profile = new Profile();
        }
        nutritionManager.setProfile(profile);

        logger.finest("Initializing view loaders");
        WelcomeLoader welcomeLoader = (WelcomeLoader) ViewLoader.WELCOME.getViewLoaderManager();

        logger.info("Loading and switching to Welcome scene");
        welcomeLoader.switchToView();
    }

    /**
     * Sets the stage icon from "images/icon.png".
     * Logs success or failure.
     */
    private static void addLogoToStage(Stage stage) {
        logger.finest("Setting logo to stage");
        ClassLoader appClassLoader = Thread.currentThread().getContextClassLoader();
        try (InputStream inputStream = appClassLoader.getResourceAsStream("images/icon.png")) {
            if (inputStream != null) {
                stage.getIcons().add(new Image(inputStream));
                logger.finest("Logo has been set");
            }
        } catch (IOException e) {
            logger.warning("Failed to load logo: " + e.getMessage());
        }
    }

    /**
     * Displays a confirmation dialog before exiting the application.
     *
     * @return true if the user wants to exit, false otherwise
     */
    public static boolean showExitConfirmationDialog() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(DialogueUtilityClass.CONFIRM_EXIT_TITLE);
        alert.setHeaderText(DialogueUtilityClass.CONFIRM_EXIT_HEADER);
        alert.setContentText(DialogueUtilityClass.CONFIRM_EXIT_CONTENT);
        
        ButtonType buttonJa = new ButtonType(DialogueUtilityClass.CONFIRM_EXIT_BUTTON_YES);
        ButtonType buttonNein = new ButtonType(DialogueUtilityClass.CONFIRM_EXIT_BUTTON_NO);
        alert.getButtonTypes().setAll(buttonJa, buttonNein);

        if (App.class.getResource("/styles/common-style.css") != null) {
            alert.getDialogPane().getStylesheets().add(
                Objects.requireNonNull(App.class.getResource("/styles/common-style.css")).toExternalForm()
            );
        }
        alert.getDialogPane().getStyleClass().add("alert");
        
        styleAlertButton(alert, buttonJa);
        styleAlertButton(alert, buttonNein);
        
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == buttonJa) {
            logger.info("User confirmed application exit");
            return true;
        } else {
            logger.info("User cancelled application exit");
            return false;
        }
    }

    /**
     * Applies the alert-button style class to a button in an alert dialog.
     *
     * @param alert the alert dialog containing the button
     * @param buttonType the button type to style
     */
    private static void styleAlertButton(Alert alert, ButtonType buttonType) {
        Node buttonNode = alert.getDialogPane().lookupButton(buttonType);
        if (buttonNode != null) {
            buttonNode.getStyleClass().add("alert-button");
        }
    }
}