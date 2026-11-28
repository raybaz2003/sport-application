package ulb.models.exceptions.nullexceptions;

import ulb.models.ModelConstants;

/**
 * This class represents an exception that is thrown when a null root is encountered.
 * It extends the Exception class, thereby inheriting its methods.
 */
public class NullRootException extends Exception {

    /**
     * Constructs a NullRootException.
     * The constructor calls the superclass constructor with a default message.
     */
    public NullRootException() {
        super(ModelConstants.NULL_ROOT_EXCEPTION_DEFAULT_MESSAGE);
    }
}