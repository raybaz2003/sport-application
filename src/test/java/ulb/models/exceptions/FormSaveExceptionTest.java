package ulb.models.exceptions;

import org.junit.jupiter.api.Test;
import ulb.models.exceptions.database.forms.FormSaveException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FormSaveExceptionTest {

    @Test
    void throwsFormSaveExceptionWithProvidedMessageAndException() {
        String message = "Custom message";
        Exception exception = assertThrows(FormSaveException.class, () -> {
            throw new FormSaveException(message, new Exception());
        });

        String actualMessage = exception.getMessage();

        assertEquals(message, actualMessage);
    }

    @Test
    void throwsFormSaveExceptionWithProvidedMessage() {
        String message = "Custom message";
        Exception exception = assertThrows(FormSaveException.class, () -> {
            throw new FormSaveException(message);
        });

        String actualMessage = exception.getMessage();

        assertEquals(message, actualMessage);
    }
}
