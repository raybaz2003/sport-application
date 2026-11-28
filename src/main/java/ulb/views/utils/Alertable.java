package ulb.views.utils;

import javafx.scene.control.Alert;

/**
 * The Alertable class provides a way to show alerts to the user.
 * It is used in the context of an exception being thrown, where the exception's details are displayed in an alert box.
 * This class is abstract and should be extended by classes that need to show alerts.
 */
public abstract class Alertable {

    /**
     * Shows an alert with the given exception.
     *
     * @param exception The exception to show in the alert.
     */
    public void showAlert(Exception exception) {
        new AlertBox(exception, Alert.AlertType.ERROR);
    }
}
