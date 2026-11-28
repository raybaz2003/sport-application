package ulb.models.exceptions;

import org.junit.jupiter.api.Test;
import ulb.models.ModelConstants;
import ulb.models.exceptions.invalidfields.InvalidExerciseTypeException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * This class contains tests for the InvalidExerciseTypeException class.
 */
class InvalidExerciseTypeExceptionTest {

    /**
     * This test checks if the exception is thrown with the default message.
     */
    @Test
    void throwsExceptionWithDefaultMessage() {
        Exception exception = assertThrows(InvalidExerciseTypeException.class, () -> {
            throw new InvalidExerciseTypeException();
        });

        String expectedMessage = ModelConstants.INVALID_EXERCISE_TYPE_EXCEPTION_DEFAULT_MESSAGE;
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }
}
