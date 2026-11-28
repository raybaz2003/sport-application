package ulb.models.exceptions;

import org.junit.jupiter.api.Test;
import ulb.models.ModelConstants;
import ulb.models.exceptions.database.InvalidFileException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * This class contains tests for the InvalidFileException class.
 */
class InvalidFileExceptionTest {

    /**
     * This test checks if the exception is thrown with the default message.
     */
    @Test
    void throwsExceptionWithDefaultMessage() {
        String filename = "file.txt";
        Exception exception = assertThrows(InvalidFileException.class, () -> {
            throw new InvalidFileException(String.format(ModelConstants.INVALID_FILE_EXCEPTION_MESSAGE_FORMAT, filename));
        });

        String expectedMessage = String.format(ModelConstants.INVALID_FILE_EXCEPTION_MESSAGE_FORMAT, filename);
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }
}
