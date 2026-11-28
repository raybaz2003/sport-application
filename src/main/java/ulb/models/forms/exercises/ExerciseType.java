package ulb.models.forms.exercises;

/**
 * The ExerciseType enum represents the type of an exercise.
 * It contains the label of the exercise parameter and the label of the radio button associated with the exercise type.
 */
public enum ExerciseType {
    REPETITIONS("Repetitions:", "Repetitions"),
    DISTANCE("Distance (m):", "Distance"),
    DURATION("Duration (s):", "Duration"),
    PAUSE("Break (s):", "Break"),
    ERROR("Error", "Error");

    private final String exerciseLabelParameter;
    private final String radioButtonLabel;

    /**
     * Constructs an ExerciseType with the specified labels.
     *
     * @param exerciseParameter The label of the exercise parameter.
     * @param radioButtonLabel  The label of the radio button associated with the exercise type.
     */
    ExerciseType(String exerciseParameter, String radioButtonLabel) {
        this.exerciseLabelParameter = exerciseParameter;
        this.radioButtonLabel = radioButtonLabel;
    }

    /**
     * Returns the label of the exercise parameter.
     *
     * @return The label of the exercise parameter.
     */
    public String getExerciseParameter() {
        return exerciseLabelParameter;
    }

    /**
     * Returns the label of the radio button associated with the exercise type.
     *
     * @return The label of the radio button.
     */
    public String getRadioButtonLabel() {
        return radioButtonLabel;
    }
}