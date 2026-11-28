package ulb.models.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.programs.ProgramForm;
import ulb.models.forms.common.ValidationResult;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.repositories.json.JsonProgramFormRepository;
import ulb.models.services.implementations.ProgramFormService;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProgramFormServiceTest {

    Path path1;
    File file1;
    @TempDir
    Path tempDir;
    private ProgramFormService programFormService;

    @BeforeEach
    void setUp() {
        try {
            path1 = tempDir.resolve("testfile1.json");
            file1 = path1.toFile();
            boolean file1Created = file1.createNewFile();

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir.toString()));

            if (!file1Created) {
                throw new IOException("Could not create the test file");
            }
        } catch (Exception e) {
            fail("Error creating temporary test file in " + this.getClass().getSimpleName(), e);
        }
    }

    private ProgramForm manuallyWriteDataToTempFile(File file, ProgramForm data) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonData = objectMapper.writeValueAsString(data);
        Files.write(Paths.get(file.getAbsolutePath()), jsonData.getBytes());
        return data;
    }

    @Test
    void findByIdShouldReturnCorrectDataWhenFileExistsAndIsValid() {
        try {
            ProgramForm newForm = new ProgramForm();
            newForm.setName("Name");
            newForm.setDescription("Description");
            newForm.setDifficulty(1);
            ProgramForm expectedForm = manuallyWriteDataToTempFile(file1, newForm);
            String filenameWithoutExtension = file1.getName().substring(0, file1.getName().lastIndexOf('.'));
            ProgramForm actualData = programFormService.getProgramFormById(filenameWithoutExtension);
            assertEquals(expectedForm, actualData);
        } catch (Exception e) {
            fail("Should not throw exception when writing to file", e);
        }
    }

    @Test
    void findByIdShouldThrowFormNotFoundExceptionWhenDataTypeIsNotProgramForm() {
        try {
            String filenameWithoutExtension = file1.getName().substring(0, file1.getName().lastIndexOf('.'));
            assertThrows(FormNotFoundException.class, () -> programFormService.getProgramFormById(filenameWithoutExtension));
        } catch (Exception e) {
            fail("Should not throw exception when writing to file", e);
        }
    }

    @Test
    void findByIdThrowsFormNotFoundExceptionWhenIdDoesNotExist() {
        assertThrows(FormNotFoundException.class, () -> programFormService.getProgramFormById("nonexistent"));
    }

    @Test
    void saveShouldWriteProgramFormToFileWhenProgramFormIsValid() {
        try {
            List<ExerciseInProgram> exercises = List.of(new ExerciseInProgram("1", 0, 0, 0));
            ProgramForm newForm = new ProgramForm("Name", "Description", 1, exercises);
            ValidationResult result = programFormService.createProgramForm(newForm.getId(), newForm.getName(), newForm.getDescription(), newForm.getDifficulty(), exercises);
            String filenameWithoutExtension = result.getValidatedFormID();
            ProgramForm actualData = programFormService.getProgramFormById(filenameWithoutExtension);
            assertEquals(newForm, actualData);
        } catch (Exception e) {
            fail("Should not throw exception when saving valid ProgramForm", e);
        }
    }

    @Test
    void creatingJsonProgramFormRepositoryWithDefaultConstructorShouldNotThrowException() {
        assertDoesNotThrow(() -> new JsonProgramFormRepository());
    }

    @Test
    void readProgramFormsIdsReturnsAllFormsWhenRepositoryHasData() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            List<ExerciseInProgram> exercises = List.of(new ExerciseInProgram("1", 0, 0, 0));

            ProgramForm form1 = new ProgramForm("Form 1", "Description 1", 1, exercises);
            ValidationResult result1 = programFormService.createProgramForm("1", form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExercises());
            form1.setExistingID(result1.getValidatedFormID());
            ProgramForm form2 = new ProgramForm("Form 2", "Description 2", 2, exercises);
            ValidationResult result2 = programFormService.createProgramForm("2", form2.getName(), form2.getDescription(), form2.getDifficulty(), form2.getExercises());
            form2.setExistingID(result2.getValidatedFormID());


            List<String> allFormsIds = programFormService.readProgramFormsIds();

            assertEquals(2, allFormsIds.size());
            assertTrue(allFormsIds.contains(result1.getValidatedFormID()));
            assertTrue(allFormsIds.contains(result2.getValidatedFormID()));
        } catch (Exception e) {
            fail("Should not throw exception when reading valid ProgramForms", e);
        }
    }

    @Test
    void readProgramFormsIdsReturnsEmptyListWhenRepositoryIsEmpty() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));
            List<String> allForms = programFormService.readProgramFormsIds();
            assertTrue(allForms.isEmpty());
        } catch (Exception e) {
            fail("Should not throw exception when reading from empty repository", e);
        }
    }

    @Test
    void getExercisesInProgramShouldReturnAllExercisesWhenProgramExists() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            List<ExerciseInProgram> exercises = List.of(new ExerciseInProgram("1", 0, 0, 0), new ExerciseInProgram("2", 0, 0, 0));

            ProgramForm form1 = new ProgramForm("Form 1", "Description 1", 1, exercises);
            ValidationResult result1 = programFormService.createProgramForm("1", form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExercises());
            form1.setExistingID(result1.getValidatedFormID());

            List<ExerciseInProgram> exercisesInPrograms = programFormService.getExercisesInProgram(result1.getValidatedFormID());

            assertEquals(2, exercisesInPrograms.size());
            assertTrue(exercisesInPrograms.contains(exercises.getFirst()));
            assertTrue(exercisesInPrograms.contains(exercises.getLast()));
        } catch (Exception e) {
            fail("Should not throw exception when reading valid ProgramForms", e);
        }
    }

    @Test
    void getExercisesInProgramShouldThrowFormNotFoundExceptionWhenProgramDoesNotExist() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));
            assertThrows(FormNotFoundException.class, () -> programFormService.getExercisesInProgram("nonexistent"));
        } catch (Exception e) {
            fail("Should not throw exception when reading from empty repository", e);
        }
    }

    @Test
    void getExerciseInProgramByIndexShouldReturnCorrectExerciseWhenIndexIsValidAndProgramExists() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            List<ExerciseInProgram> exercises = List.of(new ExerciseInProgram("1", 0, 0, 0), new ExerciseInProgram("2", 0, 0, 0));

            ProgramForm form1 = new ProgramForm("Form 1", "Description 1", 1, exercises);
            ValidationResult result1 = programFormService.createProgramForm("1", form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExercises());
            form1.setExistingID(result1.getValidatedFormID());

            String exercisesInPrograms = programFormService.getExerciseInProgramIdByIndex(result1.getValidatedFormID(), 1);

            assertEquals(exercises.getLast().getExerciseId(), exercisesInPrograms);
        } catch (Exception e) {
            fail("Should not throw exception when getting the id of the exercise", e);
        }
    }

    @Test
    void getExerciseInProgramByIndexShouldThrowFormNotFoundExceptionWhenProgramDoesNotExist() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            assertThrows(FormNotFoundException.class, () -> programFormService.getExerciseInProgramIdByIndex("nonexistent", 1));
        } catch (Exception e) {
            fail("Should not throw exceptions", e);
        }
    }

    @Test
    void getExerciseInProgramByIndexShouldThrowIndexOutOfBoundsExceptionWhenIndexIsOutOfBounds() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            List<ExerciseInProgram> exercises = List.of(new ExerciseInProgram("1", 0, 0, 0), new ExerciseInProgram("2", 0, 0, 0));

            ProgramForm form1 = new ProgramForm("Form 1", "Description 1", 1, exercises);
            ValidationResult result1 = programFormService.createProgramForm("1", form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExercises());
            form1.setExistingID(result1.getValidatedFormID());

            assertThrows(IndexOutOfBoundsException.class, () -> programFormService.getExerciseInProgramIdByIndex(result1.getValidatedFormID(), 2));
        } catch (Exception e) {
            fail("Should not throw exception when getting the exercise by its index", e);
        }
    }

    @Test
    void getExerciseInProgramSeriesByIndexShouldReturnCorrectSeriesWhenIndexIsValidAndProgramExists() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            List<ExerciseInProgram> exercises = List.of(new ExerciseInProgram("1", 0, 0, 15));

            ProgramForm form1 = new ProgramForm("Form 1", "Description 1", 1, exercises);
            ValidationResult result1 = programFormService.createProgramForm("1", form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExercises());
            form1.setExistingID(result1.getValidatedFormID());

            int seriesInPrograms = programFormService.getExerciseInProgramSeriesByIndex(result1.getValidatedFormID(), 0);

            assertEquals(exercises.getFirst().getSeries(), seriesInPrograms);
        } catch (Exception e) {
            fail("Should not throw exception when getting the number of series", e);
        }
    }

    @Test
    void getExerciseInProgramSeriesByIndexShouldThrowFormNotFoundExceptionWhenProgramDoesNotExist() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            assertThrows(FormNotFoundException.class, () -> programFormService.getExerciseInProgramSeriesByIndex("nonexistent", 0));
        } catch (Exception e) {
            fail("Should not throw exception", e);
        }
    }

    @Test
    void getExerciseInProgramSeriesByIndexShouldThrowIndexOutOfBoundsExceptionWhenIndexIsOutOfBounds() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            List<ExerciseInProgram> exercises = List.of(new ExerciseInProgram("1", 0, 0, 15));

            ProgramForm form1 = new ProgramForm("Form 1", "Description 1", 1, exercises);
            ValidationResult result1 = programFormService.createProgramForm("1", form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExercises());
            form1.setExistingID(result1.getValidatedFormID());

            assertThrows(IndexOutOfBoundsException.class, () -> programFormService.getExerciseInProgramSeriesByIndex(result1.getValidatedFormID(), 1));

        } catch (Exception e) {
            fail("Should not throw exception", e);
        }
    }

    @Test
    void getAmountOfExercisesInProgramShouldReturnCorrectAmountOfExercisesWhenProgramExists() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            List<ExerciseInProgram> exercises = List.of(new ExerciseInProgram("1", 0, 0, 0), new ExerciseInProgram("2", 0, 0, 0));

            ProgramForm form1 = new ProgramForm("Form 1", "Description 1", 1, exercises);
            ValidationResult result1 = programFormService.createProgramForm("1", form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExercises());
            form1.setExistingID(result1.getValidatedFormID());

            int amountOfExercises = programFormService.getAmountOfExercisesInProgram(result1.getValidatedFormID());

            assertEquals(2, amountOfExercises);
        } catch (Exception e) {
            fail("Should not throw exception when getting the amount of exercises in the program", e);
        }
    }

    @Test
    void getAmountOfExercisesInProgramShouldThrowFormNotFoundExceptionWhenProgramDoesNotExist() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            assertThrows(FormNotFoundException.class, () -> programFormService.getAmountOfExercisesInProgram("nonexistent"));
        } catch (Exception e) {
            fail("Should not throw exception", e);
        }
    }

    @Test
    void getProgramNameByIdShouldReturnCorrectNameWhenProgramExists() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");

            programFormService = new ProgramFormService(new JsonProgramFormRepository(tempDir2.toString()));

            List<ExerciseInProgram> exercises = List.of(new ExerciseInProgram("1", 0, 0, 0));

            ProgramForm form1 = new ProgramForm("Form 1", "Description 1", 1, exercises);
            ValidationResult result1 = programFormService.createProgramForm("1", form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExercises());
            form1.setExistingID(result1.getValidatedFormID());

            String programName = programFormService.getProgramNameById(result1.getValidatedFormID());
            assertEquals(programName, form1.getName());

        } catch (Exception e) {
            fail("Should not throw exception when getting the amount of exercises in the program", e);
        }
    }
}