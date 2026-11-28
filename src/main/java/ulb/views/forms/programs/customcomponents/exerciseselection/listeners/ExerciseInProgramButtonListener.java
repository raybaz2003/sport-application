package ulb.views.forms.programs.customcomponents.exerciseselection.listeners;

/**
 * This interface is used to listen to exercise in program button events in the program form view.
 */
public interface ExerciseInProgramButtonListener extends ExerciseButtonListener {

    /**
     * Shows the delete button.
     *
     * @param isVisible True if the delete button should be visible, false otherwise.
     */
    void setDeleteButtonVisibility(boolean isVisible);

    /**
     * Shows the exercise details pane.
     *
     * @param exerciseInProgramIndex The index of the exercise in the program.
     */
    void showExerciseDetailsPane(int exerciseInProgramIndex);

}
