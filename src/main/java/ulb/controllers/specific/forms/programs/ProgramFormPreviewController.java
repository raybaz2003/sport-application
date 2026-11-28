package ulb.controllers.specific.forms.programs;

import ulb.AppLogger;
import ulb.controllers.core.Controller;
import ulb.controllers.core.ControllerListener;
import ulb.controllers.core.ControllerVisitor;
import ulb.models.*;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.exercises.ExerciseType;
import ulb.models.forms.programs.ProgramForm;
import ulb.models.services.interfaces.IExerciseFormService;
import ulb.models.services.interfaces.IProgramFormService;
import ulb.views.forms.programs.listeners.ProgramFormPreviewListener;
import ulb.views.forms.programs.viewcontrollers.ProgramFormPreviewViewController;

import java.io.IOException;
import java.util.List;

/**
 * Controller for the program form preview view.
 */
public class ProgramFormPreviewController extends Controller implements ProgramFormPreviewListener {
    private String programFormId;
    private final ProgramFormPreviewViewController programFormPreviewViewController;
    private final IProgramFormService programFormService;
    private final IExerciseFormService exerciseFormService;

    /**
     * Constructor for the program form preview controller.
     *
     * @param programFormPreviewViewController The view controller for the program form preview view.
     * @param mainController                   The main controller.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public ProgramFormPreviewController(ProgramFormPreviewViewController programFormPreviewViewController, ControllerListener mainController) throws DatabaseAccessException {
        super(mainController);
        this.programFormPreviewViewController = programFormPreviewViewController;
        this.programFormPreviewViewController.setListener(this);
        this.exerciseFormService = mainController.getExerciseFormService();
        this.programFormService = mainController.getProgramFormService();
    }

    /**
     * Accepts a visitor. (Visitor design pattern)
     *
     * @param visitor The visitor to accept.
     */
    @Override
    public void accept(ControllerVisitor visitor) {
        visitor.visit(this);
    }

    /**
     * Sets the program form id.
     *
     * @param programFormId The id of the program form.
     */
    public void setProgramFormId(String programFormId) {
        this.programFormId = programFormId;
    }


    /**
     * Handles the click on the exercise button.
     *
     * @param index The index of the exercise in the list.
     */
    @Override
    public void handleExerciseButtonClick(int index) {
        try {
            List<ExerciseInProgram> exercisesInProgram = programFormService.getExercisesInProgram(programFormId);
            ExerciseInProgram selectedExercise = exercisesInProgram.get(index);
            String exerciseName = exerciseFormService.getExerciseNameById(selectedExercise.getExerciseId());
            ExerciseType exerciseType = exerciseFormService.getExerciseTypeById(selectedExercise.getExerciseId());
            programFormPreviewViewController.updateLabelSelected(exerciseName);
            programFormPreviewViewController.changeExerciseTypeLabel(exerciseType.getExerciseParameter());
            populateExerciseDetails(exercisesInProgram.get(index));
        } catch (DatabaseAccessException e) {
            AppLogger.severe(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
            programFormPreviewViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            programFormPreviewViewController.showAlert(e);
        }
    }

    /**
     * Populates the form with data from a program.
     *
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public void populateForm() throws DatabaseAccessException {
        ProgramForm programForm = programFormService.getProgramFormById(programFormId);
        String programName = programForm.getName();
        String programDescription = programForm.getDescription();
        int programDifficulty = programForm.getDifficulty();
        programFormPreviewViewController.showPreview(programName, programDescription, programDifficulty);
        sendExercisesToView();
    }

    /**
     * Sends the exercises to the view to be displayed.
     *
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public void sendExercisesToView() throws DatabaseAccessException {
        int pos = 0;
        for (ExerciseInProgram exerciseInProgram : programFormService.getExercisesInProgram(programFormId)) {
            programFormPreviewViewController.addButtonToGridPane(exerciseFormService.getExerciseNameById(exerciseInProgram.getExerciseId()), pos++);
        }
    }
    /**
     * Populates the exercise details in the program form view.
     *
     * @param exerciseInProgram The exercise to populate the details for.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private void populateExerciseDetails(ExerciseInProgram exerciseInProgram) throws DatabaseAccessException {
        String typeSpecificParameter = String.valueOf(exerciseInProgram.getTypeSpecificParameter());
        String pauseTime = String.valueOf(exerciseInProgram.getPauseTime());
        String series = String.valueOf(exerciseInProgram.getSeries());
        ExerciseType exerciseType = exerciseFormService.getExerciseTypeById(exerciseInProgram.getExerciseId());
        programFormPreviewViewController.setSecondaryLabelsVisibility(exerciseType != ExerciseType.PAUSE);
        programFormPreviewViewController.setParameters(typeSpecificParameter, pauseTime, series);
    }


    /**
     * Calls the main controller to change the view to the training start view.
     */
    @Override
    public void launchProgram() {
        try {
            changeView(FxmlName.TRAINING_START, null, programFormPreviewViewController);
            mainController.setTrainingProgramId(programFormId);
        } catch (IOException | DatabaseAccessException e) {
            AppLogger.severe(ModelConstants.ERROR_LOADING_FORM_DEFAULT_MESSAGE, e);
            programFormPreviewViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            programFormPreviewViewController.showAlert(e);
        }
    }

    /**
     * Calls the main controller to change the view to the program form view.
     */
    @Override
    public void launchProgramFormModification() {
        try {
            changeView(FxmlName.PROGRAM_FORM, programFormPreviewViewController.getRootPane(), programFormPreviewViewController);
            mainController.launchProgramFormWithInitialData(programFormId);
        } catch (DatabaseAccessException e) {
            AppLogger.severe(ModelConstants.ERROR_LOADING_PROGRAM_FORM_DEFAULT_MESSAGE, e);
            programFormPreviewViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            programFormPreviewViewController.showAlert(e);
        }
    }
}
