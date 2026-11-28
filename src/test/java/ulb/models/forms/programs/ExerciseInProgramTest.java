package ulb.models.forms.programs;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExerciseInProgramTest {
    private ExerciseInProgram exerciseInProgram;

    @BeforeEach
    void setUp() {
        exerciseInProgram = new ExerciseInProgram("exerciseId", 10, 5, 3);
    }

    @Test
    void getExerciseIdReturnsCorrectId() {
        assertEquals("exerciseId", exerciseInProgram.getExerciseId());
    }

    @Test
    void getPauseTimeReturnsCorrectPauseTime() {
        assertEquals(10, exerciseInProgram.getPauseTime());
    }

    @Test
    void getTypeSpecificParameterReturnsCorrectValue() {
        assertEquals(5, exerciseInProgram.getTypeSpecificParameter());
    }

    @Test
    void getSeriesReturnsCorrectSeries() {
        assertEquals(3, exerciseInProgram.getSeries());
    }

    @Test
    void setTypeSpecificParameterSetsCorrectValue() {
        exerciseInProgram.setTypeSpecificParameter(15);
        assertEquals(15, exerciseInProgram.getTypeSpecificParameter());
    }

    @Test
    void compareToReturnsZeroForSameExerciseId() {
        ExerciseInProgram otherExerciseInProgram = new ExerciseInProgram("exerciseId", 15, 10, 4);
        assertEquals(0, exerciseInProgram.compareTo(otherExerciseInProgram));
    }

    @Test
    void compareToReturnsNonZeroForDifferentExerciseId() {
        ExerciseInProgram otherExerciseInProgram = new ExerciseInProgram("otherExerciseId", 15, 10, 4);
        assertNotEquals(0, exerciseInProgram.compareTo(otherExerciseInProgram));
    }
}