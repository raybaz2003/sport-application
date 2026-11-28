package ulb.models.forms.programs;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulb.models.exceptions.invalidfields.InvalidDescriptionException;
import ulb.models.exceptions.invalidfields.InvalidExerciseSelectionException;
import ulb.models.exceptions.invalidfields.InvalidNameException;
import ulb.models.forms.common.ValidationResult;


import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProgramFormTest {
    private ProgramForm programForm;

    @BeforeEach
    void setUp() {
        programForm = new ProgramForm();
    }

    private ExerciseInProgram createExerciseInProgram(String exerciseId) {
        return new ExerciseInProgram(exerciseId, 0, 0, 0);
    }

    @Test
    void constructorShouldInitializeFieldsCorrectly() {
        List<ExerciseInProgram> exercises = new ArrayList<>();
        exercises.add(createExerciseInProgram("2024-04-18_17-30-30"));
        ProgramForm programForm = new ProgramForm("Test Name", "Test Description", 1, exercises);

        assertEquals("Test Name", programForm.getName());
        assertEquals("Test Description", programForm.getDescription());
        assertEquals(1, programForm.getDifficulty());
        assertEquals(exercises, programForm.getExercises());
    }

    @Test
    void settingExistingIdShouldChangeId() {
        String newId = "newId";
        programForm.setExistingID(newId);
        assertEquals(newId, programForm.getId());
    }

    @Test
    void settingExistingIdShouldHandleNull() {
        programForm.setExistingID(null);
        assertNull(programForm.getId());
    }

    @Test
    void settingExercisesShouldReplaceExistingExercises() {
        List<ExerciseInProgram> initialExercises = new ArrayList<>();
        initialExercises.add(createExerciseInProgram("2024-04-18_17-30-30"));
        programForm.setExercises(initialExercises);

        List<ExerciseInProgram> newExercises = new ArrayList<>();
        newExercises.add(createExerciseInProgram("2024-04-18_17-30-31"));
        programForm.setExercises(newExercises);

        assertEquals(newExercises, programForm.getExercises());
    }

    @Test
    void settingExercisesShouldClearExistingExercises() {
        List<ExerciseInProgram> initialExercises = new ArrayList<>();
        initialExercises.add(createExerciseInProgram("2024-04-18_17-30-30"));
        programForm.setExercises(initialExercises);

        programForm.setExercises(new ArrayList<>());

        assertTrue(programForm.getExercises().isEmpty());
    }

    @Test
    void settingExercisesShouldNotAffectOriginalList() {
        List<ExerciseInProgram> exercises = new ArrayList<>();
        exercises.add(createExerciseInProgram("2024-04-18_17-30-30"));
        programForm.setExercises(exercises);

        exercises.clear();

        assertFalse(programForm.getExercises().isEmpty());
    }

    @Test
    void addingAndRemovingExerciseShouldWorkCorrectly() {
        ExerciseInProgram exercise = createExerciseInProgram("2024-04-18_17-30-30");
        programForm.addExercise(exercise);
        assertTrue(programForm.getExercises().contains(exercise));
        programForm.removeExercise(exercise);
        assertFalse(programForm.getExercises().contains(exercise));
    }

    @Test
    void validateShouldReturnEmptyListWhenFormIsValid() {
        programForm.setName("Valid Name");
        programForm.setDescription("Valid Description");
        programForm.setDifficulty(1);
        programForm.addExercise(createExerciseInProgram("2024-04-18_17-30-30"));

        ValidationResult result = programForm.validate();

        assertTrue(result.isValid());
    }

    @Test
    void validateShouldReturnInvalidExerciseSelectionExceptionWhenNoExercises() {
        programForm.setName("Valid Name");
        programForm.setDescription("Valid Description");
        programForm.setDifficulty(1);

        ValidationResult result = programForm.validate();

        assertEquals(1, result.getExceptions().size());
        assertInstanceOf(InvalidExerciseSelectionException.class, result.getExceptions().getFirst());
    }


    @Test
    void validateShouldReturnInvalidNameExceptionWhenNameIsEmpty() {
        programForm.setName("");
        programForm.setDescription("Valid Description");
        programForm.setDifficulty(1);
        programForm.addExercise(createExerciseInProgram("2024-04-18_17-30-30"));

        ValidationResult result = programForm.validate();

        assertEquals(1, result.getExceptions().size());
        assertInstanceOf(InvalidNameException.class, result.getExceptions().getFirst());
    }

    @Test
    void validateShouldReturnInvalidDescriptionExceptionWhenDescriptionIsEmpty() {
        programForm.setName("Valid Name");
        programForm.setDescription("");
        programForm.setDifficulty(1);
        programForm.addExercise(createExerciseInProgram("2024-04-18_17-30-30"));

        ValidationResult result = programForm.validate();

        assertEquals(1, result.getExceptions().size());
        assertInstanceOf(InvalidDescriptionException.class, result.getExceptions().getFirst());
    }
    @Test
    void validateShouldReturnMultipleExceptionsWhenMultipleFieldsAreInvalid() {
        programForm.setName("");
        programForm.setDescription("");
        programForm.setDifficulty(-1);

        ValidationResult result = programForm.validate();

        assertEquals(3, result.getExceptions().size());
    }


    @Test
    void equalsShouldReturnTrueForSameObject() {
        assertEquals(programForm, programForm);
    }

    @Test
    void equalsShouldReturnFalseForNull() {
        assertNotEquals(null, programForm);
    }

    @Test
    void equalsShouldReturnFalseForDifferentClass() {
        assertNotEquals(programForm, new Object());
    }

    private void initializeProgramForm(ExerciseInProgram exercise) {
        programForm.setName("Valid Name");
        programForm.setDescription("Valid Description");
        programForm.setDifficulty(1);
        programForm.addExercise(exercise);
    }

    @Test
    void equalsShouldReturnTrueForSameValues() {
        ProgramForm otherProgramForm = new ProgramForm();
        ExerciseInProgram exercise = createExerciseInProgram("2024-04-18_17-30-30");

        initializeProgramForm(exercise);

        otherProgramForm.setName(programForm.getName());
        otherProgramForm.setDescription(programForm.getDescription());
        otherProgramForm.setDifficulty(programForm.getDifficulty());
        otherProgramForm.addExercise(exercise);

        assertEquals(programForm, otherProgramForm);
    }

    @Test
    void equalsShouldReturnTrueForSameExercisesInDifferentOrder() {
        ProgramForm otherProgramForm = new ProgramForm();
        ExerciseInProgram exercise1 = createExerciseInProgram("2024-04-18_17-30-30");
        ExerciseInProgram exercise2 = createExerciseInProgram("2024-04-18_17-30-31");

        initializeProgramForm(exercise1);
        programForm.addExercise(exercise2);

        otherProgramForm.setName(programForm.getName());
        otherProgramForm.setDescription(programForm.getDescription());
        otherProgramForm.setDifficulty(programForm.getDifficulty());
        otherProgramForm.addExercise(exercise2);
        otherProgramForm.addExercise(exercise1);

        assertEquals(programForm, otherProgramForm);
    }

    @Test
    void equalsShouldReturnFalseForDifferentExercises() {
        ProgramForm otherProgramForm = new ProgramForm();
        ExerciseInProgram exercise1 = createExerciseInProgram("2024-04-18_17-30-30");

        initializeProgramForm(exercise1);

        ExerciseInProgram exercise2 = createExerciseInProgram("2024-04-18_17-30-31");
        otherProgramForm.setName(programForm.getName());
        otherProgramForm.setDescription(programForm.getDescription());
        otherProgramForm.setDifficulty(programForm.getDifficulty());
        otherProgramForm.addExercise(exercise2);

        assertNotEquals(programForm, otherProgramForm);
    }
}