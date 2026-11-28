package ulb.models.forms.exercises;

import ulb.models.ModelConstants;

/**
 * The PauseExercise class represents a pause exercise in the application.
 * It extends the ExerciseForm class and sets the name, exercise type, description, and ID of the pause exercise.
 */
public final class PauseExercise extends ExerciseForm {

    /**
     * Default constructor for PauseExercise.
     * Sets the name, exercise type, description, and ID of the pause exercise.
     */
    public PauseExercise() {
        setName(ModelConstants.PAUSE_EXERCISE_NAME);
        setExerciseType(ExerciseType.PAUSE);
        setDescription(ModelConstants.PAUSE_EXERCISE_DESCRIPTION);
        setId();
    }

    /**
     * Overrides the setId method from the ExerciseForm class.
     * Sets the ID of the pause exercise.
     */
    @Override
    public void setId() {
        this.id = ModelConstants.PAUSE_ID;
    }
}