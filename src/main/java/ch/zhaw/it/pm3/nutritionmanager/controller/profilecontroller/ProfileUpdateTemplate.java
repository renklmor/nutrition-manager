package ch.zhaw.it.pm3.nutritionmanager.controller.profilecontroller;

import java.io.IOException;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.model.Activity;
import ch.zhaw.it.pm3.nutritionmanager.model.Gender;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

/**
 * Abstract class that provides generic handlers using the template method pattern.
 * It defines the skeleton of the profile update algorithm.
 */
public abstract class ProfileUpdateTemplate {

    private static final Logger logger = Logger.getLogger(ProfileUpdateTemplate.class.getName());

    /**
     * Template method that defines the profile update algorithm.
     * Validates activity and gender, updates profile data, saves to storage,
     * and updates the UI accordingly.
     *
     * @param view the profile controller view
     * @throws IllegalArgumentException if the profile data is invalid
     * @throws IOException if saving fails
     */
    public final void updateProfile(ProfileControllerInterface view) throws IllegalArgumentException, IOException {
        logger.info("Updating profile.");
        hideInfoLabel(view);
        try {
            validateActivity(view);
            validateGender(view);

            updateProfileWithData(view);
            saveProfile(view);
            controlProfileInfoLabel(view);
        } catch (IOException | IllegalArgumentException e) {
            handleSaveErrors(view, e);
            throw e;
        }
    }

    /**
     * Validates activity selection.
     *
     * @param view the profile controller view
     * @return the selected activity or null if invalid
     */
    protected abstract Activity validateActivity(ProfileControllerInterface view);

    /**
     * Validates gender selection.
     *
     * @param view the profile controller view
     * @return the selected gender or null if invalid
     */
    protected abstract Gender validateGender(ProfileControllerInterface view);

    /**
     * Updates the profile with data from the view.
     *
     * @param view the profile controller view
     * @throws IllegalArgumentException if the profile data is invalid
     */
    protected abstract void updateProfileWithData(ProfileControllerInterface view) throws IllegalArgumentException;

    /**
     * Saves the profile to persistent storage.
     *
     * @param view the profile controller view
     * @throws IOException if saving fails
     */
    protected abstract void saveProfile(ProfileControllerInterface view) throws IOException;

    /**
     * Sets the info label in the view.
     *
     * @param view the profile controller view
     * @throws IOException if setting the label fails
     */
    protected abstract void controlProfileInfoLabel(ProfileControllerInterface view) throws IOException;

    /**
     * Hides the info label in the view.
     *
     * @param view the profile controller view
     */
    protected void hideInfoLabel(ProfileControllerInterface view) {
        Platform.runLater(() -> {
            Label infoLabel = view.getInfoLabel();
            infoLabel.setVisible(false);
            infoLabel.setManaged(false);
        });
    }

    /**
     * Shows an error message in the view.
     *
     * @param view the profile controller view
     * @param message the error message
     */
    protected void observeProfileError(ProfileControllerInterface view, String message) {
        Platform.runLater(() -> {
            Label infoLabel = view.getInfoLabel();
            infoLabel.setText(message);
            infoLabel.setTextFill(Color.RED);
        });
    }

    /**
     * Shows a success message in the view.
     *
     * @param view the profile controller view
     * @param message the success message
     */
    protected void showSuccessMessage(ProfileControllerInterface view, String message) {
        Platform.runLater(() -> {
            Label infoLabel = view.getInfoLabel();
            infoLabel.setText(message);
            infoLabel.setTextFill(Color.GREEN);
        });
    }

    /**
     * Handles save errors.
     *
     * @param view the profile controller view
     * @param e the exception
     */
    protected abstract void handleSaveErrors(ProfileControllerInterface view, Exception e);
}

