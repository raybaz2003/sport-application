package ulb.models;

/**
 * The FxmlName enum represents the names of FXML files in the application.
 * Each enum value corresponds to a specific FXML file and contains the path to that file.
 */
public enum FxmlName {
    MAIN("main"),
    EXERCISES_OR_PROGRAMS("EntryListView"),
    EXERCISE_FORM("forms/ExerciseForm"),
    EXERCISE_FORM_PREVIEW("forms/ExerciseFormPreview"),
    PROGRAM_FORM("forms/ProgramForm"),
    PROGRAM_FORM_PREVIEW("forms/ProgramFormPreview"),
    TRAINING_START("training/TrainingStart"),
    ONGOING_EXERCISE("training/OngoingExercise"),
    PAUSE("training/Pause"),
    TRAINING_END("training/TrainingEnd");

    // The path to the FXML file
    private final String path;

    /**
     * Constructs an FxmlName with the specified path.
     *
     * @param path The path to the FXML file.
     */
    FxmlName(String path) {
        this.path = path;
    }

    /**
     * Returns the path to the FXML file.
     *
     * @return The path to the FXML file.
     */
    public String getPath() {
        return path;
    }
}