package ulb.models.exceptions.database.forms;

import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * Represents the exception that is thrown when a form is not found.
 */
public class FormNotFoundException extends DatabaseAccessException {

    /**
     * Constructs a new FormNotFoundException with the specified detail message.
     *
     * @param message the detail message.
     */
    public FormNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructs a new FormNotFoundException with the specified detail message and exception.
     *
     * @param message the detail message.
     * @param e       the exception.
     */
    public FormNotFoundException(String message, Exception e) {
        super(message, e);
    }
}