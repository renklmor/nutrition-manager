package ch.zhaw.it.pm3.nutritionmanager.exception;

import java.util.Objects;

/**
 * Thrown when an API key is not valid.
 * This unchecked exception indicates that the provided API key is invalid.
 * The constructor requires a non-null, non-empty detail message.
 *
 * @see RuntimeException
 */
public class ApiKeyNotValidException extends RuntimeException {
    
    /**
     * Constructs a new ApiKeyNotValidException with the specified detail message.
     * Null and empty messages are not allowed.
     *
     * @param message the detail message
     */
    public ApiKeyNotValidException(String message) {
        super(message);
        Objects.requireNonNull(message, "message must not be null");
        if (message.isEmpty()) {
            throw new IllegalArgumentException("message must not be empty");
        }
    }
}
