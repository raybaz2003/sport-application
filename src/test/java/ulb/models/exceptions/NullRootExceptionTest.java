package ulb.models.exceptions;
import org.junit.jupiter.api.Test;
import ulb.models.ModelConstants;
import ulb.models.exceptions.nullexceptions.NullRootException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NullRootExceptionTest {

    /**
     * This test checks if the NullRootException is thrown with the default message.
     */
    @Test
    void throwsNullRootExceptionWithDefaultMessage() {
        Exception exception = assertThrows(NullRootException.class, () -> {
            throw new NullRootException();
        });

        String expectedMessage = ModelConstants.NULL_ROOT_EXCEPTION_DEFAULT_MESSAGE;
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }
}
