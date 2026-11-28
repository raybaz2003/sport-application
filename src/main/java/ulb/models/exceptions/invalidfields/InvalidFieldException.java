package ulb.models.exceptions.invalidfields;


public abstract class InvalidFieldException extends Exception {

    /**
     * Constructs a new InvalidFieldException with the specified detail message.
     *
     * @param message the detail message.
     */
    protected InvalidFieldException(String message) {
        super(message);
    }
}
