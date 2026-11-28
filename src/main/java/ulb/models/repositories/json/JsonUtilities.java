package ulb.models.repositories.json;

import ulb.models.ModelConstants;
import ulb.models.exceptions.database.InvalidFileException;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * The JsonUtilities class provides utility methods for JSON files.
 */
public class JsonUtilities {

    /**
     * Lists all files in a directory.
     *
     * @param directory The directory to list files from.
     * @return An unmodifiable list of files in the directory.
     * @throws SecurityException If a security manager exists and its checkRead method denies read access to the directory.
     * @throws IOException       If an I/O error occurs.
     */
    public List<File> listJsonFilesInDir(File directory) throws SecurityException, IOException {
        File[] filesArray = directory.listFiles();
        if (filesArray == null) {
            throw new IOException(String.format(ModelConstants.READ_DIRECTORY_EXCEPTION_MESSAGE_FORMAT, directory.getPath()));
        }
        List<File> files = new ArrayList<>(List.of(filesArray));
        files.removeIf(file -> !isFileJson(file.getPath()));
        return List.copyOf(files);
    }

    /**
     * Checks if the specified path corresponds to a .json file (checks extension)
     *
     * @param filePath: path
     * @return True if the file is a .json, false otherwise
     */
    public boolean isFileJson(String filePath) {
        int index;
        String extension;

        if (filePath == null) {
            return false;
        }
        // Get extension
        index = filePath.lastIndexOf('.');
        if (index == -1) {
            return false;
        }
        extension = filePath.substring(index);

        return extension.equals(".json");
    }

    /**
     * Opens a file at the specified path.
     *
     * @param filePath The path to the file.
     * @return The opened file.
     * @throws InvalidFileException If the file does not exist or is not a file.
     */
    public File openFile(String filePath) throws InvalidFileException {
        File f = new File(filePath);
        if (!f.exists() || !f.isFile() || !isFileJson(filePath)) {
            throw new InvalidFileException(String.format(ModelConstants.INVALID_FILE_EXCEPTION_MESSAGE_FORMAT, filePath));
        }
        return f;
    }

    /**
     * Opens a directory at the specified path.
     *
     * @param directoryPath The path to the directory.
     * @return The opened directory.
     * @throws InvalidFileException If the directory does not exist or is not a directory.
     */
    public File openDirectory(String directoryPath) throws InvalidFileException {
        File f = new File(directoryPath);
        if (!f.exists() || !f.isDirectory()) {
            throw new InvalidFileException(String.format(ModelConstants.INVALID_DIRECTORY_EXCEPTION_MESSAGE_FORMAT, directoryPath));
        }
        return f;
    }
}
