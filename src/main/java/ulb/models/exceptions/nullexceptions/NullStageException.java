package ulb.models.exceptions.nullexceptions;

import ulb.models.ModelConstants;

/**
 * This class represents an exception that is thrown when a null stage is encountered.
 * It extends the Exception class, thereby inheriting its methods.
 */
public class NullStageException extends Exception {

    /**
     * Constructs a NullStageException.
     * The constructor calls the superclass constructor with a default message.
     */
    public NullStageException() {
        super(ModelConstants.NULL_STAGE_EXCEPTION_DEFAULT_MESSAGE);
    }
}