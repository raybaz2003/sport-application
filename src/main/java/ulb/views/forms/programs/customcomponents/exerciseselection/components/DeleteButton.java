package ulb.views.forms.programs.customcomponents.exerciseselection.components;

import javafx.scene.control.Button;
import javafx.scene.input.DragEvent;
import ulb.views.forms.programs.customcomponents.exerciseselection.DragDroppableItem;
import ulb.views.forms.programs.customcomponents.exerciseselection.listeners.DeleteButtonListener;

/**
 * Button that allows to delete an exercise from the program.
 */
public class DeleteButton  extends Button implements DragDroppableItem {
    private DeleteButtonListener listener;

    /**
     * Constructor that sets the drag over and drag dropped events.
     */
    public DeleteButton() {
        setOnDragOver(this::onDragOver);
        setOnDragDropped(this::onDragDropped);
    }

    /**
     * Method that handles the drag over event.
     *
     * @param event Drag event.
     */
    @Override
    public void onDragDropped(DragEvent event) {
        if (event.getDragboard().hasString() && event.getGestureSource() instanceof ExerciseInProgramButton button) {
                listener.removeExerciseFromProgram(button.getExerciseIndex());
            }

    }

    /**
     * Sets the listener for the delete button.
     *
     * @param listener Listener for the delete button.
     */
    public void setListener(DeleteButtonListener listener) {
        this.listener = listener;
    }
}
