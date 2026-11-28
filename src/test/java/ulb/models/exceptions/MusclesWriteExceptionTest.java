package ulb.models.exceptions;

import org.junit.jupiter.api.Test;
import ulb.models.exceptions.database.muscles.MusclesWriteException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MusclesWriteExceptionTest {

    @Test
    void throwsMuscleWriteExceptionWithProvidedMessageAndException() {
        String message = "Custom message";
        Exception exception = assertThrows(MusclesWriteException.class, () -> {
            throw new MusclesWriteException(message, new Exception());
        });

        String actualMessage = exception.getMessage();

        assertEquals(message, actualMessage);
    }
}
