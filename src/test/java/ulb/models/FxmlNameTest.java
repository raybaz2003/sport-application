package ulb.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FxmlNameTest {
    @Test
    void fxmlNameReturnsCorrectPath() {
        assertEquals("main", FxmlName.MAIN.getPath());
        assertEquals("EntryListView", FxmlName.EXERCISES_OR_PROGRAMS.getPath());
        assertEquals("forms/ExerciseForm", FxmlName.EXERCISE_FORM.getPath());
        assertEquals("forms/ProgramForm", FxmlName.PROGRAM_FORM.getPath());
        assertEquals("training/TrainingStart", FxmlName.TRAINING_START.getPath());
    }
}
