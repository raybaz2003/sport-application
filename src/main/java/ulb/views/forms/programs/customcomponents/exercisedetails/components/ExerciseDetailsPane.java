package ulb.views.forms.programs.customcomponents.exercisedetails.components;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import ulb.GlobalConstants;
import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.exercises.ExerciseType;
import ulb.views.ViewConstants;
import ulb.views.forms.programs.customcomponents.exercisedetails.listeners.ExerciseDetailsPaneListener;

import java.util.Objects;

public class ExerciseDetailsPane {
    private final ExerciseDetailsFXMLComponents exerciseDetailsFXMLComponents;

    private final ExerciseDetailsPaneListener listener;

    public ExerciseDetailsPane(ExerciseDetailsFXMLComponents exerciseDetailsFXMLComponents,
                               ExerciseDetailsPaneListener listener) {
        this.exerciseDetailsFXMLComponents = exerciseDetailsFXMLComponents;
        this.listener = listener;
        setupForm();
    }

    /**
     * Sets up the form for this view controller.
     */
    public void setupForm() {
        setupNumericTextField(exerciseDetailsFXMLComponents.getSpecificParameterTextField(), false);
        setupNumericTextField(exerciseDetailsFXMLComponents.getPauseTextField(), true);
        setupNumericTextField(exerciseDetailsFXMLComponents.getSeriesTextField(), false);
    }

    /**
     * Sets up a numeric text field.
     * The text formatter for the text field is set based on whether the text field is for pause time.
     *
     * @param numericTextField The text field to be set up.
     * @param isPauseTextField Whether the text field is for pause time.
     */
    private void setupNumericTextField(TextField numericTextField, boolean isPauseTextField) {
        numericTextField.setTextFormatter(new TextFormatter<>(change ->
                numericTextFieldFilter(change, isPauseTextField)));
    }

    /**
     * Filters the input for a numeric text field.
     * If the new text does not match the appropriate regex, the change is not applied.
     *
     * @param change           The change to be applied.
     * @param isPauseTextField Whether the text field is for pause time.
     * @return The change to be applied.
     */
    private TextFormatter.Change numericTextFieldFilter(TextFormatter.Change change, boolean isPauseTextField) {
        String regex = isPauseTextField ? GlobalConstants.VALID_NUMERIC_REGEX :
                GlobalConstants.VALID_POSITIVE_NON_ZERO_NUMERIC_REGEX;
        if (!change.getControlNewText().matches(regex)) {
            change.setText("");
        }
        return change;
    }

    /**
     * Shows the exercise details pane.
     *
     * @param exerciseInProgramIndex The index of the exercise in the program.
     * @param exercise               The concerned exercise.
     * @param exerciseName           The exercise name.
     * @param exerciseType           The exerciseType.
     */
    public void showExerciseDetailsPane(int exerciseInProgramIndex, ExerciseInProgram exercise,
                                        String exerciseName, ExerciseType exerciseType) {
        populateExerciseDetailsPane(exerciseInProgramIndex, exercise, exerciseName, exerciseType);
        exerciseDetailsFXMLComponents.getExerciseDetailsAnchorPane().setVisible(true);
    }

    /**
     * Populates the exercise details pane.
     *
     * @param exerciseInProgramIndex The index of the exercise in the program.
     * @param exercise               The concerned exercise.
     * @param exerciseName           The exercise name.
     * @param exerciseType           The exerciseType.
     */
    public void populateExerciseDetailsPane(int exerciseInProgramIndex, ExerciseInProgram exercise,
                                            String exerciseName, ExerciseType exerciseType) {
        exerciseDetailsFXMLComponents.getRegisterDetailsButton().setText(ViewConstants.SAVE_BUTTON_TEXT);
        exerciseDetailsFXMLComponents.getRegisterDetailsButton().setOnMouseClicked(
                event -> listener.saveExerciseInProgramDetails(exerciseInProgramIndex));
        updateLabelSelected(exerciseName);
        setExerciseDetailsParameters(String.valueOf(exercise.getTypeSpecificParameter()),
                String.valueOf(exercise.getPauseTime()),
                String.valueOf(exercise.getSeries()));
        changeExerciseTypeLabel(exerciseType.getExerciseParameter());
        setSecondaryLabelsVisibility(exerciseType != ExerciseType.PAUSE);
        setExerciseDetailsPaneVisibility(true);
    }

    public void setExerciseDetailsPaneVisibility(boolean isVisible) {
        exerciseDetailsFXMLComponents.getExerciseDetailsAnchorPane().setVisible(isVisible);
    }

    /**
     * Updates the selected exercise label.
     * If an exercise is selected, the label displays the name of the exercise.
     * Otherwise, the label is cleared.
     *
     * @param selectedExerciseName The name of the selected exercise.
     */
    public void updateLabelSelected(String selectedExerciseName) {
        exerciseDetailsFXMLComponents.getSelectedExerciseLabel().setText(
                String.format(ViewConstants.SELECTED_EXERCISE_TEXT_FORMAT,
                        Objects.requireNonNullElse(selectedExerciseName, "")));
    }

    /**
     * Sets the parameters in the text fields.
     *
     * @param repetitions The repetitions to be set in the specificParameterTextField.
     * @param pauseTime   The pause time to be set in the pauseTextField.
     * @param series      The series to be set in the seriesTextField.
     */
    public void setExerciseDetailsParameters(String repetitions, String pauseTime, String series) {
        exerciseDetailsFXMLComponents.getSpecificParameterTextField().setText(repetitions);
        exerciseDetailsFXMLComponents.getPauseTextField().setText(pauseTime);
        exerciseDetailsFXMLComponents.getSeriesTextField().setText(series);
    }

    /**
     * Changes the exercise type label.
     *
     * @param exerciseType The exercise type to be set in the exerciseTypeLabel.
     */
    public void changeExerciseTypeLabel(String exerciseType) {
        exerciseDetailsFXMLComponents.getExerciseTypeLabel().setText(exerciseType);
    }

    /**
     * Sets the visibility of the secondary labels and text fields.
     *
     * @param visibility A boolean indicating whether the secondary labels and text fields should be visible.
     */
    public void setSecondaryLabelsVisibility(boolean visibility) {
        exerciseDetailsFXMLComponents.getPauseLabel().setVisible(visibility);
        exerciseDetailsFXMLComponents.getSeriesLabel().setVisible(visibility);
        exerciseDetailsFXMLComponents.getPauseTextField().setVisible(visibility);
        exerciseDetailsFXMLComponents.getSeriesTextField().setVisible(visibility);
    }

    public String getSpecificParameter() {
        return exerciseDetailsFXMLComponents.getSpecificParameterTextField().getText();
    }

    public String getPauseTime() {
        return exerciseDetailsFXMLComponents.getPauseTextField().getText();
    }

    public String getSeries() {
        return exerciseDetailsFXMLComponents.getSeriesTextField().getText();
    }
}
