package ulb.controllers.specific.forms.programs;

import ulb.AppLogger;
import ulb.controllers.core.ControllerListener;
import ulb.controllers.core.ControllerVisitor;
import ulb.controllers.specific.forms.FormController;
import ulb.models.*;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.forms.common.ValidationResult;
import ulb.models.forms.exercises.ExerciseForm;
import ulb.models.forms.exercises.ExerciseType;
import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.programs.ProgramForm;
import ulb.models.services.interfaces.IExerciseFormService;
import ulb.models.services.interfaces.IProgramFormService;
import ulb.views.forms.programs.listeners.ProgramFormListener;
import ulb.views.forms.programs.viewcontrollers.ProgramFormViewController;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * This class is responsible for controlling the program form view.
 * It implements the ProgramFormListener interface to handle events from the view.
 */
public class ProgramFormController extends FormController implements ProgramFormListener {
    private final ProgramFormViewController programFormViewController;
    private final List<String> exercises;
    private final List<ExerciseInProgram> exercisesInProgram; // The list is needed to keep track of the exercises in the program that are not yet submitted.
    private String currentProgramFormId = null;     // null if creating a new program. Otherwise, the id of the program being modified.
    private final IExerciseFormService exerciseFormService;
    private final IProgramFormService programFormService;

    /**
     * Constructs a ProgramFormController.
     *
     * @param programFormViewController The view controller for the program form view.
     * @param mainController The main controller.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public ProgramFormController(ProgramFormViewController programFormViewController, ControllerListener mainController) throws DatabaseAccessException {
        super(mainController, programFormViewController, FxmlName.PROGRAM_FORM_PREVIEW);
        this.programFormViewController = programFormViewController;
        this.programFormViewController.setListener(this);
        this.exercises = new ArrayList<>();
        this.exercisesInProgram = new ArrayList<>();
        this.exerciseFormService = mainController.getExerciseFormService();
        this.programFormService = mainController.getProgramFormService();
        populateExercisesList();
    }

    /**
     * Accepts a visitor.
     *
     * @param visitor The visitor to accept.
     */
    @Override
    public void accept(ControllerVisitor visitor) {
        visitor.visit(this);
    }

    /**
     * Sets up the initial program form when the program form is opened for modification.
     *
     * @param programFormId The id of the program form to modify.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public void setupInitialProgram(String programFormId) throws DatabaseAccessException {
        this.currentProgramFormId = programFormId;
        ProgramForm programForm = programFormService.getProgramFormById(this.currentProgramFormId);
        String programName = programForm.getName();
        String programDescription = programForm.getDescription();
        int programDifficulty = programForm.getDifficulty();
        programFormViewController.setupInitialData(programName, programDescription, programDifficulty);
        setupInitialExercisesInProgram(programForm.getExercises());
    }

    /**
     * Sets up the initial exercises in the program form.
     *
     * @param exercisesInProgram The list of exercises inside the program
     */
    private void setupInitialExercisesInProgram(List<ExerciseInProgram> exercisesInProgram) {
        int index = 0;
        for (ExerciseInProgram exerciseInProgram : exercisesInProgram) {
            this.exercisesInProgram.add(exerciseInProgram);
            if (Objects.equals(exerciseInProgram.getExerciseId(), ModelConstants.PAUSE_ID)) {
                addPauseExercise(index);
            } else {
                addExistingExercise(exerciseInProgram, index);
            }
            index++;
        }
    }

    /**
     * Adds a pause exercise to the program form.
     *
     * @param index The index of the pause exercise.
     */
    private void addPauseExercise(int index) {
        String exerciseName = "PAUSE";
        programFormViewController.addExistingExerciseButton(index, exerciseName);
    }

    /**
     * Adds an existing exercise to the program form.
     *
     * @param exerciseInProgram The exercise in the program.
     * @param index The index of the exercise.
     */
    private void addExistingExercise(ExerciseInProgram exerciseInProgram, int index) {
        String exerciseName = "ERROR";
        try {
            exerciseName = exerciseFormService.getExerciseNameById(exerciseInProgram.getExerciseId());
        } catch (DatabaseAccessException e) {
            programFormViewController.showAlert(e);
            AppLogger.severe(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
        }
        programFormViewController.addExistingExerciseButton(index, exerciseName);
    }

    /**
     * Creates and validates the program form.
     *
     * @return The validation result.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    @Override
    protected ValidationResult createAndValidateForm() throws DatabaseAccessException {
        return programFormService.createProgramForm(
                currentProgramFormId,
                programFormViewController.getName(),
                programFormViewController.getDescription(),
                programFormViewController.getDifficultyRating(),
                exercisesInProgram
        );
    }


    /**
     * Populates the list of exercises in the program form view.
     *
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private void populateExercisesList() throws DatabaseAccessException {
        for (ExerciseForm exercise : exerciseFormService.readExerciseForms()) {
            if (exercise.getCategory().isEmpty()) {
                exercises.add(exercise.getName());
            }
            programFormViewController.addExerciseToBeAddedButton(exercise.getName());
        }
    }

    /**
     * Checks if the exercise is in the list of exercises.
     *
     * @param exerciseName The name of the exercise.
     * @return True if the exercise is in the list of exercises, false otherwise.
     */
    public boolean hasExercise(String exerciseName) {
        return exercises.contains(exerciseName);
    }

    /**
     * Gets the variants of an exercise.
     *
     * @param exerciseName The name of the exercise.
     * @return The variants of the exercise.
     */
    @Override
    public List<String> getVariantNames(String exerciseName) {
        List<String> variantExerciseNames = new ArrayList<>();
        try {
            List<String> variantsList = exerciseFormService.readCategoryVariants(exerciseName);
            for (String variant : variantsList) {
                String variantExerciseName = exerciseFormService.getExerciseNameById(variant);
                variantExerciseNames.add(variantExerciseName);
            }
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
            programFormViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            programFormViewController.showAlert(e);
        }
        return variantExerciseNames;
    }

    /**
     * Adds an exercise to the program form.
     *
     * @param exerciseToBeAddedIndex The index of the exercise to be added.
     * @param placedExerciseIndex The index where the exercise should be placed.
     */
    @Override
    public void addExerciseInProgram(int exerciseToBeAddedIndex, int placedExerciseIndex) {
        try {
            exercisesInProgram.add(placedExerciseIndex, exerciseFormService.createExerciseInProgram(exerciseToBeAddedIndex));
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
            programFormViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            programFormViewController.showAlert(e);
        }
    }

    /**
     * Switches the position of two exercises in the program.
     *
     * @param exercisePosition The position of the exercise to be moved.
     * @param newPosition The new position of the exercise.
     */
    @Override
    public void switchExercisePositionInProgram(int exercisePosition, int newPosition) {
        ExerciseInProgram exerciseInProgram = exercisesInProgram.get(exercisePosition);
        exercisesInProgram.remove(exercisePosition);
        exercisesInProgram.add(newPosition, exerciseInProgram);
    }

    /**
     * Removes an exercise from the program.
     *
     * @param exerciseIndex The index of the exercise to be removed.
     */
    @Override
    public void removeExerciseInProgram(int exerciseIndex) {
        exercisesInProgram.remove(exerciseIndex);
    }

    /**
     * Modifies an exercise in the program.
     *
     * @param index The index of the exercise to be modified.
     * @param specificParameter The value of the exercise's specific parameter (depending on the exercise type).
     * @param pauseTime The new pause time after the exercise.
     * @param series The new number of series for the exercise.
     */
    @Override
    public void modifyExerciseInProgram(int index, String specificParameter, String pauseTime, String series) {
        ExerciseInProgram exerciseInProgram = exercisesInProgram.get(index);
        exerciseInProgram.setTypeSpecificParameter(parseStringToInt(specificParameter, "0"));
        exerciseInProgram.setPauseTime(parseStringToInt(pauseTime, "0"));
        exerciseInProgram.setSeries(parseStringToInt(series, "1"));
    }


    /**
     * Gets the exercise in the program at the specified index.
     *
     * @param exerciseIndex The index of the exercise.
     * @return The exercise in the program.
     */
    @Override
    public ExerciseInProgram getExerciseInProgram(int exerciseIndex) {
        return exercisesInProgram.get(exerciseIndex);
    }

    /**
     * Returns the exercise type of the exercise with the specified ID.
     *
     * @param exerciseId The ID of the exercise.
     * @return The exercise type of the exercise with the specified ID.
     */
    @Override
    public ExerciseType getExerciseType(String exerciseId) {
        ExerciseType exerciseType = null;
        try {
            exerciseType = exerciseFormService.getExerciseTypeById(exerciseId);
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
            programFormViewController.showAlert(e);
        }
        return exerciseType;
    }

    /**
     * Parses a string to an integer.
     *
     * @param value The string to parse.
     * @param defaultValue The default value to use if the string is empty.
     * @return The parsed integer.
     */
    private int parseStringToInt(String value, String defaultValue) {
        value = value.isEmpty() ? defaultValue : value;
        return Integer.parseInt(value);
    }
}