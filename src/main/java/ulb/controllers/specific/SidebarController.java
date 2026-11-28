package ulb.controllers.specific;

import javafx.scene.layout.Pane;
import ulb.controllers.core.Controller;
import ulb.controllers.core.ControllerListener;
import ulb.models.FxmlName;
import ulb.models.forms.common.NameLabel;
import ulb.views.specific.sidebar.SidebarListener;
import ulb.views.specific.sidebar.SidebarViewController;


/**
 * This class is responsible for controlling the sidebar view.
 * It implements the SidebarListener interface to handle events from the view.
 */
public class SidebarController extends Controller implements SidebarListener {

    private final SidebarViewController sidebarViewController;

    /**
     * Constructs a SidebarController.
     *
     * @param sidebarViewController The view controller for the sidebar view.
     * @param mainController        The main controller.
     */
    public SidebarController(SidebarViewController sidebarViewController, ControllerListener mainController) {
        super(mainController);
        this.sidebarViewController = sidebarViewController;
        this.sidebarViewController.setListener(this);
    }

    /**
     * Calls the main controller to change the view to the exercises or programs view.
     *
     * @param nameLabel The label of the button that was clicked.
     * @param oldPane The old pane to replace.
     */
    @Override
    public void buttonClicked(NameLabel nameLabel, Pane oldPane) {
        mainController.setScope(nameLabel);
        changeView(FxmlName.EXERCISES_OR_PROGRAMS, oldPane, sidebarViewController);
    }

    /**
     * Exits the program.
     */
    @Override
    public void exitProgram() {
        mainController.exitProgram();
    }
}