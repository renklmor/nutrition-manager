package ch.zhaw.it.pm3.nutritionmanager.view.components;

import javafx.scene.control.Button;

/**
 * A custom close button that extends JavaFX Button with a close symbol (✕).
 * Provides functionality to close the window or execute a custom close action.
 */
public class CloseButton extends Button {
    
    /**
     * Creates a new close button with an "✕" symbol and default styling.
     * Sets up the action handler to fire a close event when clicked.
     */
    public CloseButton() {
        super("✕");
        getStyleClass().add("close-button");
        setOnAction(e -> fireCloseEvent());
    }
    
    /**
     * Creates a CloseButton with a custom close action.
     *
     * @param onCloseAction the action to execute when the button is clicked
     */
    public CloseButton(Runnable onCloseAction) {
        this();
        setOnAction(e -> onCloseAction.run());
    }
    
    private void fireCloseEvent() {
        if (getScene() != null && getScene().getWindow() != null) {
            getScene().getWindow().hide();
        }
    }
}