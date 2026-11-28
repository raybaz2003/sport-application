package ulb.controllers.factories;


import javafx.fxml.FXMLLoader;
import ulb.controllers.core.Controller;
import ulb.controllers.MainController;
import ulb.models.exceptions.database.DatabaseAccessException;

/**
 * This class is responsible for creating various controllers.
 * It is used in the MainController to encapsulate the process of controller creation.
 */
public interface ControllerFactory {

    /**
     * Creates a controller with the given FXMLLoader, MainController, and NameLabel.
     * This is an implementation of the Factory Method pattern.
     *
     * @param fxmlLoader     The FXMLLoader object used to load the FXML file.
     * @param mainController The MainController object.
     * @return The created controller.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    Controller create(FXMLLoader fxmlLoader, MainController mainController) throws DatabaseAccessException;
}