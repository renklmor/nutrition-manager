package ch.zhaw.it.pm3.nutritionmanager.controller.profilecontroller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.controller.DialogueUtilityClass;
import ch.zhaw.it.pm3.nutritionmanager.controller.UtilityController;
import ch.zhaw.it.pm3.nutritionmanager.controller.command.CommandInvoker;
import ch.zhaw.it.pm3.nutritionmanager.controller.command.NavigateToMainViewCommand;
import ch.zhaw.it.pm3.nutritionmanager.dao.ProfileDao;
import ch.zhaw.it.pm3.nutritionmanager.dto.ProfileDto;
import ch.zhaw.it.pm3.nutritionmanager.dto.ProfileMapper;
import ch.zhaw.it.pm3.nutritionmanager.model.Activity;
import ch.zhaw.it.pm3.nutritionmanager.model.Gender;
import ch.zhaw.it.pm3.nutritionmanager.model.NutritionManager;
import ch.zhaw.it.pm3.nutritionmanager.model.Profile;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;

/**
 * Controller for setting up user profiles.
 */
public class ProfileController extends UtilityController implements ProfileControllerInterface {
    private static final Logger logger = Logger.getLogger(ProfileController.class.getName());

    @FXML
    private TextField nameField;
    @FXML
    private TextField ageField;
    @FXML
    private TextField weightField;
    @FXML
    private TextField heightField;
    @FXML
    private TextField apiKeyField;
    @FXML
    private Label infoLabel;
    @FXML
    private HBox activityRadioContainer;
    @FXML
    private FlowPane allergenContainer;
    @FXML
    private FlowPane dietaryPreferenceContainer;
    @FXML
    private HBox genderOptionsContainer;
    private final ToggleGroup genderToggleGroup;
    private final ToggleGroup dietaryPreferenceToggleGroup;
    private final ToggleGroup activityToggleGroup;
    private final NutritionManager nutMan = NutritionManager.getInstance();
    private Profile profile;
    private ProfileInputExtractor extractor;

    /**
     * Creates a new ProfileController and initializes all toggle groups
     * used for activity, gender, and dietary preferences.
     */
    public ProfileController() {
        activityToggleGroup = new ToggleGroup();
        genderToggleGroup = new ToggleGroup();
        dietaryPreferenceToggleGroup = new ToggleGroup();
    }

    /**
     * Initializes the controller by loading the current profile,
     * configuring toggle groups, setting up UI bindings, and populating
     * the view if a profile already exists.
     */
    @FXML
    public void initialize() {
        this.profile = nutMan.getProfile();

        ProfileToggleHandler toggleHandler = new ProfileToggleHandler();
        ProfileInitializer initializer = new ProfileInitializer(toggleHandler);
        ProfileUIBinder uiBinder = new ProfileUIBinder();
        this.extractor = new ProfileInputExtractor();

        initializer.initialize(this);

        if (this.profile != null) {
            uiBinder.bind(this, this.profile);
        }
    }

    /**
     * Returns the name input field from the view.
     *
     * @return the name TextField
     */
    @Override
    public TextField getNameField() {
        return nameField;
    }

    /**
     * Returns the age input field from the view.
     *
     * @return the age TextField
     */
    @Override
    public TextField getAgeField() {
        return ageField;
    }


    /**
     * Returns the weight input field from the view.
     *
     * @return the weight TextField
     */
    @Override
    public TextField getWeightField() {
        return weightField;
    }

    /**
     * Returns the height input field from the view.
     *
     * @return the height TextField
     */
    @Override
    public TextField getHeightField() {
        return heightField;
    }


    /**
     * Returns the API key input field from the view.
     *
     * @return the api key TextField
     */
    @Override
    public TextField getApiKeyField() {
        return apiKeyField;
    }

    /**
     * Returns the information label used to show messages.
     *
     * @return the info Label
     */
    @Override
    public Label getInfoLabel() {
        return infoLabel;
    }

    /**
     * Returns the container that holds the activity radio options.
     *
     * @return the activity HBox container
     */
    @Override
    public HBox getActivityRadioContainer() {
        return activityRadioContainer;
    }

    /**
     * Returns the container that holds allergen frames.
     *
     * @return the allergen FlowPane container
     */
    @Override
    public FlowPane getAllergenContainer() {
        return allergenContainer;
    }

    /**
     * Returns the container that holds dietary preference frames.
     *
     * @return the dietary preference FlowPane container
     */
    @Override
    public FlowPane getDietaryPreferenceContainer() {
        return dietaryPreferenceContainer;
    }

    /**
     * Returns the container used for gender option radio buttons.
     *
     * @return the gender options HBox container
     */
    @Override
    public HBox getGenderOptionsContainer() {
        return genderOptionsContainer;
    }

    /**
     * Returns the toggle group used for gender selection.
     *
     * @return the gender ToggleGroup
     */
    @Override
    public ToggleGroup getGenderToggleGroup() {
        return genderToggleGroup;
    }

    /**
     * Returns the toggle group used for activity selection.
     *
     * @return the activity ToggleGroup
     */
    @Override
    public ToggleGroup getActivityToggleGroup() {
        return activityToggleGroup;
    }

    /**
     * Returns the toggle group used for dietary preference selection.
     *
     * @return the dietary preference ToggleGroup
     */
    @Override
    public ToggleGroup getDietaryPreferenceToggleGroup() {
        return dietaryPreferenceToggleGroup;
    }

    /**
     * Returns the current profile model instance.
     *
     * @return the Profile or null if none is set
     */
    @Override
    public Profile getProfile() {
        return profile;
    }

    /**
     * Returns the logger instance.
     *
     * @return the logger
     */
    public Logger getLogger() {
        return logger;
    }

    @FXML
    private void navigateToMainView(ActionEvent event) throws IllegalStateException {
        NavigateToMainViewCommand command = new NavigateToMainViewCommand(this);
        CommandInvoker.execute(command);
    }

    /**
     * Handler for profile updates using the template method pattern.
     */
    public class ProfileUpdateHandler extends ProfileUpdateTemplate {

        /**
         * Validates that an activity has been selected.
         *
         * @param view the profile controller view
         * @return the selected Activity or null if none is selected
         */
        @Override
        protected Activity validateActivity(ProfileControllerInterface view) {
            Activity activity = extractor.getSelectedActivity(view);
            if (activity == null) {
                observeProfileError(view, DialogueUtilityClass.ERROR_ACTIVITY_NOT_SELECTED);
                throw new IllegalArgumentException(DialogueUtilityClass.ERROR_ACTIVITY_NOT_SELECTED);
            }
            return activity;
        }

        /**
         * Validates that a gender has been selected.
         *
         * @param view the profile controller view
         * @return the selected Gender or null if none is selected
         */
        @Override
        protected Gender validateGender(ProfileControllerInterface view) {
            Gender gender = extractor.getSelectedGender(view);
            if (gender == null) {
                observeProfileError(view, DialogueUtilityClass.ERROR_GENDER_NOT_SELECTED);
                throw new IllegalArgumentException(DialogueUtilityClass.ERROR_GENDER_NOT_SELECTED);
            }
            return gender;
        }

        /**
         * Updates the profile model with data extracted from the view.
         *
         * @param view the profile controller view
         * @throws IllegalArgumentException if input data is invalid
         */
        @Override
        protected void updateProfileWithData(ProfileControllerInterface view) throws IllegalArgumentException {
            ProfileDto dto = extractor.extractProfile(view);
            if (profile == null) {
                profile = ProfileMapper.fromDto(dto);
            } else {
                ProfileMapper.updateProfileFromDto(profile, dto);
            }
        }

        /**
         * Saves the profile using the ProfileDao.
         *
         * @param view the profile controller view
         * @throws IOException if saving fails
         */
        @Override
        protected void saveProfile(ProfileControllerInterface view) throws IOException {
            Profile profile = view.getProfile();
            ProfileDao profileDao = new ProfileDao();
            profileDao.save(profile);
        }

        /**
         * Controls the profile info label to show success message with daily calorie needs.
         *
         * @param view the profile controller view
         */
        @Override
        protected void controlProfileInfoLabel(ProfileControllerInterface view) {
            Profile profile = view.getProfile();
            double needs = profile.calculateDailyCalorieNeeds();
            String message = DialogueUtilityClass.SUCCESS_PROFILE_SAVED + Math.round(needs) + " kcal";
            showSuccessMessage(view, message);
        }

        /**
         * Handles errors that occur during profile saving.
         *
         * @param view the profile controller view
         * @param e the exception that occurred
         */
        @Override
        protected void handleSaveErrors(ProfileControllerInterface view, Exception e) {
            String message = e.getMessage();
            
            if (e instanceof IllegalArgumentException) {
                logger.log(Level.WARNING, "Invalid input provided: {0}", message);
                observeProfileError(view, message);
            } else {
                logger.log(Level.SEVERE, "Failed to save profile: {0}", message);
                observeProfileError(view, DialogueUtilityClass.ERROR_PROFILE_SAVE + (message != null ? message : ""));
            }
        }
    }
}