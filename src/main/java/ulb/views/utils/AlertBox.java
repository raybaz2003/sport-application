package ulb.views.utils;

import javafx.scene.control.Alert;
import ulb.views.ViewConstants;

/**
 * The AlertBox class provides a way to display error messages to the user.
 * It is used in the context of an exception being thrown, where the exception's details are displayed in an alert box.
 */
public class AlertBox {

    /**
     * Constructs an AlertBox with the details of the given exception.
     *
     * @param exception The exception whose details are to be displayed.
     * @param alertType The type of alert to be displayed.
     */
    public AlertBox(Exception exception, Alert.AlertType alertType) {
        Alert alert = new Alert(alertType);
        String title = alertType.toString().substring(0, 1).toUpperCase() + alertType.toString().substring(1).toLowerCase();
        alert.setTitle(title);
        String header = exception.getClass().getSimpleName();
        if (exception.getCause() != null) {
            header += String.format(ViewConstants.ALERT_BOX_HEADER_CAUSE_TEXT_FORMAT, exception.getCause().getClass().getSimpleName());
            header += " : " + exception.getCause().getMessage();
        }
        alert.setHeaderText(header);
        alert.setContentText(exception.getMessage());
        alert.showAndWait();
    }
}
