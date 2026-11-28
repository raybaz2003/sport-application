package ulb.models.repositories;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulb.models.exceptions.database.categories.CategoryWriteException;
import ulb.models.exceptions.database.muscles.MusclesReadException;
import ulb.models.exceptions.database.muscles.MusclesWriteException;
import ulb.models.repositories.json.JsonExerciseFormRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

class JsonExerciseFormRepositoryTest {

    private Path path1;
    private JsonExerciseFormRepository repository;

    @BeforeEach
    void setUp() throws IOException {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            Path tempDir1 = Files.createTempDirectory("tempDir1");
            path1 = tempDir1.resolve("testfile1.json");
            Path path2 = tempDir1.resolve("testfile2.json");

            boolean isCreated1 = path1.toFile().createNewFile();
            boolean isCreated2 = path2.toFile().createNewFile();
            repository = new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir1.toString());
        } catch (Exception e) {
            fail("Should not have thrown an exception", e);
        }
    }

    private void manuallyWriteDataToTempFile(File file, String data) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonData = objectMapper.writeValueAsString(data);
        Files.write(Paths.get(file.getAbsolutePath()), jsonData.getBytes());
    }

    @Test
    void writeMusclesShouldThrowMusclesWriteExceptionWhenMusclesIsNull() {
        try {
            assertThrows(MusclesWriteException.class, () -> repository.writeMuscles(null));
        } catch (Exception e) {
            fail("Should not have thrown an exception", e);
        }
    }

    @Test
    void readMusclesShouldThrowMusclesReadExceptionWhenMusclesAreNotInTheCorrectType() {
        try {
            manuallyWriteDataToTempFile(path1.toFile(), "Malicious data");
            assertThrows(MusclesReadException.class, repository::readMuscles);
        } catch (Exception e) {
            fail("Should not have thrown an exception", e);
        }
    }

    @Test
    void writeCategoryShouldThrowCategoryWriteExceptionWhenCategoryIsNull() {
        try {
            assertThrows(CategoryWriteException.class, () -> repository.writeCategory(null, null));
        } catch (Exception e) {
            fail("Should not have thrown an exception", e);
        }
    }
}
