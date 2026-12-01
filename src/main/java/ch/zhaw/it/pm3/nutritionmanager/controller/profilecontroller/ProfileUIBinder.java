package ch.zhaw.it.pm3.nutritionmanager.controller.profilecontroller;

import java.util.ArrayList;
import java.util.List;

import ch.zhaw.it.pm3.nutritionmanager.model.Activity;
import ch.zhaw.it.pm3.nutritionmanager.model.Constituent;
import ch.zhaw.it.pm3.nutritionmanager.model.Gender;
import ch.zhaw.it.pm3.nutritionmanager.model.Profile;
import javafx.scene.Node;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;

/**
 * Binds values from a {@link Profile} model into the UI controls exposed by
 * {@link ProfileControllerInterface}.
 */
public class ProfileUIBinder {

    /**
     * Bind the provided profile values into the UI controls exposed by the view.
     *
     * @param view the view exposing UI controls
     * @param profile the profile whose values should be displayed
     */
    public void bind(ProfileControllerInterface view, Profile profile) {
        if (profile == null) {
            return;
        }

        applyBasicFieldsToUI(view, profile);
        applyGenderToUI(view, profile.getGender());
        applyActivityToUI(view, profile.getActivity());
        applyConstituentsToUI(view, new ArrayList<>(profile.getSelectedConstituents()));
    }

    private void applyBasicFieldsToUI(ProfileControllerInterface view, Profile profile) {
        view.getApiKeyField().setText(profile.getOpenRouterKey());
        view.getNameField().setText(profile.getName());
        view.getAgeField().setText(Integer.toString(profile.getAge()));
        view.getWeightField().setText(Integer.toString(profile.getWeight()));
        view.getHeightField().setText(Integer.toString(profile.getHeight()));
    }

    private void applyGenderToUI(ProfileControllerInterface view, Gender gender) {
        if (gender == null) {
            return;
        }

        for (Toggle t : view.getGenderToggleGroup().getToggles()) {
            if (t instanceof RadioButton rb && gender == rb.getUserData()) {
                view.getGenderToggleGroup().selectToggle(rb);
                break;
            }
        }
    }

    private void applyActivityToUI(ProfileControllerInterface view, Activity activity) {
        if (activity == null) {
            return;
        }

        for (Node node : view.getActivityRadioContainer().getChildren()) {
            if (node instanceof VBox vbox
                && !vbox.getChildren().isEmpty()
                && vbox.getChildren().getFirst() instanceof ToggleButton tb
                && tb.getText().equals(activity.getName())) {
                view.getActivityToggleGroup().selectToggle(tb);
                vbox.getStyleClass().add("selected");
            }
        }
    }

    private void applyConstituentsToUI(ProfileControllerInterface view,
                                       List<Constituent> selectedConstituents) {
        if (selectedConstituents == null || selectedConstituents.isEmpty()) {
            return;
        }

        for (int i = 0; i < view.getAllergenContainer().getChildren().size(); i++) {
            VBox frame = (VBox) view.getAllergenContainer().getChildren().get(i);
            Constituent allergen = Constituent.ALLERGENS.get(i);
            applyConstituentSelectionToFrame(frame, allergen, selectedConstituents);
        }

        if (view.getDietaryPreferenceContainer() != null) {
            for (int i = 0; i < view.getDietaryPreferenceContainer().getChildren().size(); i++) {
                VBox frame = (VBox) view.getDietaryPreferenceContainer().getChildren().get(i);
                frame.getStyleClass().remove("selected");
                Constituent preference = Constituent.DIETARY_PREFERENCES.get(i);
                if (selectedConstituents.contains(preference)) {
                    frame.getStyleClass().add("selected");
                    break;
                }
            }
        }
    }

    private static void applyConstituentSelectionToFrame(VBox frame,
                                                         Constituent constituent,
                                                         List<Constituent> selectedConstituents) {
        if (selectedConstituents.contains(constituent)) {
            if (!frame.getStyleClass().contains("selected")) {
                frame.getStyleClass().add("selected");
            }
        } else {
            frame.getStyleClass().remove("selected");
        }
    }

}
