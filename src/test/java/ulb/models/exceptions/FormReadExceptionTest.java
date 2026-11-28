package ulb.models.exceptions;

import org.junit.jupiter.api.Test;
import ulb.models.exceptions.database.forms.FormReadException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FormReadExceptionTest {

    @Test
    void throwsFormReadExceptionWithProvidedMessageAndException() {
        String message = "Custom message";
        Exception exception = assertThrows(FormReadException.class, () -> {
            throw new FormReadException(message, new Exception());
        });

        String actualMessage = exception.getMessage();

        assertEquals(message, actualMessage);
    }
}
