package ch.zhaw.it.pm3.nutritionmanager.controller.command;

import java.io.IOException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.controller.loader.ViewLoader;
import ch.zhaw.it.pm3.nutritionmanager.controller.profilecontroller.ProfileController;
import javafx.application.Platform;
import javafx.scene.control.Label;

/**
 * Command to navigate to the main view.
 */
public class NavigateToMainViewCommand implements Command {

    private static final Logger logger = Logger.getLogger(NavigateToMainViewCommand.class.getName());

    private final ProfileController controller;
    
    /**
     * Creates a new NavigateToMainViewCommand.
     *
     * @param controller the profile controller, must not be null
     * @throws NullPointerException if controller is null
     */
    public NavigateToMainViewCommand(ProfileController controller) {
        this.controller = Objects.requireNonNull(controller, "Controller must not be null");
    }

    /**
     * Executes the command to navigate to the main view.
     * Validates the profile, updates it, and switches to the main view.
     * Displays error messages if validation or loading fails.
     */
    @Override
    public void execute() {
        if (controller.getProfile() == null) {
            showError("Profile hasn't been set");
            return;
        }
        try {
            controller.new ProfileUpdateHandler().updateProfile(controller);
            ViewLoader.MAIN.getViewLoaderManager().switchToView();
        } catch (IllegalArgumentException e) {
            String msg = e.getMessage();
            logger.log(Level.WARNING, "Can't switch to main window, {0}", msg);
            showError(msg);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Failed to load main window", e);
            throw new RuntimeException("Failed to load main window", e);
        }
    }

    private void showError(String message) {
        Label infoLabel = controller.getInfoLabel();
        Platform.runLater(() -> {
            infoLabel.setVisible(true);
            infoLabel.setManaged(true);
            infoLabel.setText(message != null ? message : "Unknown error");
            infoLabel.setStyle("-fx-text-fill: red;");
        });
    }
}

