package ulb.views.forms.programs.customcomponents.exerciseselection.listeners;

import javafx.scene.control.ScrollPane;
import ulb.views.forms.programs.customcomponents.exerciseselection.components.ExerciseInProgramButton;

/**
 * Interface for the ProgramExercisesVBoxListener
 */
public interface ProgramExercisesVBoxListener {

    /**
     * Creates an exercise in the program
     *
     * @param exerciseToBeAddedIndex index of the exercise to be added
     * @param placeIndex             index of the place where the exercise should be added
     * @return the created exercise in program
     */
    ExerciseInProgramButton createExerciseInProgram(int exerciseToBeAddedIndex, int placeIndex);

    /**
     * Switches the position of an exercise in the program
     *
     * @param oldExerciseIndex the index of the exercise to be moved
     * @param newExerciseIndex the index of the place where the exercise should be moved
     */
    void switchExerciseInProgramPosition(int oldExerciseIndex ,int newExerciseIndex);

    /**
     * Creates a pause exercise in the program
     *
     * @param placeIndex index of the place where the exercise should be added
     * @return the created pause exercise in program
     */
    ExerciseInProgramButton createPauseExercise(int placeIndex);

    /**
     * Returns the scroll pane of the exercise in program
     *
     * @return the scroll pane of the exercise in program
     */
    ScrollPane getExerciseInProgramScrollPane();

    /**
     * Shows the exercise details pane
     *
     * @param exerciseInProgramIndex index of the exercise in the program
     */
    void showExerciseDetailsPane(int exerciseInProgramIndex);

    /**
     * Hides the exercise details pane.
     */
    void hideExerciseDetailsPane();

}
