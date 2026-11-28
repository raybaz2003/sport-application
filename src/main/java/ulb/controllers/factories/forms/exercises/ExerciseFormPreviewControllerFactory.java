package ulb.controllers.factories.forms.exercises;

import javafx.fxml.FXMLLoader;
import ulb.controllers.core.Controller;
import ulb.controllers.specific.forms.exercises.ExerciseFormPreviewController;
import ulb.controllers.MainController;
import ulb.controllers.factories.ControllerFactory;
import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * This class is responsible for creating an ExerciseFormPreviewController.
 * It is used in the MainController to encapsulate the process of controller creation.
 */
public class ExerciseFormPreviewControllerFactory implements ControllerFactory {

    /**
     * Creates an ExerciseFormPreviewController with the given FXMLLoader, MainController, and NameLabel.
     *
     * @param fxmlLoader     The FXMLLoader object used to load the FXML file.
     * @param mainController The MainController object.
     * @return The created ExerciseFormPreviewController.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    @Override
    public Controller create(FXMLLoader fxmlLoader, MainController mainController) throws DatabaseAccessException {
        return new ExerciseFormPreviewController(fxmlLoader.getController(), mainController);
    }
}
