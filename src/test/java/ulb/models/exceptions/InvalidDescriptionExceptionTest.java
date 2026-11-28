package ulb.models.exceptions;

import org.junit.jupiter.api.Test;
import ulb.models.ModelConstants;
import ulb.models.exceptions.invalidfields.InvalidDescriptionException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * This class contains tests for the InvalidDescriptionException class.
 */
class InvalidDescriptionExceptionTest {

    /**
     * This test checks if the exception is thrown with the default message.
     */
    @Test
    void throwsExceptionWithDefaultMessage() {
        Exception exception = assertThrows(InvalidDescriptionException.class, () -> {
            throw new InvalidDescriptionException();
        });

        String expectedMessage = ModelConstants.INVALID_DESCRIPTION_EXCEPTION_DEFAULT_MESSAGE;
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

}