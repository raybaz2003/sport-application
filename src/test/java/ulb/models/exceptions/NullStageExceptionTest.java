package ulb.models.exceptions;
import org.junit.jupiter.api.Test;
import ulb.models.ModelConstants;
import ulb.models.exceptions.nullexceptions.NullStageException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * This class tests the NullStageException class.
 */
class NullStageExceptionTest {

    /**
     * This test checks if the NullRootException is thrown with the default message.
     */
    @Test
    void throwsNullRootExceptionWithDefaultMessage() {
        Exception exception = assertThrows(NullStageException.class, () -> {
            throw new NullStageException();
        });

        String expectedMessage = ModelConstants.NULL_STAGE_EXCEPTION_DEFAULT_MESSAGE;
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }
}
