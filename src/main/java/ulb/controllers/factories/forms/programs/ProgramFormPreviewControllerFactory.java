package ulb.controllers.factories.forms.programs;

import javafx.fxml.FXMLLoader;
import ulb.controllers.core.Controller;
import ulb.controllers.MainController;
import ulb.controllers.specific.forms.programs.ProgramFormPreviewController;
import ulb.controllers.factories.ControllerFactory;
import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * This class is responsible for creating a ProgramFormPreviewController.
 * It is used in the MainController to encapsulate the process of controller creation.
 */
public class ProgramFormPreviewControllerFactory implements ControllerFactory {

    /**
     * Creates a ProgramFormPreviewController with the given FXMLLoader, MainController, and NameLabel.
     *
     * @param fxmlLoader     The FXMLLoader object used to load the FXML file.
     * @param mainController The MainController object.
     * @return The created ProgramFormPreviewController.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    @Override
    public Controller create(FXMLLoader fxmlLoader, MainController mainController) throws DatabaseAccessException {
        return new ProgramFormPreviewController(fxmlLoader.getController(), mainController);
    }
}
