package ulb.models.forms.exercises;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExerciseTypeTest {
    @Test
    void exerciseTypeReturnsCorrectExerciseParameter() {
        assertEquals("Répétitions :", ExerciseType.REPETITIONS.getExerciseParameter());
        assertEquals("Distance (m) :", ExerciseType.DISTANCE.getExerciseParameter());
        assertEquals("Durée (s) :", ExerciseType.DURATION.getExerciseParameter());
        assertEquals("Pause (s) :", ExerciseType.PAUSE.getExerciseParameter());
        assertEquals("Error", ExerciseType.ERROR.getExerciseParameter());
    }

    @Test
    void exerciseTypeReturnsCorrectRadioButtonLabel() {
        assertEquals("Répétitions", ExerciseType.REPETITIONS.getRadioButtonLabel());
        assertEquals("Distance", ExerciseType.DISTANCE.getRadioButtonLabel());
        assertEquals("Durée", ExerciseType.DURATION.getRadioButtonLabel());
        assertEquals("Pause", ExerciseType.PAUSE.getRadioButtonLabel());
        assertEquals("Error", ExerciseType.ERROR.getRadioButtonLabel());
    }
}
