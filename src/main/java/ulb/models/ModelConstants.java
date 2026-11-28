package ulb.models;

public class ModelConstants {

    /****************************************************************************************
     Default exception messages
     ****************************************************************************************/
    public static final String INVALID_DESCRIPTION_EXCEPTION_DEFAULT_MESSAGE = "Invalid description";
    public static final String INVALID_EXERCISE_SELECTION_EXCEPTION_DEFAULT_MESSAGE = "No exercise selected";
    public static final String INVALID_EXERCISE_TYPE_EXCEPTION_DEFAULT_MESSAGE = "Invalid exercise type";
    public static final String INVALID_MUSCLE_SELECTION_EXCEPTION_DEFAULT_MESSAGE = "No muscle selected";
    public static final String EMPTY_NAME_EXCEPTION_DEFAULT_MESSAGE = "Invalid name";
    public static final String INVALID_CHARACTER_EXCEPTION_DEFAULT_MESSAGE = "Invalid name";
    public static final String NULL_ROOT_EXCEPTION_DEFAULT_MESSAGE = "The new root is null.";
    public static final String NULL_STAGE_EXCEPTION_DEFAULT_MESSAGE = "The new stage is null.";
    public static final String READ_DIRECTORY_EXCEPTION_MESSAGE_FORMAT = "Error while reading the directory %s.";
    public static final String INVALID_FILE_EXCEPTION_MESSAGE_FORMAT = "The file \"%s\" does not exist or is a directory.";
    public static final String INVALID_DIRECTORY_EXCEPTION_MESSAGE_FORMAT = "The directory \"%s\" does not exist or is a file.";
    public static final String FAILED_TO_CREATE_LOG_DIRECTORY_EXCEPTION_MESSAGE = "Could not create the log directory";
    public static final String FORM_READ_EXCEPTION_MESSAGE_FORMAT = "The form %s could not be read";
    public static final String FORM_NOT_FOUND_EXCEPTION_MESSAGE_FORMAT = "The form %s was not found";
    public static final String FORM_SAVE_EXCEPTION_MESSAGE_FORMAT = "Could not save the form %s";
    public static final String READ_ALL_FORMS_EXCEPTION_MESSAGE_FORMAT = "Error while reading the files in the directory %s";
    public static final String UNEXPECTED_ERROR_DEFAULT_MESSAGE = "Unexpected error";
    public static final String ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE = "Error while loading the exercise form";
    public static final String ERROR_LOADING_PROGRAM_FORM_DEFAULT_MESSAGE = "Error while loading the program form";
    public static final String ERROR_LOADING_FORM_DEFAULT_MESSAGE = "Error while loading the form: ";
    public static final String ERROR_ADDING_MUSCLE_DEFAULT_MESSAGE = "Could not add the muscle";
    public static final String MUSCLES_WRITE_EXCEPTION_MESSAGE_FORMAT = "Error while writing the muscles";
    public static final String NULL_MUSCLES_EXCEPTION_MESSAGE = "The muscle list is null";
    public static final String MUSCLES_READ_EXCEPTION_MESSAGE = "Error while reading the muscles";
    public static final String CATEGORY_WRITE_EXCEPTION_MESSAGE_FORMAT = "Error while writing the new category: %s";
    public static final String CATEGORY_READ_EXCEPTION_MESSAGE_FORMAT = "The category %s could not be read";
    public static final String CATEGORY_NOT_FOUND_EXCEPTION_MESSAGE = "The category %s was not found";
    public static final String CATEGORY_READ_EXCEPTION_MESSAGE = "Error while reading the categories";
    public static final String NULL_FORM_EXCEPTION_MESSAGE = "The form is null";
    public static final String NON_EXISTENT_CATEGORY_EXCEPTION_MESSAGE = "The category does not exist.";
    public static final String ERROR_LOADING_FXML_DEFAULT_MESSAGE = "Error while loading the FXML file";
    public static final String DATABASE_ACCESS_EXCEPTION_DEFAULT_MESSAGE = "Error while accessing the data store";
    public static final String NULL_CATEGORY_EXCEPTION_DEFAULT_MESSAGE = "The category is null";


    /****************************************************************************************
     Default file paths
     ****************************************************************************************/
    public static final String DEFAULT_USER_RESOURCES_ROOT_PATH = "data/default User/";
    public static final String MUSCLES_JSON = "muscles.json";
    public static final String FORMS_JSON_FORMAT = "%s/%s.json";
    public static final String JSON_EXTENSION = ".json";
    public static final String FILE_PATH_TEXT_FORMAT = "%s%s/%s%s";
    public static final String LOG_FILENAME_STRING_FORMAT = "%s/log-%s.log";
    public static final String LOGS_DIRECTORY = "logs";


    /****************************************************************************************
     Default exercise data
     ****************************************************************************************/
    public static final String PAUSE_EXERCISE_NAME = "PAUSE";
    public static final String PAUSE_EXERCISE_DESCRIPTION = "Take a break";
    public static final String PAUSE_ID = "0";


    private ModelConstants() {
        throw new IllegalStateException("Utility class");
    }
}
