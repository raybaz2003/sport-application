package ulb.models.exceptions.database;

/**
 * This class represents an exception that is thrown when an invalid file is encountered.
 * It extends the Exception class, thereby inheriting its methods.
 */
public class InvalidFileException extends DatabaseAccessException {

    /**
     * Constructs an InvalidFileException.
     * The constructor calls the superclass constructor with a specific message.
     *
     * @param message The specific file for the exception.
     */
    public InvalidFileException(String message) {
        super(message);
    }
}