package ch.zhaw.it.pm3.nutritionmanager.controller;

import java.util.List;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

import ch.zhaw.it.pm3.nutritionmanager.model.Constituent;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * Abstract base class for FXML controllers providing common utility methods.
 */
public class UtilityController {
    private static final Logger logger = Logger.getLogger(UtilityController.class.getName());
    protected static final String SELECTED = "selected";

    /**
     * Populates a given container with custom frames based on the provided list of elements.
     * Each frame is created using the provided frame factory function.
     * The created frames are added to the container and returned as a list.
     *
     * @param <E>          the type of elements in the list
     * @param <T>          the type of Node to create (frame type)
     * @param pane         the container to populate with frames
     * @param list         the list of elements to create frames for
     * @param frameFactory the function that creates a frame for each element
     */
    public static <E, T extends Node> void populateContainerWithCustomFrames(
        Pane pane, 
        List<E> list, 
        Function<E, T> frameFactory) {

        for (E element : list) {
            try {
                T frame = frameFactory.apply(element);
                if (frame != null) {
                    pane.getChildren().add(frame);
                } else {
                    logger.log(Level.WARNING, "Frame factory returned null for element: {0}", element);
                }
            } catch (IllegalArgumentException e) {
                logger.log(
                    Level.SEVERE,
                    "Invalid argument when creating frame for element: {0}",
                    List.of(element, e));
            } catch (ClassCastException e) {
                logger.log(
                    Level.SEVERE,
                    "Type casting error when creating frame for element: {0}",
                    List.of(element, e));
            } catch (RuntimeException e) {
                logger.log(
                    Level.SEVERE,
                    "Runtime error when creating frame for element: {0}",
                    List.of(element, e));
            }
        }
    }

    /**
     * Creates a visual representation of an constituent as a VBox frame.
     * The frame includes an emoji and a label representing the constituent.
     * Optionally, the frame can be made selectable by clicking on it.
     *
     * @param constituent   The constituent to be represented in the frame.
     * @param selectable Determines if the frame should be selectable.
     * @return A VBox containing the visual representation of the constituent.
     */
    public static VBox createConstituentFrame(Constituent constituent, boolean selectable) {
        VBox frame = new VBox();
        frame.getStyleClass().add("constituent-frame");
        
        Label emojiLabel = new Label(constituent.getEmoji());
        emojiLabel.getStyleClass().add("constituent-emoji");
        emojiLabel.setStyle("-fx-font-size: 28px; -fx-text-fill: " + constituent.getIconColor() + ";");
        
        Label textLabel = new Label(constituent.toString());
        textLabel.getStyleClass().add("constituent-label");
        
        frame.getChildren().addAll(emojiLabel, textLabel);
        if (selectable) {
            frame.setOnMouseClicked(event -> toggleAllergenSelection(frame));
        }
        
        return frame;
    }

    /**
     * Toggles the selection state of an constituent frame.
     *
     * @param frame the constituent frame
     */
    private static void toggleAllergenSelection(VBox frame) {
        if (frame.getStyleClass().contains(SELECTED)) {
            frame.getStyleClass().remove(SELECTED);
        } else {
            frame.getStyleClass().add(SELECTED);
        }
    }
}