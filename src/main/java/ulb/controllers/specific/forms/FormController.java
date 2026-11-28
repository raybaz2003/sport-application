package ulb.controllers.specific.forms;

import ulb.AppLogger;
import ulb.controllers.core.Controller;
import ulb.controllers.core.ControllerListener;
import ulb.models.FxmlName;
import ulb.models.ModelConstants;
import ulb.models.forms.common.ValidationResult;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.exceptions.invalidfields.InvalidFieldException;
import ulb.views.forms.FormListener;
import ulb.views.forms.FormViewController;


public abstract class FormController extends Controller implements FormListener {

    protected FormViewController viewController;
    private final FxmlName previewScope;

    /**
     * Default constructor for the FormControllers
     *
     * @param mainController The main controller that will be used to communicate with the other controllers.
     */
    protected FormController(ControllerListener mainController, FormViewController viewController, FxmlName previewScope) {
        super(mainController);
        this.viewController = viewController;
        this.previewScope = previewScope;
    }


    /**
     * Submits the form by validating it and saving it to the database.
     */
    @Override
    public void submitForm() {
        try {
            ValidationResult result = createAndValidateForm();
            if (result.isValid()) {
                refreshUserInterface(result.getValidatedFormID());
            } else {
                sendExceptionsToView(result);
            }
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
            viewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            viewController.showAlert(e);
        }
    }

    /**
     * Creates and validates the form.
     *
     * @return The result of the validation.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    protected abstract ValidationResult createAndValidateForm() throws DatabaseAccessException;

    /**
     * Sends the exceptions to the view.
     *
     * @param result The validation result.
     */
    private void sendExceptionsToView(ValidationResult result) {
        String errorMessage = "Formulaire invalide: ";
        int i = 1;

        for (InvalidFieldException e : result.getExceptions()) {
            errorMessage = errorMessage.concat("(" + i + ") " + e.getMessage() + " ");
            viewController.highlightInvalidFields(e);
            i++;
        }

        viewController.showInvalidFieldsMessage(errorMessage);
    }

    /**
     * Refreshes the user interface after a form has been validated and saved to the database.
     *
     * @param validatedFormID The ID of the validated form.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private void refreshUserInterface(String validatedFormID) throws DatabaseAccessException {
        mainController.updateEntryList();
        changeView(previewScope, viewController.getRootPane(), viewController);
        mainController.launchFormInPreviewMode(validatedFormID);
        String formType = previewScope == FxmlName.EXERCISE_FORM ? "d'exercice" : "de programme";
        AppLogger.info(String.format("Formulaire %s validé et enregistré.", formType));
    }
}
