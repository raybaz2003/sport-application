package ulb.views.forms.programs.customcomponents.exerciseselection.components;

import ulb.views.ViewConstants;

/**
 * Button that allows to add a pause to the program.
 */
public class PauseToBeAddedButton extends ExerciseButton {

    /**
     * Customizes the button.
     */
    @Override
    void customize() {
        // Here it does nothing
    }

    /**
     * Sets the width of the button.
     *
     * @param value Value of the width.
     */
    public void setupButtonWidth(double value) {
        double width = value * ViewConstants.PAUSE_BUTTON_SCENE_WIDTH_RATIO;
        setPrefWidth(width);
    }
}
