package ulb.views.specific.sidebar;

import javafx.scene.layout.Pane;
import ulb.models.forms.common.NameLabel;

/**
 * The SidebarListener interface provides a method for handling button click events in the sidebar.
 * It is used in the context of a sidebar, where each button corresponds to a different view in the application.
 */
public interface SidebarListener {

    /**
     * Handles the action of clicking a button in the sidebar.
     *
     * @param nameLabel The label of the button that was clicked.
     * @param oldPane   The pane to be replaced by the new view.
     */
    void buttonClicked(NameLabel nameLabel, Pane oldPane);

    /**
     * Exits the program.
     */
    void exitProgram();
}