package ch.zhaw.it.pm3.nutritionmanager.controller.loader;

/**
 * Loader for the welcome view.
 */
public class WelcomeLoader extends ViewLoaderManager {

    private static final String WELCOME_VIEW_PATH = "/ch/zhaw/it/pm3/nutritionmanager/WelcomeView.fxml";

    /**
     * Constructor for the WelcomeLoader class.
     */
    public WelcomeLoader() {
        super(WELCOME_VIEW_PATH);
    }
}

