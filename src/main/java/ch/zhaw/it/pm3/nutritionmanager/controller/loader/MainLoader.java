package ch.zhaw.it.pm3.nutritionmanager.controller.loader;

/**
 * Loader for the home menu view.
 */
public class MainLoader extends ViewLoaderManager {

    private static final String MAIN_VIEW_PATH = "/ch/zhaw/it/pm3/nutritionmanager/MainView.fxml";

    /**
     * Constructor for the MainLoader class.
     */
    public MainLoader() {
        super(MAIN_VIEW_PATH);
    }
}
