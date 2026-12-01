package ch.zhaw.it.pm3.nutritionmanager.controller.profilecontroller;

import ch.zhaw.it.pm3.nutritionmanager.model.Profile;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;


/**
 * Minimal view abstraction exposing UI controls used by profile helpers.
 */
public interface ProfileControllerInterface {

    /**
     * Returns the name text field.
     */
    TextField getNameField();

    /**
     * Returns the age text field.
     */
    TextField getAgeField();

    /**
     * Returns the weight text field.
     */
    TextField getWeightField();

    /**
     * Returns the height text field.
     */
    TextField getHeightField();

    /**
     * Returns the API key text field.
     */
    TextField getApiKeyField();

    /**
     * Returns the label used to display information or errors.
     */
    Label getInfoLabel();

    /**
     * Returns the container holding activity radio options.
     */
    HBox getActivityRadioContainer();

    /**
     * Returns the container holding allergen frames.
     */
    FlowPane getAllergenContainer();

    /**
     * Returns the container holding dietary preference frames.
     */
    FlowPane getDietaryPreferenceContainer();

    /**
     * Returns the container used for gender option radio buttons.
     */
    HBox getGenderOptionsContainer();

    /**
     * Returns the toggle group used for gender selection.
     */
    ToggleGroup getGenderToggleGroup();

    /**
     * Returns the toggle group used for activity selection.
     */
    ToggleGroup getActivityToggleGroup();

    /**
     * Returns the toggle group used for dietary preference selection.
     */
    ToggleGroup getDietaryPreferenceToggleGroup();

    /**
     * Returns the current profile model.
     */
    Profile getProfile();

}
