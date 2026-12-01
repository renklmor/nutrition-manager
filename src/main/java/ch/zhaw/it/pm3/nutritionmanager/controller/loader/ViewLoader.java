package ch.zhaw.it.pm3.nutritionmanager.controller.loader;

import java.util.Objects;

/**
 * Enum representing different view loaders in the chess application.
 * Each enum constant corresponds to a specific view loader.
 */
public enum ViewLoader {
    WELCOME(new WelcomeLoader()),
    MAIN(new MainLoader()),
    PROFILE(new ProfileLoader());

    private final ViewLoaderManager viewLoaderManager;

    /**
     * Constructor for the ViewLoader enum.
     */
    ViewLoader(ViewLoaderManager viewLoader) {
        this.viewLoaderManager = viewLoader;
    }

    /**
     * Returns the ViewLoaderManager associated with this enum constant.
     *
     * @return The ViewLoaderManager instance.
     * @throws NullPointerException if the ViewLoaderManager is not initialized.
     */
    public ViewLoaderManager getViewLoaderManager() {
        return Objects.requireNonNull(viewLoaderManager, "ViewLoader not initialized");
    }
}

