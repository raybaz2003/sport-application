package ulb.views.forms.programs.customcomponents.exerciseselection.listeners;

/**
 * This interface is used to listen to delete button events in the program form view.
 */
public interface DeleteButtonListener {

    /**
     * Removes an exercise from the program.
     *
     * @param exerciseIndex The index of the exercise to remove.
     */
    void removeExerciseFromProgram(int exerciseIndex);

}
