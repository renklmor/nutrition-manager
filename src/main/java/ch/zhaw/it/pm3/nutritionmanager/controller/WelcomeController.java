package ch.zhaw.it.pm3.nutritionmanager.controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.controller.loader.ViewLoader;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

/**
 * Controller for the welcome view.
 */
public class WelcomeController extends UtilityController {
    private static final Logger logger = Logger.getLogger(WelcomeController.class.getName());

    @FXML
    private void startApplication(ActionEvent event) {
        try {
            ViewLoader.PROFILE.getViewLoaderManager().switchToView();
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Failed to load profile view: {0}", e.getMessage());
            throw new RuntimeException("Could not switch to profile view", e);
        }
    }
}

