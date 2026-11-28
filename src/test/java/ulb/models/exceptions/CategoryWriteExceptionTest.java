package ulb.models.exceptions;

import org.junit.jupiter.api.Test;
import ulb.models.exceptions.database.categories.CategoryWriteException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CategoryWriteExceptionTest {

    @Test
    void throwsCategoryWriteExceptionWithProvidedMessageAndException() {
        String message = "Custom message";
        Exception exception = assertThrows(CategoryWriteException.class, () -> {
            throw new CategoryWriteException(message, new Exception());
        });

        String actualMessage = exception.getMessage();

        assertEquals(message, actualMessage);
    }
}
