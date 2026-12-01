package ch.zhaw.it.pm3.nutritionmanager.exception;

import java.util.Objects;

/**
 * Exception thrown when an AI malfunction occurs.
 */
public class AIMalfunctionException extends RuntimeException {

    /**
     * Constructs a new AIMalfunctionException with the specified detail message.
     *
     * @param message the detail message
     */
    public AIMalfunctionException(String message) {
        super(message);
        Objects.requireNonNull(message, "Message must not be null");
        if (message.isEmpty()) {
            throw new IllegalArgumentException("Message must not be empty");
        }
    }

    /**
     * Constructs a new AIMalfunctionException with the specified detail message and cause.
     *
     * @param message the detail message
     * @param cause   the cause of the exception
     */
    public AIMalfunctionException(String message, Throwable cause) {
        super(message, cause);
        Objects.requireNonNull(message, "Message must not be null");
        if (message.isEmpty()) {
            throw new IllegalArgumentException("Message must not be empty");
        }
        Objects.requireNonNull(cause, "Cause must not be null");
    }
}
