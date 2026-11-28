package ulb.models.exceptions.invalidfields;

import ulb.models.ModelConstants;

/**
 * This class represents an exception that is thrown when an invalid muscle selection is encountered in a form.
 * It extends the Exception class, thereby inheriting its methods.
 */
public class InvalidMuscleSelectionException extends InvalidFieldException {

    /**
     * Constructs an InvalidMuscleSelectionException.
     * The constructor calls the superclass constructor with a default message.
     */
    public InvalidMuscleSelectionException() {
        super(ModelConstants.INVALID_MUSCLE_SELECTION_EXCEPTION_DEFAULT_MESSAGE);
    }

}