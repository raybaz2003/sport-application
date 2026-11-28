package ulb.views.forms.programs.customcomponents.exerciseselection.components;

import javafx.scene.control.Button;
import javafx.scene.input.*;

/**
 * Button that allows to add an exercise to the program.
 *
 * @see ExerciseInListButton
 * @see ExerciseInProgramButton
 * @see ExerciseToBeAddedButton
 * @see PauseToBeAddedButton
 */
abstract class ExerciseButton extends Button {

    /**
     * Constructor that sets the drag detected event.
     */
    protected ExerciseButton() {
        customize();
        setOnDragDetected(this::startDragAndDrop);
    }

    /**
     * Customizes the button.
     */
    abstract void customize();

    /**
     * Method that handles the drag detected event.
     *
     * @param mouseEvent Mouse event.
     */
    protected void startDragAndDrop(MouseEvent mouseEvent) {
        Dragboard db = startDragAndDrop(TransferMode.ANY);
        db.setDragView(snapshot(null, null));
        ClipboardContent content = new ClipboardContent();
        content.putString(getText());
        db.setContent(content);
    }
}
