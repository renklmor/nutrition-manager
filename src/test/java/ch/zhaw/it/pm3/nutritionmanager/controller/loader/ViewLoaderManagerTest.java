package ch.zhaw.it.pm3.nutritionmanager.controller.loader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import javafx.stage.Stage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxToolkit;
import org.testfx.framework.junit5.ApplicationExtension;

@ExtendWith(ApplicationExtension.class)
class ViewLoaderManagerTest {

    ViewLoaderManager viewLoaderManager = new ViewLoaderManager("/ch/zhaw/it/pm3/nutritionmanager/MainView.fxml");

    @Test
    @DisplayName("Test Constructor with valid FXML path")
    void testConstructorWithValidPath() {
        assertNotNull(viewLoaderManager, "ViewLoaderManager should be instantiated with a valid FXML path");
    }

    @Test
    @DisplayName("Test Constructor with invalid FXML path")
    void testConstructorWithInvalidPath() {
        String invalidPath = "InvalidPath";
        assertThrows(IllegalArgumentException.class, () -> new ViewLoaderManager(invalidPath),
                "Constructor should throw IllegalArgumentException for invalid FXML path");
    }

    @Test
    @DisplayName("Test Constructor with null FXML path")
    void testConstructorWithNullPath() {
        assertThrows(NullPointerException.class, () -> new ViewLoaderManager(null),
                "Constructor should throw NullPointerException for null FXML path");
    }

    @Test
    @DisplayName("Test initialize with valid stage")
    void testInitializeWithValidStage() {
        javafx.application.Platform.runLater(() -> {
            Stage dummyStage = new Stage();
            ViewLoaderManager.initialize(dummyStage);
            assertEquals(dummyStage, ViewLoaderManager.getPrimaryStage(), "Primary stage should be set correctly");
        });
    }

    @Test
    @DisplayName("Test initialize with null stage")
    void testInitializeWithNullStage() {
        assertThrows(NullPointerException.class, () -> ViewLoaderManager.initialize(null),
                "Initialize should throw NullPointerException for null stage");
    }

    @Test
    @DisplayName("Test loadAndSwitchScene method")
    void testLoadAndSwitchScene() throws Exception {
        Stage stage = FxToolkit.registerPrimaryStage();
        ViewLoaderManager.initialize(stage);
        FxToolkit.setupFixture(() -> {
            try {
                viewLoaderManager.switchToView();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        assertNotNull(stage.getScene(), "Scene should be set on the primary stage after loading");
        assertNotNull(stage.getScene().getRoot(), "Scene root should not be null after loading");
        assertTrue(stage.isResizable(), "Stage should be resizable");
        assertFalse(stage.isMaximized(), "Stage should not be maximized");
        assertTrue(stage.getMaxWidth() > 0, "Stage max width should be greater than zero");
    }

    @Test
    @DisplayName("Test getController method")
    void testGetController() throws Exception {
        Stage stage = FxToolkit.registerPrimaryStage();
        ViewLoaderManager.initialize(stage);

        FxToolkit.setupFixture(() -> {
            try {
                viewLoaderManager.switchToView();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Object controller = viewLoaderManager.getController();
        assertNotNull(controller, "Controller should not be null after loading the scene");
    }
}