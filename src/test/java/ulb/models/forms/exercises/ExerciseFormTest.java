package ulb.models.forms.exercises;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulb.models.exceptions.invalidfields.InvalidCategoryException;
import ulb.models.exceptions.invalidfields.InvalidExerciseTypeException;
import ulb.models.exceptions.invalidfields.InvalidMuscleSelectionException;
import ulb.models.exceptions.invalidfields.InvalidNameException;
import ulb.models.forms.common.ValidationResult;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExerciseFormTest {
    private ExerciseForm exerciseForm;

    @BeforeEach
    void setUp() {
        exerciseForm = new ExerciseForm();
    }

    @Test
    void settingAndGettingIdShouldWorkCorrectly() {
        exerciseForm.setId();
        assertNotNull(exerciseForm.getId());
    }

    @Test
    void addingAndRemovingMuscleShouldWorkCorrectly() {
        String muscle = "Biceps";
        exerciseForm.addMuscle(muscle);
        assertTrue(exerciseForm.getMuscles().contains(muscle));
        exerciseForm.removeMuscle(muscle);
        assertFalse(exerciseForm.getMuscles().contains(muscle));
    }

    @Test
    void settingAndGettingExerciseTypeShouldWorkCorrectly() {
        ExerciseType exerciseType = ExerciseType.DURATION;
        exerciseForm.setExerciseType(exerciseType);
        assertEquals(exerciseType, exerciseForm.getExerciseType());
    }

    @Test
    void settingExistingIdShouldChangeId() {
        String newId = "newId";
        exerciseForm.setExistingID(newId);
        assertEquals(newId, exerciseForm.getId());
    }

    @Test
    void settingExistingIdShouldHandleNull() {
        exerciseForm.setExistingID(null);
        assertNull(exerciseForm.getId());
    }

    @Test
    void settingWrongDifficultyShouldClampToValidRange() {
        exerciseForm.setDifficulty(-1);
        assertEquals(1, exerciseForm.getDifficulty());
        exerciseForm.setDifficulty(6);
        assertEquals(5, exerciseForm.getDifficulty());
    }

    @Test
    void validateShouldReturnEmptyListWhenFormIsValid() {
        exerciseForm.setExistingCategories(new ArrayList<>(List.of("default category")));
        exerciseForm.setName("Valid Name");
        exerciseForm.setDescription("Valid Description");
        exerciseForm.setDifficulty(1);
        exerciseForm.setExerciseType(ExerciseType.DURATION);
        exerciseForm.addMuscle("Biceps");
        exerciseForm.setCategory("default category");

        ValidationResult result = exerciseForm.validate();

        assertTrue(result.isValid());
    }

    @Test
    void validateShouldReturnInvalidMuscleSelectionExceptionWhenNoMuscles() {
        exerciseForm.setExistingCategories(new ArrayList<>(List.of("default category")));
        exerciseForm.setName("Valid Name");
        exerciseForm.setDescription("Valid Description");
        exerciseForm.setDifficulty(1);
        exerciseForm.setExerciseType(ExerciseType.DURATION);
        exerciseForm.setCategory("default category");

        ValidationResult result = exerciseForm.validate();

        assertEquals(1, result.getExceptions().size());
        assertInstanceOf(InvalidMuscleSelectionException.class, result.getExceptions().getFirst());
    }

    @Test
    void validateShouldReturnInvalidExerciseTypeExceptionWhenNoExerciseType() {
        exerciseForm.setExistingCategories(new ArrayList<>(List.of("default category")));
        exerciseForm.setName("Valid Name");
        exerciseForm.setDescription("Valid Description");
        exerciseForm.setDifficulty(1);
        exerciseForm.addMuscle("Biceps");
        exerciseForm.setCategory("default category");

        ValidationResult result = exerciseForm.validate();

        assertEquals(1, result.getExceptions().size());
        assertInstanceOf(InvalidExerciseTypeException.class, result.getExceptions().getFirst());
    }

    @Test
    void validateShouldReturnInvalidCategoryExceptionWhenInvalidCategory() {
        exerciseForm.setExistingCategories(new ArrayList<>(List.of("default category")));
        exerciseForm.setName("Valid Name");
        exerciseForm.setDescription("Valid Description");
        exerciseForm.setDifficulty(1);
        exerciseForm.setExerciseType(ExerciseType.DURATION);
        exerciseForm.addMuscle("Biceps");
        exerciseForm.setCategory("invalid category");

        ValidationResult result = exerciseForm.validate();

        assertEquals(1, result.getExceptions().size());
        assertInstanceOf(InvalidCategoryException.class, result.getExceptions().getFirst());
    }

    @Test
    void validateShouldReturnMultipleExceptionsWhenMultipleFieldsAreInvalid() {
        exerciseForm.setExistingCategories(new ArrayList<>());
        exerciseForm.setName("");
        exerciseForm.setDescription("");
        exerciseForm.setDifficulty(-1);

        ValidationResult result = exerciseForm.validate();

        assertEquals(5, result.getExceptions().size());
    }

    @Test
    void validatingExerciseFormWithInvalidNameFormatShouldReturnInvalidNameException() {
        exerciseForm.setName("<Invalid Name>");
        exerciseForm.setDescription("Valid Description");
        exerciseForm.setDifficulty(5);
        exerciseForm.setExerciseType(ExerciseType.DURATION);
        exerciseForm.setCategory("");
        exerciseForm.addMuscle("Biceps");
        exerciseForm.addMuscle("Triceps");

        ValidationResult result = exerciseForm.validate();
        assertEquals(1, result.getExceptions().size());
        assertInstanceOf(InvalidNameException.class, result.getExceptions().getFirst());
    }

    @Test
    void validatingValidExerciseFormShouldReturnValidResult() {
        exerciseForm.setName("Valid Name");
        exerciseForm.setDescription("Valid Description");
        exerciseForm.setDifficulty(5);
        exerciseForm.setExerciseType(ExerciseType.DURATION);
        exerciseForm.setCategory("");
        exerciseForm.addMuscle("Biceps");
        exerciseForm.addMuscle("Triceps");

        ValidationResult result = exerciseForm.validate();
        assertTrue(result.isValid());
    }

    @Test
    void equalsShouldReturnTrueForSameObject() {
        assertEquals(exerciseForm, exerciseForm);
    }

    @Test
    void equalsShouldReturnFalseForNull() {
        assertNotEquals(null, exerciseForm);
    }

    @Test
    void equalsShouldReturnFalseForDifferentClass() {
        assertNotEquals(exerciseForm, new Object());
    }


    @Test
    void equalsShouldReturnTrueForSameValues() {
        ExerciseForm otherExerciseForm = new ExerciseForm();
        exerciseForm.setName("Valid Name");
        exerciseForm.setDescription("Valid Description");
        exerciseForm.setDifficulty(5);
        exerciseForm.setExerciseType(ExerciseType.DURATION);
        exerciseForm.setCategory("default category");
        exerciseForm.addMuscle("Biceps");
        otherExerciseForm.setName(exerciseForm.getName());
        otherExerciseForm.setDescription(exerciseForm.getDescription());
        otherExerciseForm.setDifficulty(exerciseForm.getDifficulty());
        otherExerciseForm.setExerciseType(exerciseForm.getExerciseType());
        otherExerciseForm.setCategory(exerciseForm.getCategory());
        otherExerciseForm.addMuscle("Biceps");
        assertEquals(exerciseForm, otherExerciseForm);
    }

    @Test
    void equalsShouldReturnFalseForDifferentNames() {
        ExerciseForm otherExerciseForm = new ExerciseForm("Valid Name", "Valid Description", 5, ExerciseType.DURATION, "default category");
        exerciseForm.setName("Valid Name");
        exerciseForm.setDescription("Valid Description");
        exerciseForm.setDifficulty(5);
        exerciseForm.setExerciseType(ExerciseType.DURATION);
        exerciseForm.setCategory("default category");
        exerciseForm.addMuscle("Biceps");
        otherExerciseForm.setName("Different Name");
        otherExerciseForm.setDescription(exerciseForm.getDescription());
        otherExerciseForm.setDifficulty(exerciseForm.getDifficulty());
        otherExerciseForm.setExerciseType(exerciseForm.getExerciseType());
        otherExerciseForm.addMuscle("Biceps");
        assertNotEquals(exerciseForm, otherExerciseForm);
    }

    @Test
    void equalsShouldReturnTrueForMusclesInDifferentOrder() {
        ExerciseForm otherExerciseForm = new ExerciseForm("Valid Name", "Valid Description", 5, ExerciseType.DURATION, "default category");
        exerciseForm.setName("Valid Name");
        exerciseForm.setDescription("Valid Description");
        exerciseForm.setDifficulty(5);
        exerciseForm.setExerciseType(ExerciseType.DURATION);
        exerciseForm.setCategory("default category");
        exerciseForm.addMuscle("Biceps");
        exerciseForm.addMuscle("Triceps");
        otherExerciseForm.setName(exerciseForm.getName());
        otherExerciseForm.setDescription(exerciseForm.getDescription());
        otherExerciseForm.setDifficulty(exerciseForm.getDifficulty());
        otherExerciseForm.setExerciseType(exerciseForm.getExerciseType());
        otherExerciseForm.addMuscle("Triceps");
        otherExerciseForm.addMuscle("Biceps");
        assertEquals(exerciseForm, otherExerciseForm);
    }

    @Test
    void equalsShouldReturnFalseForDifferentMuscles() {
        ExerciseForm otherExerciseForm = new ExerciseForm("Valid Name", "Valid Description", 5, ExerciseType.DURATION, "default category");
        exerciseForm.setName("Valid Name");
        exerciseForm.setDescription("Valid Description");
        exerciseForm.setDifficulty(5);
        exerciseForm.setExerciseType(ExerciseType.DURATION);
        exerciseForm.setCategory("default category");
        exerciseForm.addMuscle("Biceps");
        exerciseForm.addMuscle("Triceps");
        otherExerciseForm.setName(exerciseForm.getName());
        otherExerciseForm.setDescription(exerciseForm.getDescription());
        otherExerciseForm.setDifficulty(exerciseForm.getDifficulty());
        otherExerciseForm.setExerciseType(exerciseForm.getExerciseType());
        otherExerciseForm.addMuscle("Triceps");
        assertNotEquals(exerciseForm, otherExerciseForm);
    }

    @Test
    void settingAndGettingTagShouldWorkCorrectly() {
        String tag = "Pompe";
        exerciseForm.setCategory(tag);
        assertEquals(tag, exerciseForm.getCategory());
    }
}