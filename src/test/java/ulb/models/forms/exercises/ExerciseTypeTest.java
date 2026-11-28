package ulb.models.forms.exercises;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExerciseTypeTest {
    @Test
    void exerciseTypeReturnsCorrectExerciseParameter() {
        assertEquals("Repetitions:", ExerciseType.REPETITIONS.getExerciseParameter());
        assertEquals("Distance (m) :", ExerciseType.DISTANCE.getExerciseParameter());
        assertEquals("Duration (s):", ExerciseType.DURATION.getExerciseParameter());
        assertEquals("Pause (s) :", ExerciseType.PAUSE.getExerciseParameter());
        assertEquals("Error", ExerciseType.ERROR.getExerciseParameter());
    }

    @Test
    void exerciseTypeReturnsCorrectRadioButtonLabel() {
        assertEquals("Repetitions", ExerciseType.REPETITIONS.getRadioButtonLabel());
        assertEquals("Distance", ExerciseType.DISTANCE.getRadioButtonLabel());
        assertEquals("Duration", ExerciseType.DURATION.getRadioButtonLabel());
        assertEquals("Pause", ExerciseType.PAUSE.getRadioButtonLabel());
        assertEquals("Error", ExerciseType.ERROR.getRadioButtonLabel());
    }
}
