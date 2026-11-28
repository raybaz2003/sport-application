package ulb.views.forms.programs.customcomponents.exerciseselection;

import javafx.scene.input.DragEvent;
import javafx.scene.input.TransferMode;

/**
 * This interface is used to handle drag and drop events in the application.
 */
public interface DragDroppableItem {

    /**
     * This method is called when a drag event is detected over the target.
     *
     * @param event the drag event
     */
    default void onDragOver(DragEvent event) {
        if (event.getGestureSource() != event.getTarget() && event.getDragboard().hasString()) {
            event.acceptTransferModes(TransferMode.MOVE);
        }
        event.consume();
    }

    /**
     * This method is called when a drag event is detected over the target.
     *
     * @param event the drag event
     */
    void onDragDropped(DragEvent event);
}
