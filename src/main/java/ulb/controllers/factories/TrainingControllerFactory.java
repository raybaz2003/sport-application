package ulb.controllers.factories;

import javafx.fxml.FXMLLoader;
import ulb.controllers.core.Controller;
import ulb.controllers.MainController;
import ulb.controllers.specific.TrainingController;
import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * This class is responsible for creating a TrainingController.
 * It is used in the MainController to encapsulate the process of controller creation.
 */
public class TrainingControllerFactory implements ControllerFactory {

    /**
     * Creates a TrainingController with the given FXMLLoader, MainController, and NameLabel.
     *
     * @param fxmlLoader     The FXMLLoader object used to load the FXML file.
     * @param mainController The MainController object.
     * @return The created TrainingController.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    @Override
    public Controller create(FXMLLoader fxmlLoader, MainController mainController) throws DatabaseAccessException {
        return new TrainingController(fxmlLoader.getController(), mainController);
    }
}
