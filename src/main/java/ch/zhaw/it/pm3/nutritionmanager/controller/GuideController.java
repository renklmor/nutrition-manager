package ch.zhaw.it.pm3.nutritionmanager.controller;

import java.util.logging.Logger;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;

/**
 * Controller for the guide view that displays help text and usage instructions.
 */
public class GuideController extends UtilityController {
    private static final Logger logger = Logger.getLogger(GuideController.class.getName());

    /**
     * Handles the action of closing the guide window.
     *
     * @param event the action event triggered by clicking the close button
     */
    @FXML
    private void closeGuide(ActionEvent event) {
        logger.info("Closing guide window");

        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}