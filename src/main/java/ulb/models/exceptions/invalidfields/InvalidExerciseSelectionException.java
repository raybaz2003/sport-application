package ulb.models.exceptions.invalidfields;

import ulb.models.ModelConstants;

/**
 * The InvalidExerciseSelectionException class extends the Exception class.
 * This exception is thrown when a program form's exercise selection is invalid.
 */
public class InvalidExerciseSelectionException extends InvalidFieldException {

    /**
     * Constructs an InvalidExerciseSelectionException.
     * The constructor calls the superclass constructor with a default message.
     */
    public InvalidExerciseSelectionException() {
        super(ModelConstants.INVALID_EXERCISE_SELECTION_EXCEPTION_DEFAULT_MESSAGE);
    }

}