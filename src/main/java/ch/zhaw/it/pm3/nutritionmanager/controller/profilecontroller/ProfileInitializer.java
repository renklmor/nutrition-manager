package ch.zhaw.it.pm3.nutritionmanager.controller.profilecontroller;

import java.util.Objects;

import ch.zhaw.it.pm3.nutritionmanager.controller.UtilityController;
import ch.zhaw.it.pm3.nutritionmanager.model.Activity;
import ch.zhaw.it.pm3.nutritionmanager.model.Constituent;
import ch.zhaw.it.pm3.nutritionmanager.model.Gender;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Populates UI containers for profile settings (activities, allergens,
 * dietary preferences and gender options).
 */
public class ProfileInitializer {

    private static final double SPACING = 8.0;
    private final ProfileToggleHandler toggleHandler;
    private ProfileControllerInterface controllerRef;
    
    /**
     * Creates a ProfileInitializer with the given toggle handler.
     *
     * @param toggleHandler the handler for toggling selections, must not be null
     * @throws NullPointerException if toggleHandler is null
     */
    public ProfileInitializer(ProfileToggleHandler toggleHandler) {
        this.toggleHandler = Objects.requireNonNull(toggleHandler);
    }

    /**
     * Initializes the profile UI components in the given controller.
     *
     * @param controller the profile controller interface, must not be null
     * @throws NullPointerException if controller is null
     */
    public void initialize(ProfileControllerInterface controller) {
        this.controllerRef = Objects.requireNonNull(controller);
        HBox activityContainer = controller.getActivityRadioContainer();
        activityContainer.getChildren().clear();

        UtilityController.populateContainerWithCustomFrames(
                activityContainer,
                Activity.getAllValues(),
                this::createActivityFrame);

        FlowPane allergenContainer = controller.getAllergenContainer();
        allergenContainer.getChildren().clear();

        UtilityController.populateContainerWithCustomFrames(
                allergenContainer,
                Constituent.ALLERGENS,
                c -> UtilityController.createConstituentFrame(c, true));

        FlowPane dietary = controller.getDietaryPreferenceContainer();
        dietary.getChildren().clear();

        UtilityController.populateContainerWithCustomFrames(
                dietary,
                Constituent.DIETARY_PREFERENCES,
                this::createDietaryPreferenceFrame);

        HBox genderBox = controller.getGenderOptionsContainer();
        genderBox.getChildren().clear();

        for (Gender gender : Gender.values()) {
            RadioButton rb = new RadioButton(
                    gender.toString());
            rb.setToggleGroup(controller.getGenderToggleGroup());
            rb.getStyleClass().add("gender-option-radio");
            rb.setUserData(gender);
            genderBox.getChildren().add(rb);
        }
    }

    private VBox createActivityFrame(Activity activity) {
        Objects.requireNonNull(activity);

        VBox frame = new VBox();
        frame.getStyleClass().add("activity-option");
        frame.setAlignment(Pos.CENTER);
        frame.setSpacing(SPACING);

        ToggleButton toggleButton = new ToggleButton(activity.getName());
        toggleButton.setToggleGroup(controllerGetActivityToggleGroup());
        toggleButton.getStyleClass().add("activity-title");

        Label description = new Label(activity.getDescription());
        description.getStyleClass().add("activity-description");

        frame.getChildren().addAll(toggleButton, description);
        frame.setOnMouseClicked(event -> toggleHandler.toggleActivity(frame, controllerFromEvent()));

        return frame;
    }

    private ProfileControllerInterface controllerFromEvent() {
        return controllerRef;
    }

    private ToggleGroup controllerGetActivityToggleGroup() {
        return controllerRef.getActivityToggleGroup();
    }

    /**
     * Creates a VBox frame for displaying a dietary preference.
     *
     * @param preference the dietary preference constituent to display
     * @return a VBox containing the formatted dietary preference
     */
    private VBox createDietaryPreferenceFrame(Constituent preference) {
        VBox frame = UtilityController.createConstituentFrame(preference, false);

        frame.setOnMouseClicked(event -> toggleHandler.toggleDietaryPreferenceSelection(frame, controllerRef));

        return frame;
    }

}
