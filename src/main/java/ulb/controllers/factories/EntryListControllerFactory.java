package ulb.controllers.factories;

import javafx.fxml.FXMLLoader;
import ulb.controllers.core.Controller;
import ulb.controllers.specific.EntryListController;
import ulb.controllers.MainController;
import ulb.models.exceptions.database.DatabaseAccessException;


/**
 * This class is responsible for creating an EntryListController.
 * It is used in the MainController to encapsulate the process of controller creation.
 */
public class EntryListControllerFactory implements ControllerFactory {

    /**
     * Creates an EntryListController with the given FXMLLoader, MainController, and NameLabel.
     *
     * @param fxmlLoader     The FXMLLoader object used to load the FXML file.
     * @param mainController The MainController object.
     * @return The created EntryListController.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    @Override
    public Controller create(FXMLLoader fxmlLoader, MainController mainController) throws DatabaseAccessException {
        return new EntryListController(fxmlLoader.getController(), mainController);
    }
}
