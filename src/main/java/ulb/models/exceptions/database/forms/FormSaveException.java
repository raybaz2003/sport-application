package ulb.models.exceptions.database.forms;

import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * This exception is thrown when an error occurs while saving a form to the database.
 */
public class FormSaveException extends DatabaseAccessException {

    /**
     * Constructs a FormSaveException with a message.
     *
     * @param message The message of the exception.
     */
    public FormSaveException(String message) {
        super(message);
    }

    /**
     * Constructs a FormSaveException with a message and an exception.
     *
     * @param message The message of the exception.
     * @param e       The exception that caused this exception.
     */
    public FormSaveException(String message, Exception e) {
        super(message, e);
    }
}
