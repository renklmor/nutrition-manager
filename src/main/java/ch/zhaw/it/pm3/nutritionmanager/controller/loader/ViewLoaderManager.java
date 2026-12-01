package ch.zhaw.it.pm3.nutritionmanager.controller.loader;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import lombok.Getter;

/**
 * Manages the loading and switching of JavaFX views (FXML files).
 * Provides utility methods for creating stages, popups, and switching between views.
 * Must be initialized with a primary stage before use.
 */
public class ViewLoaderManager {
    private static final Logger logger = Logger.getLogger(ViewLoaderManager.class.getName());
    /**
     * -- GETTER --
     *  Gets the primary stage of the application.
     *
     */
    @Getter
    private static Stage primaryStage;
    private final String fxmlPath;
    private FXMLLoader loader;

    /**
     * Creates a ViewLoaderManager for the specified FXML resource path.
     *
     * @param fxmlPath path to the FXML file (must not be null and must point to a valid FXML file)
     * @throws NullPointerException     if {@code fxmlPath} is null
     * @throws IllegalArgumentException if {@code fxmlPath} does not point to a valid FXML file
     */
    protected ViewLoaderManager(String fxmlPath) {
        this.fxmlPath = fxmlPath;
        loader = createLoader(fxmlPath);
    }

    /**
     * Initialize the view system with the primary stage.
     *
     * @param stage The primary stage of the application
     */
    public static void initialize(Stage stage) {
        Objects.requireNonNull(stage, "Stage cannot be null");
        primaryStage = stage;
    }


    /**
     * Displays the specified FXML view in a new stage with the given title and dimensions.
     *
     * @param fxmlPath the path to the FXML file
     * @param title the title of the new stage
     * @param width the width of the stage
     * @param height the height of the stage
     * @return the created Stage
     * @throws IOException if the FXML file cannot be loaded
     * @throws IllegalArgumentException if width or height is negative
     * @throws NullPointerException if title is null
     */
    public static Stage showInNewStage(String fxmlPath, String title, double width, double height) throws IOException {
        Objects.requireNonNull(title);
        if (width < 0 || height < 0) {
            throw new IllegalArgumentException("Width or height cannot be negative");
        }
        FXMLLoader loader = createLoader(fxmlPath);
        Parent root = loader.load();
        Scene scene = new Scene(root, width, height);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle(title);
        return stage;
    }

    /**
     * Configures the given stage as a popup window centered over the parent stage.
     *
     * @param stage        the stage to configure as a popup
     * @param parentStage  the parent stage to center the popup over
     * @param width        the width of the popup
     * @param height       the height of the popup
     * @throws IllegalArgumentException if widthRatio or heightRatio is negative
     * @throws NullPointerException     if stage or parentStage is null
     */
    public static void turnStageIntoPopup(Stage stage, Stage parentStage, double width, double height) {
        Objects.requireNonNull(stage);
        Objects.requireNonNull(parentStage);
        if (width < 0 || height < 0) {
            throw new IllegalArgumentException("Width or height ratio cannot be negative");
        }
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initStyle(StageStyle.UNDECORATED);
        stage.initOwner(parentStage);
        stage.setResizable(false);
        double centerX = parentStage.getX() + (parentStage.getWidth() - width) / 2;
        double centerY = parentStage.getY() + (parentStage.getHeight() - height) / 2;
        stage.setX(centerX);
        stage.setY(centerY);
    }

    private static FXMLLoader createLoader(String fxmlPath) {
        Objects.requireNonNull(fxmlPath, "FXML path cannot be null");
        URL fxmlUrl = ViewLoaderManager.class.getResource(fxmlPath);
        if (fxmlUrl == null) {
            throw new IllegalArgumentException("Invalid FXML path: " + fxmlPath);
        }
        return new FXMLLoader(fxmlUrl);
    }
    
    /**
     * Load and switch to this view.
     *
     * @throws IOException If the FXML file cannot be loaded
     */
    public void switchToView() throws IOException {
        logger.log(Level.FINE, "Loading and switching scene for {0}", fxmlPath);
        loader = new FXMLLoader(getClass().getResource(fxmlPath));
 
        Parent root = loader.load();
        Scene scene = new Scene(root);
 
        primaryStage.setResizable(true);
        primaryStage.setMaximized(false);
        primaryStage.setMaxWidth(Screen.getPrimary().getVisualBounds().getWidth());
        primaryStage.setMaxHeight(Screen.getPrimary().getVisualBounds().getHeight());
        primaryStage.setScene(scene);
    }

    /**
     * This method logs the access at level FINE including the FXML path, and returns the
     * controller object currently held by the loader.
     *
     * @return the controller object for the loaded FXML view, or null if the FXMLLoader has not
     *     been loaded or no controller was specified in the FXML
     */
    public Object getController() {
        logger.log(Level.FINE, "Getting controller from view {0}", fxmlPath);
        return loader.getController();
    }

}