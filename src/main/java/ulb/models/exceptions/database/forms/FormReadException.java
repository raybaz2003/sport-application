package ulb.models.exceptions.database.forms;

import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * This exception is thrown when an error occurs while reading a form from the database.
 */
public class FormReadException extends DatabaseAccessException {

    /**
     * Constructs a FormReadException with a message and an exception.
     *
     * @param message The message of the exception.
     * @param e       The exception that caused this exception.
     */
    public FormReadException(String message, Exception e) {
        super(message, e);
    }
}
