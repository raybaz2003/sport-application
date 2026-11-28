package ulb.models.exceptions;

import org.junit.jupiter.api.Test;
import ulb.models.ModelConstants;
import ulb.models.exceptions.invalidfields.InvalidExerciseSelectionException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * This class contains tests for the InvalidExerciseSelectionException class.
 */
class InvalidExerciseSelectionExceptionTest {

    /**
     * This test checks if the exception is thrown with the default message.
     */
    @Test
    void throwsExceptionWithDefaultMessage() {
        Exception exception = assertThrows(InvalidExerciseSelectionException.class, () -> {
            throw new InvalidExerciseSelectionException();
        });

        String expectedMessage = ModelConstants.INVALID_EXERCISE_SELECTION_EXCEPTION_DEFAULT_MESSAGE;
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }
}
