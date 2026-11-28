package ulb.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ulb.models.exceptions.database.InvalidFileException;
import ulb.models.repositories.json.JsonUtilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JsonUtilitiesTest {
    Path path1, path2;
    File file1, file2;
    @TempDir
    Path tempDir;
    private JsonUtilities jsonUtilities;
    private File directory;

    @BeforeEach
    void setUp() {
        try {
            path1 = tempDir.resolve("testfile1.json");
            path2 = tempDir.resolve("testfile2.json");
            file1 = path1.toFile();
            file2 = path2.toFile();
            boolean file1Created = file1.createNewFile();
            boolean file2Created = file2.createNewFile();

            directory = tempDir.toFile();
            jsonUtilities = new JsonUtilities();

            if (!file1Created || !file2Created) {
                throw new IOException("Could not create one or both of the test files");
            }
        } catch (Exception e) {
            fail("Error creating temporary test file in " + this.getClass().getSimpleName());
        }
    }

    @Test
    void listFilesInDirShouldReturnFilesWhenDirectoryHasFiles() {
        List<File> result = null;
        try {
            result = jsonUtilities.listJsonFilesInDir(directory);
        } catch (IOException e) {
            fail("Should not throw IOException when listing files in directory with files", e);
        }

        assertEquals(2, result.size());
        assertTrue(result.contains(file1));
        assertTrue(result.contains(file2));
    }

    @Test
    void listFilesInDirShouldThrowIOExceptionWhenDirectoryPathIsInvalid() {
        assertThrows(IOException.class, () -> jsonUtilities.listJsonFilesInDir(new File("/invalid/path.json")));
    }

    @Test
    void listFilesInDirShouldThrowIOExceptionWhenDirectoryIsNotADirectory() {
        assertThrows(IOException.class, () -> jsonUtilities.listJsonFilesInDir(file1));
    }

    @Test
    void isFileJsonShouldReturnTrueForJsonFile() {
        assertTrue(jsonUtilities.isFileJson("testfile.json"));
    }

    @Test
    void isFileJsonShouldReturnFalseForNonJsonFile() {
        assertFalse(jsonUtilities.isFileJson("testfile.txt"));
    }

    @Test
    void isFileJsonShouldReturnFalseForPathWithoutExtension() {
        assertFalse(jsonUtilities.isFileJson("testfile"));
    }

    @Test
    void isFileJsonShouldReturnFalseForEmptyString() {
        assertFalse(jsonUtilities.isFileJson(""));
    }

    @Test
    void isFileJsonShouldReturnFalseForNull() {
        assertFalse(jsonUtilities.isFileJson(null));
    }

    @Test
    void openFileShouldReturnFileWhenFileExistsAndIsJson() {
        assertDoesNotThrow(() -> jsonUtilities.openFile(file1.getPath()));
    }

    @Test
    void openFileShouldThrowInvalidFileExceptionWhenFileDoesNotExist() {
        assertThrows(InvalidFileException.class, () -> jsonUtilities.openFile("nonexistent.json"));
    }

    @Test
    void openFileShouldThrowInvalidFileExceptionWhenFileIsNotJson() {
        assertThrows(InvalidFileException.class, () -> jsonUtilities.openFile("testfile.txt"));
    }

    @Test
    void openDirectoryShouldReturnDirectoryWhenDirectoryExists() {
        assertDoesNotThrow(() -> jsonUtilities.openDirectory(directory.getPath()));
    }

    @Test
    void openDirectoryShouldThrowInvalidFileExceptionWhenDirectoryDoesNotExist() {
        assertThrows(InvalidFileException.class, () -> jsonUtilities.openDirectory("nonexistentDirectory"));
    }

    @Test
    void openDirectoryShouldThrowInvalidFileExceptionWhenPathIsNotADirectory() {
        assertThrows(InvalidFileException.class, () -> jsonUtilities.openDirectory("testfile.txt"));
    }
}
