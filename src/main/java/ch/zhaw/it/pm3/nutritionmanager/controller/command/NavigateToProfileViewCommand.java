package ch.zhaw.it.pm3.nutritionmanager.controller.command;

import java.io.IOException;

import ch.zhaw.it.pm3.nutritionmanager.controller.loader.ViewLoader;

/**
 * Command to navigate to the profile view.
 */
public class NavigateToProfileViewCommand implements Command {
    
    /**
     * Creates a new NavigateToProfileViewCommand.
     */
    public NavigateToProfileViewCommand() {
    }

    /**
     * Executes the command to navigate to the profile view.
     * Switches to the profile view using the ViewLoader.
     *
     * @throws IllegalStateException if loading the profile view fails
     */
    @Override
    public void execute() {
        try {
            ViewLoader.PROFILE.getViewLoaderManager().switchToView();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load profile view", e);
        }
    }
}

