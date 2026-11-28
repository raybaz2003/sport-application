package ulb.views.forms.programs.customcomponents.exerciseselection.components;

import javafx.scene.input.DragEvent;
import javafx.scene.input.MouseEvent;
import ulb.views.forms.programs.customcomponents.exerciseselection.listeners.ExerciseInProgramButtonListener;

/**
 * Button that is in the program form and represents an exercise already added in the program.
 */
public class ExerciseInProgramButton extends ExerciseInListButton {
    private ExerciseInProgramButtonListener viewController;

    /**
     * Constructor that sets the drag done event.
     */
    public ExerciseInProgramButton() {
        super();
        setOnDragDone(this::buttonDropped);
    }

    /**
     * Method that handles the click event.
     */
    @Override
    void clickEvent() {
        viewController.showExerciseDetailsPane(getExerciseIndex());
    }

    /**
     * Customizes the button.
     */
    @Override
    protected void startDragAndDrop(MouseEvent mouseEvent) {
        super.startDragAndDrop(mouseEvent);
        if(viewController != null) {
            viewController.setDeleteButtonVisibility(true);
        }
    }

    /**
     * Method that handles the drag done event.
     *
     * @param event Drag event.
     */
    private void buttonDropped(DragEvent event) {
        viewController.setDeleteButtonVisibility(false);
    }

    /**
     * Sets the view listener for the exercise in program button.
     *
     * @param viewController View listener for the exercise in program button.
     */
    public void setViewListener(ExerciseInProgramButtonListener viewController) {
        this.viewController = viewController;
    }
}
