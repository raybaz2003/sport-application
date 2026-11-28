package ulb.controllers.core;

import javafx.scene.layout.Pane;
import ulb.AppLogger;
import ulb.models.FxmlName;
import ulb.models.ModelConstants;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.exceptions.nullexceptions.NullRootException;
import ulb.views.utils.Alertable;

import java.io.IOException;

/**
 * Base class for all controllers.
 */
public abstract class Controller {

    protected final ControllerListener mainController;

    /**
     * Default constructor for the Controllers.
     *
     * @param mainController The main controller that will be used to communicate with the other controllers.
     */
    protected Controller(ControllerListener mainController) {
        this.mainController = mainController;
    }

    /**
     * Accepts a visitor. (Used for the visitor pattern)
     *
     * @param visitor The visitor to accept.
     */
    public void accept(ControllerVisitor visitor) {
        // Default implementation does nothing
        // Can't be abstract because not all controllers need to accept visitors
    }

    /**
     * Changes the current view to a new view.
     *
     * @param fxmlName  The name of the FXML file for the new view.
     * @param oldPane   The old pane to replace.
     * @param alertable The alertable object to show alerts in case of exceptions.
     */
    protected void changeView(FxmlName fxmlName, Pane oldPane, Alertable alertable) {
        try {
            mainController.changeView(fxmlName, oldPane);
        } catch (IOException e) {
            AppLogger.severe(ModelConstants.ERROR_LOADING_FXML_DEFAULT_MESSAGE, e);
            alertable.showAlert(e);
        } catch (NullRootException e) {
            AppLogger.severe(ModelConstants.NULL_ROOT_EXCEPTION_DEFAULT_MESSAGE, e);
            alertable.showAlert(e);
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.DATABASE_ACCESS_EXCEPTION_DEFAULT_MESSAGE, e);
            alertable.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            alertable.showAlert(e);
        }
    }
}
