package ulb.models.exceptions.database.muscles;

import ulb.models.exceptions.database.DatabaseAccessException;

public class MusclesWriteException extends DatabaseAccessException {

    /**
     * Constructs a MusclesWriteException with a message and an exception.
     *
     * @param message The message of the exception.
     * @param e       The exception that caused this exception.
     */
    public MusclesWriteException(String message, Exception e) {
        super(message, e);
    }
}
