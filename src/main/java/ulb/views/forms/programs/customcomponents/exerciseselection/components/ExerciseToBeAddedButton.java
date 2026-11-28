package ulb.views.forms.programs.customcomponents.exerciseselection.components;

import ulb.views.forms.programs.customcomponents.exerciseselection.listeners.ExerciseToBeAddedButtonListener;
/**
 * Button that allows to add an exercise to the program.
 */
public class ExerciseToBeAddedButton extends ExerciseInListButton {
    private ExerciseToBeAddedButtonListener viewController;

    /**
     * Sets the drag detected event.
     */
    @Override
    void clickEvent() {
        viewController.hideExerciseDetailsPane();
        showVariants();
    }

    /**
     * Shows the variants of the exercise.
     */
    private void showVariants() {
        viewController.showVariants(getExerciseIndex());
    }

    /**
     * Sets the view listener for the exercise to be added button.
     *
     * @param viewController View listener for the exercise to be added button.
     */
    public void setViewListener(ExerciseToBeAddedButtonListener viewController) {
        this.viewController = viewController;
    }
}
