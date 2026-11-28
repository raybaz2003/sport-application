package ulb.models.exceptions;

import org.junit.jupiter.api.Test;
import ulb.models.exceptions.invalidfields.InvalidCategoryException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * This class tests the InvalidTagException class.
 */
class InvalidCategoryExceptionTest {
    @Test
    void throwsInvalidTagExceptionWithDefaultMessage() {
        String message = "Custom message";
        Exception exception = assertThrows(InvalidCategoryException.class, () -> {
            throw new InvalidCategoryException(message);
        });

        String actualMessage = exception.getMessage();

        assertEquals(message, actualMessage);
    }
}
