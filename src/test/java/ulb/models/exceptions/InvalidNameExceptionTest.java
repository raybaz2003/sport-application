package ulb.models.exceptions;
import org.junit.jupiter.api.Test;
import ulb.models.exceptions.invalidfields.InvalidNameException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * This class contains tests for the InvalidNameException class.
 */
class InvalidNameExceptionTest {

    /**
    * This test checks if the InvalidNameException is thrown with a custom message.
    */
    @Test
    void throwsInvalidNameExceptionWithCustomMessage() {
        String message = "Custom message";
        Exception exception = assertThrows(InvalidNameException.class, () -> {
            throw new InvalidNameException(message);
        });

        String actualMessage = exception.getMessage();

        assertEquals(message, actualMessage);
    }
}
