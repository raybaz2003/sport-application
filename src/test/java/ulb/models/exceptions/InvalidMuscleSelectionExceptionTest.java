package ulb.models.exceptions;
import org.junit.jupiter.api.Test;
import ulb.models.ModelConstants;
import ulb.models.exceptions.invalidfields.InvalidMuscleSelectionException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * This class contains tests for the InvalidMuscleSelectionException class.
 */
class InvalidMuscleSelectionExceptionTest {

        /**
        * This test checks if the exception is thrown with the default message.
        */
        @Test
        void throwsExceptionWithDefaultMessage() {
            Exception exception = assertThrows(InvalidMuscleSelectionException.class, () -> {
                throw new InvalidMuscleSelectionException();
            });

            String expectedMessage = ModelConstants.INVALID_MUSCLE_SELECTION_EXCEPTION_DEFAULT_MESSAGE;
            String actualMessage = exception.getMessage();

            assertEquals(expectedMessage, actualMessage);
        }
}
