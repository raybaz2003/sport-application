package ulb.models.exceptions.database.muscles;

import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * This exception is thrown when an error occurs while reading muscles from the database.
 */
public class MusclesReadException extends DatabaseAccessException {

    /**
     * Constructs a MusclesReadException with a message and an exception.
     *
     * @param message The message of the exception.
     * @param e       The exception that caused this exception.
     */
    public MusclesReadException(String message, Exception e) {
        super(message, e);
    }
}
