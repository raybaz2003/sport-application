package ulb.models.exceptions.database;

/**
 * This exception is thrown when an error occurs while accessing the database.
 */
public class DatabaseAccessException extends Exception {

    /**
     * Constructs a DatabaseAccessException with a message.
     *
     * @param message The message of the exception.
     */
    public DatabaseAccessException(String message) {
        super(message);
    }

    /**
     * Constructs a DatabaseAccessException with a message and an exception.
     *
     * @param message The message of the exception.
     * @param e       The exception that caused this exception.
     */
    public DatabaseAccessException(String message, Exception e) {
        super(message, e);
    }

}