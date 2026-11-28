package ulb.views.forms;

/**
 * The FormListener interface provides methods for validating form submission and loading new forms.
 * It is used in the context of a form, where each form can be submitted and replaced with a new form.
 */
public interface FormListener {

    /**
     * Submits the form.
     *
     */
    void submitForm();
}