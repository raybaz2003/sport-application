package ulb.models.exceptions.database.categories;

import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * This exception is thrown when an error occurs while reading variants from the database.
 */
public class VariantsReadException extends DatabaseAccessException {

    /**
     * Constructs a VariantsReadException with a message.
     *
     * @param message The message of the exception.
     */
    public VariantsReadException(String message) {
        super(message);
    }

    /**
     * Constructs a VariantsReadException with a message and an exception.
     *
     * @param message The message of the exception.
     * @param e       The exception that caused this exception.
     */
    public VariantsReadException(String message, Exception e) {
        super(message, e);
    }
}
