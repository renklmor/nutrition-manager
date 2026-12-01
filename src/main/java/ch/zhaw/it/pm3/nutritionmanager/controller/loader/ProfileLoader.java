package ch.zhaw.it.pm3.nutritionmanager.controller.loader;

/**
 * Loader for the home menu view.
 */
public class ProfileLoader extends ViewLoaderManager {
    
    private static final String PROFILE_VIEW_PATH = "/ch/zhaw/it/pm3/nutritionmanager/ProfileView.fxml";

    /**
     * Constructor for the ProfileLoader class.
     */
    public ProfileLoader() {
        super(PROFILE_VIEW_PATH);
    }

}

