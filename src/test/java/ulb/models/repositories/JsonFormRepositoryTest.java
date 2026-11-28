package ulb.models.repositories;

import org.junit.jupiter.api.Test;
import ulb.models.exceptions.database.forms.FormReadException;
import ulb.models.exceptions.database.forms.FormSaveException;
import ulb.models.forms.exercises.ExerciseForm;
import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.exercises.ExerciseType;
import ulb.models.forms.programs.ProgramForm;
import ulb.models.repositories.json.JsonExerciseFormRepository;
import ulb.models.repositories.json.JsonProgramFormRepository;
import ulb.models.services.implementations.ExerciseFormService;
import ulb.models.services.interfaces.IExerciseFormService;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

class JsonFormRepositoryTest {

    @Test
    void saveFormShouldThrowFormSaveExceptionWhenFormIsNull() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            JsonProgramFormRepository repository = new JsonProgramFormRepository(tempDir2.toString());
            assertThrows(FormSaveException.class, () -> repository.save(null));
        } catch (Exception e) {
            fail("Should not have thrown an exception");
        }
    }

    @Test
    void saveFormShouldThrowFormSaveExceptionWhenObjectMapperThrowsException() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            JsonProgramFormRepository repository = new JsonProgramFormRepository(tempDir2.toString());

            List<ExerciseInProgram> exercises = List.of(new ExerciseInProgram("1", 0, 0, 0));
            ProgramForm form1 = new ProgramForm("Form 1", "Description 1", 1, exercises);

            assertThrows(FormSaveException.class, () -> repository.saveForm(form1, new File("invalidPath")));
        } catch (Exception e) {
            fail("Should not have thrown an exception");
        }
    }

    @Test
    void readAllFormsShouldThrowFormReadExceptionWhenObjectMapperThrowsException() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            Path tempDir1 = Files.createTempDirectory("tempDir1");
            Path path1 = tempDir1.resolve("testfile1.json");
            Path path2 = tempDir1.resolve("testfile2.json");

            boolean isCreated1 = path1.toFile().createNewFile();
            boolean isCreated2 = path2.toFile().createNewFile();
            JsonProgramFormRepository repository = new JsonProgramFormRepository(tempDir2.toString());
            IExerciseFormService exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir1.toString()));
            List<String> muscles = List.of("Biceps", "Triceps", "Quadriceps");
            ExerciseForm pollutingForm = new ExerciseForm("Generic Form", "Generic Description", 1, ExerciseType.DURATION, "", muscles);
            exerciseFormService.createExerciseForm(pollutingForm.getName(), pollutingForm.getDescription(), pollutingForm.getDifficulty(), pollutingForm.getExerciseType(), pollutingForm.getCategory(), pollutingForm.getMuscles());

            assertThrows(FormReadException.class, repository::readAll);
        } catch (Exception e) {
            fail("Should not have thrown an exception", e);
        }
    }
}
