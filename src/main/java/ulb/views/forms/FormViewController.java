package ulb.views.forms;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.layout.Pane;
import org.controlsfx.control.Rating;
import ulb.AppLogger;
import ulb.models.exceptions.invalidfields.InvalidFieldException;
import ulb.views.ViewConstants;
import ulb.views.utils.Alertable;

public abstract class FormViewController extends Alertable {

    @FXML
    protected Label errorFormLabel;
    @FXML
    protected TextField nameField;
    @FXML
    protected TextArea descriptionField;
    @FXML
    protected Rating difficultyRating;


    /**
     * Returns the root pane of the view controller.
     *
     * @return The root pane of the view controller.
     */
    public abstract Pane getRootPane();

    /**
     * Returns the text field associated with the given exception.
     *
     * @param exception The exception to get the text field for.
     * @return The text field associated with the given exception.
     */
    protected abstract TextInputControl getTextFieldAssociatedWithException(InvalidFieldException exception);

    /**
     * Shows an alert with the given exception when a field is invalid.
     *
     * @param exception The exception to show in the alert.
     */
    public void highlightInvalidFields(InvalidFieldException exception) {
        displayInvalidFieldAlert(getTextFieldAssociatedWithException(exception));
    }

    public void showInvalidFieldsMessage(String message) {
        errorFormLabel.setText(message);
        AppLogger.info("Fomulaire invalide");
    }

    /**
     * Shows an alert on the form when a field is invalid.
     *
     * @param textField The text field that is invalid.
     */
    private void displayInvalidFieldAlert(TextInputControl textField) {
        if (textField != null) {
            textField.setStyle(ViewConstants.BORDER_STYLE_ERROR);
        }
    }

    /**
     * Resets the state of the errors.
     */
    protected void resetErrorsStyle() {
        nameField.setStyle(ViewConstants.BORDER_STYLE_TRANSPARENT);
        descriptionField.setStyle(ViewConstants.BORDER_STYLE_TRANSPARENT);
        errorFormLabel.setText("");
    }
}
