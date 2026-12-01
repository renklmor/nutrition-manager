package ch.zhaw.it.pm3.nutritionmanager.exception;

import java.util.Objects;

/**
 * Exception thrown when a requested ingredient cannot be found.
 * This exception is typically used to indicate that an ingredient
 * with a specified identifier or name does not exist in the system.
 */
public class IngredientNotFoundException extends RuntimeException {

    /**
     * Constructs a new IngredientNotFoundException with the specified detail message.
     * Null and empty messages are not allowed.
     *
     * @param message the detail message
     */
    public IngredientNotFoundException(String message) {
        super(message);
        Objects.requireNonNull(message, "Message must not be null");
        if (message.isEmpty()) {
            throw new IllegalArgumentException("Message must not be empty");
        }
    }

}
