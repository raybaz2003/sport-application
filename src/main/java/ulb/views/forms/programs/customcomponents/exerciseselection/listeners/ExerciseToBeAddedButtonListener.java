package ulb.views.forms.programs.customcomponents.exerciseselection.listeners;

/**
 * This interface is used to listen to exercise to be added button events in the program form view.
 */
public interface ExerciseToBeAddedButtonListener extends ExerciseButtonListener {

    /**
     * Shows the variants of the exercise.
     * @param exerciseListIndex Variants of the exercise.
     */
    void showVariants(int exerciseListIndex);

}
