package ulb.models.exceptions.invalidfields;

import ulb.models.ModelConstants;

/**
 * The InvalidDescriptionException class extends the Exception class.
 * This exception is thrown when a form's description is invalid.
 */
public class InvalidDescriptionException extends InvalidFieldException {

    /**
     * Constructs an InvalidDescriptionException.
     * The constructor calls the superclass constructor with a default message.
     */
    public InvalidDescriptionException() {
        super(ModelConstants.INVALID_DESCRIPTION_EXCEPTION_DEFAULT_MESSAGE);
    }

}