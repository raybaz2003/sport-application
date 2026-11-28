package ulb.views.forms.programs.customcomponents.exerciseselection.components;

import javafx.scene.layout.GridPane;
import ulb.views.ViewConstants;

/**
 * Button that is in a list in the program form view.
 *
 * @see ExerciseInProgramButton
 * @see ExerciseToBeAddedButton
 */
abstract class ExerciseInListButton extends ExerciseButton {
    private int exerciseIndex;

    /**
     * Constructor that sets the drag detected event.
     */
    protected ExerciseInListButton() {
        super();
        setOnMouseClicked(event -> clickEvent());
    }

    /**
     * Method that handles the click event.
     */
    abstract void clickEvent();

    /**
     * Customizes the button.
     */
    @Override
    void customize() {
        getStyleClass().add(ViewConstants.EXERCISE_BUTTON_STYLE_CLASS);
        setMaxWidth(Double.MAX_VALUE);
        GridPane.setFillWidth(this, true);
        GridPane.setFillHeight(this, true);
    }

    /**
     * Gets the index of the exercise.
     *
     * @return Index of the exercise.
     */
    public int getExerciseIndex() {
        return exerciseIndex;
    }

    /**
     * Sets the index of the exercise.
     *
     * @param exerciseIndex Index of the exercise.
     */
    public void setExerciseIndex(int exerciseIndex) {
        this.exerciseIndex = exerciseIndex;
    }

    /**
     * Sets the text of the button.
     *
     * @param text Text of the button.
     */
    public void setButtonText(String text) {
        setText(text);
    }

}
