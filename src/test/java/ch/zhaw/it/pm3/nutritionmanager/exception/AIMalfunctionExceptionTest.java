package ch.zhaw.it.pm3.nutritionmanager.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@SuppressWarnings("ThrowableNotThrown")
class AIMalfunctionExceptionTest {

    private final Throwable cause = new RuntimeException("Root cause");
    private final String validMessage = "AI faulty";

    @Test
    @DisplayName("Konstruktor – Exception wird korrekt mit Nachricht erzeugt")
    void testConstructorWithMessage() {
        AIMalfunctionException exception = new AIMalfunctionException(validMessage);
        assertEquals(validMessage, exception.getMessage(), "Die Exception-Nachricht sollte korrekt sein");
    }

    @Test
    @DisplayName("Konstruktor – null als Nachricht führt zu NullPointerException beim erstellen der Exception")
    void testConstructorWithNullMessage() {
        assertThrows(NullPointerException.class, () -> new AIMalfunctionException(null),
                "Es sollte eine NullPointerException geworfen werden, wenn null als Nachricht übergeben wird");
    }

    @Test
    @DisplayName("Konstruktor – leere Nachricht führt zu IllegalArgumentException beim erstellen der Exception")
    void testConstructorWithEmptyMessage() {
        assertThrows(IllegalArgumentException.class, () -> new AIMalfunctionException(""),
                "Es sollte eine IllegalArgumentException geworfen werden, wenn eine leere Nachricht übergeben wird");
    }

    @Test
    @DisplayName("Konstruktor – Exception wird korrekt mit Nachricht und Ursache erzeugt")
    void testConstructorWithMessageAndCause() {
        AIMalfunctionException exception = new AIMalfunctionException(validMessage, cause);
        assertEquals(validMessage, exception.getMessage(), "Die Exception-Nachricht sollte korrekt sein");
        assertEquals(cause, exception.getCause(), "Die Ursache der Exception sollte korrekt sein");
    }

    @Test
    @DisplayName("Konstruktor – null als Ursache führt zu NullPointerException beim erstellen der Exception")
    void testConstructorWithEmptyMessageAndCause() {
        assertThrows(IllegalArgumentException.class, () -> new AIMalfunctionException("", cause),
                "Es sollte eine NullPointerException geworfen werden,"
                        + "wenn eine leere Nachricht und eine Ursache übergeben wird");
    }

    @Test
    @DisplayName("Konstruktor – null als Nachricht führt zu NullPointerException beim erstellen der Exception")
    void testConstructorWithNullMessageAndCause() {
        assertThrows(NullPointerException.class, () -> new AIMalfunctionException(null, null),
                "Es sollte eine NullPointerException geworfen werden,"
                        + "wenn null als Nachricht und eine Ursache übergeben wird");
    }

    @Test
    @DisplayName("Konstruktor - null als Ursache führt zu NullPointerException beim erstellen der Exception")
    void testConstructorWithValidMessageAndNullCause() {
        assertThrows(NullPointerException.class, () -> new AIMalfunctionException(validMessage, null),
                "Es sollte eine NullPointerException geworfen werden,"
                        + "wenn eine gültige Nachricht und null als Ursache übergeben wird");
    }
}