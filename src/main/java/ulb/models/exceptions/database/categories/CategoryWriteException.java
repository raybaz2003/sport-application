package ulb.models.exceptions.database.categories;

import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * This exception is thrown when an error occurs while writing a category to the database.
 */
public class CategoryWriteException extends DatabaseAccessException {

    /**
     * Constructs a CategoryWriteException with a message and an exception.
     *
     * @param message The message of the exception.
     * @param e       The exception that caused this exception.
     */
    public CategoryWriteException(String message, Exception e) {
        super(message, e);
    }
}
