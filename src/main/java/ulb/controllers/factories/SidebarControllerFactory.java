package ulb.controllers.factories;

import javafx.fxml.FXMLLoader;
import ulb.controllers.core.Controller;
import ulb.controllers.MainController;
import ulb.controllers.specific.SidebarController;

/**
 * This class is responsible for creating a SidebarController.
 * It is used in the MainController to encapsulate the process of controller creation.
 */
public class SidebarControllerFactory implements ControllerFactory {

    /**
     * Creates a SidebarController with the given FXMLLoader, MainController, and NameLabel.
     *
     * @param fxmlLoader     The FXMLLoader object used to load the FXML file.
     * @param mainController The MainController object.
     * @return The created SidebarController.
     */
    @Override
    public Controller create(FXMLLoader fxmlLoader, MainController mainController) {
        return new SidebarController(fxmlLoader.getController(), mainController);
    }
}
