package ulb.views.specific.sidebar;

import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import ulb.models.forms.common.NameLabel;
import ulb.views.utils.Alertable;


/**
 * The SidebarViewController class is responsible for managing the UI for the sidebar.
 * It provides methods for navigating to different views in the application.
 */
public class SidebarViewController extends Alertable {

    @FXML
    private AnchorPane mainViewAnchorPane;
    private SidebarListener sidebarListener;

    /**
     * Navigates to the exercises view.
     * This method requests a scope change to the exercises view.
     */
    public void goToExercisesView() {
        requestScopeChange(NameLabel.EXERCISE);
    }

    /**
     * Navigates to the programs view.
     * This method requests a scope change to the programs view.
     */
    public void goToProgramsView() {
        requestScopeChange(NameLabel.PROGRAM);
    }

    /**
     * Exits the program.
     */
    public void exitProgram() {
        sidebarListener.exitProgram();
    }

    /**
     * Requests a scope change to the view associated with the given name label.
     * This method calls the sidebarListener's buttonClicked method with the given name label and the mainViewAnchorPane.
     *
     * @param nameLabel The name label associated with the view to navigate to.
     */
    private void requestScopeChange(NameLabel nameLabel) {
        sidebarListener.buttonClicked(nameLabel, mainViewAnchorPane);
    }

    /**
     * Sets the listener for this view controller.
     *
     * @param listener The listener to be set.
     */
    public void setListener(SidebarListener listener) {
        this.sidebarListener = listener;
    }
}