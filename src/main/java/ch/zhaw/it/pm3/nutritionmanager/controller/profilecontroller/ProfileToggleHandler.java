package ch.zhaw.it.pm3.nutritionmanager.controller.profilecontroller;

import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.scene.Node;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;

/**
 * Handles toggle-related UI interactions (activity and dietary preference).
 */
public class ProfileToggleHandler {

    private static final Logger logger = Logger.getLogger(ProfileToggleHandler.class.getName());
    private static final String SELECTED = "selected";

    /**
     * Toggle an activity frame selection. Ensures only a single activity
     * can be selected at once.
     *
     * @param frame The VBox frame representing the activity to select.
     * @param view  The profile controller interface containing the toggle group.
     */
    public void toggleActivity(VBox frame, ProfileControllerInterface view) {
        if (frame == null || view == null) {
            return;
        }

        Node newToggle = frame.getChildren().getFirst();
        if (!(newToggle instanceof Toggle)
            || !view.getActivityToggleGroup().getToggles().contains((Toggle) newToggle)) {
            logger.log(Level.WARNING,
                "Frame (Id: {0}) is not part of activityToggleGroup",
                frame.getId());
            return;
        }

        ToggleButton currentToggleButton = (ToggleButton) view.getActivityToggleGroup().getSelectedToggle();
        if (currentToggleButton != null) {
            VBox currentFrame = (VBox) currentToggleButton.getParent();
            currentFrame.getStyleClass().remove(SELECTED);
            logger.log(Level.FINEST,
                "Removed selection from frame (activity: {0})",
                currentToggleButton.getText());
        }

        frame.getStyleClass().add(SELECTED);
        view.getActivityToggleGroup().selectToggle((Toggle) newToggle);
    }

    /**
     * Toggle a dietary preference frame selection. Ensures only a single
     * dietary preference can be selected at once.
     *
     * @param frame The VBox frame representing the dietary preference to select.
     * @param view  The profile controller interface containing the dietary preference container.
     */
    public void toggleDietaryPreferenceSelection(VBox frame, ProfileControllerInterface view) {
        if (frame == null) {
            return;
        }

        if (frame.getStyleClass().contains(SELECTED)) {
            frame.getStyleClass().remove(SELECTED);
            view.getDietaryPreferenceToggleGroup().selectToggle(null);
            return;
        }

        for (int i = 0; i < view.getDietaryPreferenceContainer().getChildren().size(); i++) {
            VBox otherFrame = (VBox) view.getDietaryPreferenceContainer().getChildren().get(i);
            if (otherFrame != frame) {
                otherFrame.getStyleClass().remove(SELECTED);
            }
        }

        frame.getStyleClass().add(SELECTED);
    }

}
