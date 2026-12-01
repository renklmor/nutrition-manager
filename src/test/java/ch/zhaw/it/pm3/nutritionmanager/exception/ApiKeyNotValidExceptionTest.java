package ch.zhaw.it.pm3.nutritionmanager.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@SuppressWarnings("ThrowableNotThrown")
class ApiKeyNotValidExceptionTest {
    @Test
    @DisplayName("Konstruktor - Exception wird korrekt mit Nachricht erzeugt")
    void testConstructorWithMessage() {
        String message = "API key is not valid";
        ApiKeyNotValidException exception = new ApiKeyNotValidException(message);

        assertEquals(message, exception.getMessage(), "Die Exception-Nachricht sollte korrekt sein");
    }

    @Test
    @DisplayName("Konstruktor - null als Nachricht führt zu NullPointerException beim erstellen der Exception")
    void testConstructorWithNullMessage() {
        assertThrows(NullPointerException.class, () -> new ApiKeyNotValidException(null),
                "Es sollte eine NullPointerException geworfen werden, wenn null als Nachricht übergeben wird");
    }

    @Test
    @DisplayName("Konstruktor - leere Nachricht führt zu IllegalArgumentException beim erstellen der Exception")
    void testConstructorWithEmptyMessage() {
        assertThrows(IllegalArgumentException.class, () -> new ApiKeyNotValidException(""),
                "Es sollte eine IllegalArgumentException geworfen werden, wenn eine leere Nachricht übergeben wird");
    }
}