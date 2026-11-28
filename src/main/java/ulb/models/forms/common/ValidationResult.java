package ulb.models.forms.common;

import ulb.models.exceptions.invalidfields.InvalidFieldException;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {
    private final String validatedFormID;
    private final List<InvalidFieldException> exceptions;
    private boolean valid;

    /**
     * Constructor for ValidationResult. By default, the form is considered valid, and no exceptions are present.
     *
     * @param id The id of the form being validated.
     */
    public ValidationResult(String id) {
        this.validatedFormID = id;
        this.valid = true;
        this.exceptions = new ArrayList<>();
    }

    /**
     * Adds an exception to the list of exceptions. The form is considered invalid if an exception is added.
     *
     * @param exception The exception to add.
     */
    public void addException(InvalidFieldException exception) {
        this.valid = false;
        this.exceptions.add(exception);
    }

    /**
     * Returns whether the form is valid.
     *
     * @return true if the form is valid, false otherwise.
     */
    public boolean isValid() {
        return valid;
    }

    /**
     * Returns the id of the form being validated.
     *
     * @return the id of the form being validated.
     */
    public String getValidatedFormID() {
        return validatedFormID;
    }

    /**
     * Returns the list of exceptions.
     *
     * @return the list of exceptions.
     */
    public List<InvalidFieldException> getExceptions() {
        return exceptions;
    }
}
