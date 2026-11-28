package ulb.models.exceptions.invalidfields;


/**
 * This class represents an exception that is thrown when a form's name is invalid.
 * It extends the Exception class, thereby inheriting its methods.
 */
public class InvalidNameException extends InvalidFieldException {

    /**
     * Constructs an InvalidNameException.
     * The constructor calls the superclass constructor with a specific message.
     * 
     * @param message The specific message for the exception.
     */
    public InvalidNameException(String message) {
        super(message);
    }
}