package ulb.models.forms.exercises;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulb.models.ModelConstants;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PauseExerciseTest {

    private PauseExercise pauseExercise;

    @BeforeEach
    void setUp() {
        pauseExercise = new PauseExercise();
    }

    @Test
    void pauseExerciseHasCorrectName() {
        Assertions.assertEquals(ModelConstants.PAUSE_EXERCISE_NAME, pauseExercise.getName());
    }

    @Test
    void pauseExerciseHasCorrectType() {
        assertEquals(ExerciseType.PAUSE, pauseExercise.getExerciseType());
    }

    @Test
    void pauseExerciseHasCorrectDescription() {
        assertEquals(ModelConstants.PAUSE_EXERCISE_DESCRIPTION, pauseExercise.getDescription());
    }

    @Test
    void pauseExerciseHasCorrectId() {
        assertEquals(ModelConstants.PAUSE_ID, pauseExercise.getId());
    }
}