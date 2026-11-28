package ulb.models.exceptions;

import org.junit.jupiter.api.Test;
import ulb.models.exceptions.database.muscles.MusclesReadException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MusclesReadExceptionTest {

    @Test
    void throwsMuscleReadExceptionWithProvidedMessageAndException() {
        String message = "Custom message";
        Exception exception = assertThrows(MusclesReadException.class, () -> {
            throw new MusclesReadException(message, new Exception());
        });

        String actualMessage = exception.getMessage();

        assertEquals(message, actualMessage);
    }
}
