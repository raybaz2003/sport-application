package ulb.models.exceptions.invalidfields;

import ulb.models.ModelConstants;

/**
 * This class represents an exception that is thrown when an invalid exercise type is encountered.
 * It extends the Exception class, thereby inheriting its methods.
 */
public class InvalidExerciseTypeException extends InvalidFieldException {

    /**
     * Constructs an InvalidExerciseTypeException.
     * The constructor calls the superclass constructor with a default message.
     */
    public InvalidExerciseTypeException() {
        super(ModelConstants.INVALID_EXERCISE_TYPE_EXCEPTION_DEFAULT_MESSAGE);
    }

}