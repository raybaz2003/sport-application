package ulb.views.forms.programs.customcomponents.exerciseselection.components;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.DragEvent;
import javafx.scene.layout.VBox;
import ulb.views.forms.programs.customcomponents.exerciseselection.DragDroppableItem;
import ulb.views.forms.programs.customcomponents.exerciseselection.listeners.ProgramExercisesVBoxListener;

/**
 * VBox that contains the exercises in the program form view.
 */
public class ProgramExercisesVBox extends VBox implements DragDroppableItem {
    private ProgramExercisesVBoxListener viewController;

    /**
     * Sets the drag over and drag dropped events.
     */
    public void setup() {
        setOnDragOver(this::onDragOver);
        setOnDragDropped(this::onDragDropped);
    }

    /**
     * Sets the view listener for the program exercises VBox.
     *
     * @param viewController View listener for the program exercises VBox.
     */
    public void setViewListener(ProgramExercisesVBoxListener viewController) {
        this.viewController = viewController;
    }

    /**
     * Updates the indexes of the exercises in the program.
     */
    private void updateExercisesIndexes() {
        int index = 0;
        for (Node node : getChildren()) {
            if(node instanceof ExerciseInProgramButton button) {
                button.setExerciseIndex(index);
                index++;
            }
        }
    }

    /**
     * Method that handles the drag over event.
     *
     * @param event Drag event.
     */
    @Override
    public void onDragDropped(DragEvent event) {
        if (!event.getDragboard().hasString()) {
            return;
        }
        int droppedRowIndex = calculateRowIndex(event.getY());
        if (event.getGestureSource() instanceof ExerciseToBeAddedButton button) {
            addExerciseEvent(button, droppedRowIndex);
        } else if (event.getGestureSource() instanceof ExerciseInProgramButton button) {
            if (droppedRowIndex < getChildren().size()) {
                switchExercisePositionEvent(button, droppedRowIndex);
            }
        } else if (event.getGestureSource() instanceof PauseToBeAddedButton) {
            addPauseEvent(droppedRowIndex);
        }
        event.consume();
    }

    /**
     * Adds an exercise to the program.
     *
     * @param button   Button that represents the exercise to be added.
     * @param rowIndex Index of the row where the exercise will be added.
     */
    private void addExerciseEvent(ExerciseToBeAddedButton button, int rowIndex) {
        ExerciseInProgramButton newExerciseButton = viewController.createExerciseInProgram(button.getExerciseIndex(), rowIndex);
        getChildren().add(rowIndex, newExerciseButton);
        updateExercisesIndexes();
        viewController.showExerciseDetailsPane(rowIndex);
    }

    /**
     * Adds an exercise button to the program.
     *
     * @param button Button that represents the exercise to be added.
     */
    public void addExerciseButton(ExerciseInProgramButton button) {
        getChildren().add(button);
    }

    /**
     * Switches the position of an exercise in the program.
     *
     * @param button   Button that represents the exercise to be switched.
     * @param rowIndex Index of the row where the exercise will be switched.
     */
    private void switchExercisePositionEvent(ExerciseInProgramButton button, int rowIndex) {
        viewController.switchExerciseInProgramPosition(button.getExerciseIndex(), rowIndex);
        getChildren().remove(button);
        getChildren().add(rowIndex, button);
        updateExercisesIndexes();
        viewController.showExerciseDetailsPane(button.getExerciseIndex());
    }

    /**
     * Removes an exercise from the program.
     *
     * @param exerciseIndex Index of the exercise to be removed.
     */
    public void removeExercise(int exerciseIndex) {
        getChildren().remove(exerciseIndex);
        updateExercisesIndexes();
        viewController.hideExerciseDetailsPane();
    }

    /**
     * Adds a break to the program.
     *
     * @param rowIndex Index of the row where the pause will be added.
     */
    private void addPauseEvent(int rowIndex) {
        ExerciseInProgramButton newPauseButton = viewController.createPauseExercise(rowIndex);
        getChildren().add(rowIndex, newPauseButton);
        updateExercisesIndexes();
        viewController.showExerciseDetailsPane(rowIndex);
    }

    /**
     * Calculates the row index of the exercise in the program.
     *
     * @param eventY Y coordinate of the event.
     * @return Row index of the exercise in the program.
     */
    private int calculateRowIndex(double eventY) {
        if (getChildren().isEmpty()) {
            return 0;
        }
        ScrollPane scrollPane = viewController.getExerciseInProgramScrollPane();
        double scrollPosition = scrollPane.getVvalue();
        double visibleContentHeight = scrollPane.getViewportBounds().getHeight();
        double scrollOffset = getHeight() - visibleContentHeight;
        double adjustedY = eventY + scrollOffset * scrollPosition;
        int rowIndex = 0;
        ObservableList<Node> children = getChildren();
        for (Node node : children) {
            if (node.getBoundsInParent().getMaxY() >= adjustedY) {
                break;
            }
            rowIndex++;
        }
        return Math.min(rowIndex, getChildren().size());
    }
}
