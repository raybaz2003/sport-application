package ulb.models.exceptions.invalidfields;


/**
 * This class represents an exception that is thrown when a form's tag is invalid.
 * It extends the Exception class, thereby inheriting its methods.
 */
public class InvalidCategoryException extends InvalidFieldException {

    /**
     * Constructs an InvalidTagException.
     * The constructor calls the superclass constructor with a specific message.
     * 
     * @param message The specific message for the exception.
     */
    public InvalidCategoryException(String message) {
        super(message);
    }

}