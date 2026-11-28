package ulb.models.exceptions.database.categories;

import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * This exception is thrown when an error occurs while reading a category from the database.
 */
public class CategoryReadException extends DatabaseAccessException {

    /**
     * Constructs a CategoryReadException with a message and an exception.
     *
     * @param message The exception message.
     * @param e       The exception that caused this exception.
     */
    public CategoryReadException(String message, Exception e) {
        super(message, e);
    }


}
