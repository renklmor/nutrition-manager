package ch.zhaw.it.pm3.nutritionmanager.controller.profilecontroller;

import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.controller.DialogueUtilityClass;
import ch.zhaw.it.pm3.nutritionmanager.dto.ProfileDto;
import ch.zhaw.it.pm3.nutritionmanager.model.Activity;
import ch.zhaw.it.pm3.nutritionmanager.model.Constituent;
import ch.zhaw.it.pm3.nutritionmanager.model.Gender;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

/**
 * Extracts input data from the profile UI and converts it into model values.
 */
public class ProfileInputExtractor {
    private static final Logger logger = Logger.getLogger(ProfileInputExtractor.class.getName());
    
    /**
     * Returns the set of selected constituents (allergens + dietary preference)
     * as represented in the view.
     *
     * @param view the view to inspect
     * @return a set of selected Constituent values
     */
    public Set<Constituent> getSelectedConstituents(ProfileControllerInterface view) {
        Set<Constituent> selected = new HashSet<>();
        addSelectedFromContainer(view.getAllergenContainer(), selected);

        if (view.getDietaryPreferenceContainer() != null) {
            for (int i = 0; i < view.getDietaryPreferenceContainer().getChildren().size(); i++) {
                VBox frame = (VBox) view.getDietaryPreferenceContainer().getChildren().get(i);
                if (frame.getStyleClass().contains("selected")) {
                    selected.add(Constituent.DIETARY_PREFERENCES.get(i));
                    break;
                }
            }
        }

        return selected;
    }

    private void addSelectedFromContainer(FlowPane container,
                                          Set<Constituent> selected) {
        for (int i = 0; i < container.getChildren().size(); i++) {
            VBox frame = (VBox) container.getChildren().get(i);
            if (frame.getStyleClass().contains("selected")) {
                selected.add(Constituent.ALLERGENS.get(i));
            }
        }
    }

    /**
     * Returns the currently selected Activity from the view.
     *
     * @param view the view to query
     * @return the selected Activity or null if none
     */
    public Activity getSelectedActivity(ProfileControllerInterface view) {
        Toggle toggle = view.getActivityToggleGroup().getSelectedToggle();
        if (toggle == null) {
            return null;
        }

        if (!(toggle instanceof javafx.scene.control.ToggleButton tb)) {
            return null;
        }

        String activityText = tb.getText();
        for (Activity activity : Activity.getAllValues()) {
            if (activity.getName().equals(activityText)) {
                return activity;
            }
        }

        return null;
    }

    /**
     * Returns the selected Gender from the view.
     *
     * @param view the view to query
     * @return the selected Gender or null if none
     */
    public Gender getSelectedGender(ProfileControllerInterface view) {
        Toggle selected = view.getGenderToggleGroup().getSelectedToggle();
        if (selected instanceof javafx.scene.control.RadioButton rb
            && rb.getUserData() instanceof Gender g) {
            return g;
        }

        return null;
    }

    /**
     * Parses an integer from the given TextField.
     *
     * @param field the TextField to parse
     * @return the parsed integer
     * @throws IllegalArgumentException if parsing fails
     */
    public int parseInt(TextField field) {
        String text = getFieldText(field);
        int value;
        try {
            value = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            logger.log(Level.WARNING, "Couldn't parse integer at {0}", field.getUserData());
            throw new IllegalArgumentException(
                String.format(DialogueUtilityClass.ERROR_FIELD_INVALID, field.getUserData()));
        }
        return value;
    }

    /**
     * Builds a ProfileDto from the current values in the view.
     *
     * @param view the profile controller view
     * @return dto with all user entered values
     */
    public ProfileDto extractProfile(final ProfileControllerInterface view) {
        ProfileDto dto = new ProfileDto();
        String api = getFieldText(view.getApiKeyField());
        dto.setOpenRouterKey(api);
        dto.setName(getFieldText(view.getNameField()));
        dto.setAge(parseInt(view.getAgeField()));
        dto.setWeight(parseInt(view.getWeightField()));
        dto.setHeight(parseInt(view.getHeightField()));
        dto.setGender(getSelectedGender(view));
        dto.setActivity(getSelectedActivity(view));
        dto.setSelectedConstituents(getSelectedConstituents(view));
        return dto;
    }

    private String getFieldText(TextField field) {
        return field.getText() == null ? "" : field.getText().trim();
    }
}
