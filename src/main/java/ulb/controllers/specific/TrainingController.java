package ulb.controllers.specific;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.util.Duration;
import ulb.AppLogger;
import ulb.controllers.core.Controller;
import ulb.controllers.core.ControllerListener;
import ulb.controllers.core.ControllerVisitor;
import ulb.models.*;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.forms.exercises.ExerciseForm;
import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.exercises.ExerciseType;
import ulb.models.forms.programs.ProgramForm;
import ulb.models.services.interfaces.IExerciseFormService;
import ulb.models.services.interfaces.IProgramFormService;
import ulb.views.specific.trainingview.TrainingListener;
import ulb.views.specific.trainingview.TrainingViewController;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * This class is responsible for controlling the training view.
 * It implements the TrainingListener interface to handle events from the view.
 */
public class TrainingController extends Controller implements TrainingListener {

    private TrainingViewController trainingViewController;
    private String programFormId;
    private String currentExerciseId;
    private int currentExercisePause;
    private int currentExerciseTypeSpecificParameter;
    private int currentExerciseIndex = -1;
    private int currentExerciseSeriesDone = 0;
    private Timeline timeline;
    private final IExerciseFormService exerciseFormService;
    private final IProgramFormService programFormService;

    /**
     * Constructs a TrainingController.
     *
     * @param trainingViewController The view controller for the training view.
     * @param mainController         The main controller.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public TrainingController(TrainingViewController trainingViewController, ControllerListener mainController) throws DatabaseAccessException {
        super(mainController);
        setTrainingViewController(trainingViewController);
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
     * Handles the event of the next exercise button being clicked.
     * Changes the view to the next exercise in the program, to the pause view if the exercise is a pause, or to the training end view if the program is finished.
     *
     */
    @Override
    public void handleNextExerciseButtonClick() {
        stopTimeline();
        currentExerciseIndex++;
        currentExerciseSeriesDone = 0;
        if (programIsFinished()) {
            changeView(FxmlName.TRAINING_END, null, trainingViewController);
        } else {
            makeProgressInProgram();
        }
    }

    /**
     * Checks if the program is finished.
     *
     * @return True if the program is finished, false otherwise.
     */
    private boolean programIsFinished() {
        try {
            return currentExerciseIndex == programFormService.getAmountOfExercisesInProgram(programFormId);
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_FORM_DEFAULT_MESSAGE, e);
            trainingViewController.showAlert(e);
        } catch (IndexOutOfBoundsException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
            trainingViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            trainingViewController.showAlert(e);
        }
        return true; // If the program is not found, it is considered finished
    }

    /**
     * Makes progress in the program by switching to the next exercise.
     *
     */
    private void makeProgressInProgram() {
        try {
            ExerciseInProgram currentExercise = programFormService.getExerciseInProgramByIndex(programFormId, currentExerciseIndex);
            currentExerciseId = currentExercise.getExerciseId();
            currentExercisePause = currentExercise.getPauseTime();
            currentExerciseTypeSpecificParameter = currentExercise.getTypeSpecificParameter();
            switchToNextExercise();
            updateTrainingProgression();
            AppLogger.info("Switched to next exercise: " + currentExerciseId + " in program: " + programFormId);
        } catch (DatabaseAccessException | IndexOutOfBoundsException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
            trainingViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            trainingViewController.showAlert(e);
        }
    }

    /**
     * Updates the training progression in the training view.
     * Updates the progress bar and the next exercise label.
     *
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private void updateTrainingProgression() throws DatabaseAccessException {
        updateTrainingProgressBar();
        updateNextExerciseLabel();
        updateTrainingProgressLabel();
    }

    /**
     * Updates the training progress bar in the training view.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private void updateTrainingProgressBar() throws DatabaseAccessException {
        double previousProgress = (double) (currentExerciseIndex) / programFormService.getAmountOfExercisesInProgram(programFormId); // Cannot use getProgress() because it when it switches views, it resets to 0
        double currentProgress = (double) (currentExerciseIndex + 1) / programFormService.getAmountOfExercisesInProgram(programFormId);
        trainingViewController.updateProgressBar(previousProgress, currentProgress);
    }

    /**
     * Updates the next exercise label in the training view.
     *
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private void updateNextExerciseLabel() throws DatabaseAccessException {
        if (currentExerciseIndex < programFormService.getAmountOfExercisesInProgram(programFormId) - 1) {
            ExerciseInProgram nextExercise = programFormService.getExerciseInProgramByIndex(programFormId, currentExerciseIndex + 1);
            String nextExerciseName = exerciseFormService.getExerciseNameById(nextExercise.getExerciseId());
            trainingViewController.updateNextExerciseLabel(nextExerciseName);
        } else {
            trainingViewController.updateNextExerciseLabel(null);
        }
    }

    /**
     * Updates the training progress label in the training view.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private void updateTrainingProgressLabel() throws DatabaseAccessException {
        String progressLabel = (currentExerciseIndex + 1) + "/" + programFormService.getAmountOfExercisesInProgram(programFormId);
        trainingViewController.updateTrainingProgressLabel(progressLabel);
    }

    /**
     * Changes the view to the main view when the back home button is clicked.
     *
     */
    @Override
    public void handleBackHomeClick() {
        changeView(FxmlName.MAIN, null, trainingViewController);
    }

    /**
     * Starts the countdown timer for the current exercise when the start time button is clicked.
     */
    @Override
    public void handleStartTimerClick() {
        try {
            startCountdownTimer(currentExerciseTypeSpecificParameter, false, ExerciseType.DURATION);
            trainingViewController.updateNextExerciseButton(currentExerciseIndex == programFormService.getAmountOfExercisesInProgram(programFormId) - 1, false);
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
            trainingViewController.showAlert(e);
        }
    }

    /**
     * Starts the countdown timer for the current exercise when the start repetition button is clicked.
     */
    @Override
    public void handleStartExerciseBreakClick() {
        try {
            currentExerciseSeriesDone++;
            startCountdownTimer(currentExercisePause, true, exerciseFormService.getExerciseTypeById(currentExerciseId));
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
            trainingViewController.showAlert(e);
        }
    }

    /**
     * Sets the training view controller.
     *
     * @param trainingViewController The new training view controller.
     */
    public void setTrainingViewController(TrainingViewController trainingViewController) {
        this.trainingViewController = trainingViewController;
        this.trainingViewController.setListener(this);
    }

    /**
     * Switches to the next exercise.
     *
     */
    private void switchToNextExercise() {
        try {
            switchToNextExerciseBasedOnType();
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_FORM_DEFAULT_MESSAGE, e);
            trainingViewController.showAlert(e);
        } catch (IndexOutOfBoundsException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE, e);
            trainingViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            trainingViewController.showAlert(e);
        }
    }

    /**
     * Switches to the next exercise based on the type of the exercise.
     *
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     * @throws IndexOutOfBoundsException If the index is out of bounds.
     */
    private void switchToNextExerciseBasedOnType() throws DatabaseAccessException, IndexOutOfBoundsException {
        if (exerciseFormService.getExerciseTypeById(programFormService.getExerciseInProgramIdByIndex(programFormId, currentExerciseIndex)) == ExerciseType.PAUSE) {
            changeView(FxmlName.PAUSE, null, trainingViewController);
            startCountdownTimer(currentExerciseTypeSpecificParameter, false, ExerciseType.PAUSE);
            trainingViewController.updateNextExerciseButton(currentExerciseIndex == programFormService.getAmountOfExercisesInProgram(programFormId) - 1, true);
        } else {
            changeView(FxmlName.ONGOING_EXERCISE, null, trainingViewController);
            populateCurrentExercise();
            trainingViewController.updateNextExerciseButton(currentExerciseIndex == programFormService.getAmountOfExercisesInProgram(programFormId) - 1, false);
        }
    }

    /**
     * Sets the training program by id in the training view.
     *
     * @param id The id of the training program.
     */
    public void setTrainingProgramById(String id) throws DatabaseAccessException {
        this.programFormId = id;
        ProgramForm programForm = programFormService.getProgramFormById(this.programFormId);
        String programName = programForm.getName();
        String programDescription = programForm.getDescription();
        trainingViewController.updateTrainingStartLabels(programName, programDescription);
    }

    /**
     * Starts a countdown timer.
     *
     * @param time The time for the countdown.
     * @param isSeriesBreak Whether the countdown is for a series break.
     * @param exerciseType The type of the exercise.
     */
    private void startCountdownTimer(int time, boolean isSeriesBreak, ExerciseType exerciseType) {
        AtomicInteger remainingTime = new AtomicInteger(time);
        trainingViewController.updateCountdownLabel(remainingTime.get(), isSeriesBreak, exerciseType);
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> setupTimeline(remainingTime, isSeriesBreak, exerciseType)));
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
        AppLogger.info("Started countdown timer for " + time + " seconds. Current exercise: " + currentExerciseId + " in program: " + programFormId);
    }

    /**
     * Sets up the timeline for the countdown timer.
     * Stops the timeline when the countdown reaches 0.
     * Calls the appropriate handler based on the type of exercise.
     *
     * @param remainingTime The remaining time for the countdown.
     * @param isSeriesBreak Whether the countdown is for a series break.
     * @param type The type of the exercise.
     */
    private void setupTimeline(AtomicInteger remainingTime, boolean isSeriesBreak, ExerciseType type) {
        remainingTime.getAndDecrement();
        trainingViewController.updateCountdownLabel(remainingTime.get(), isSeriesBreak, type);
        if (remainingTime.get() == 5) {
            trainingViewController.changeTimerLabelColor(isSeriesBreak, type);
        } else if (remainingTime.get() == -1) {
            trainingViewController.resetTimerLabelColor(isSeriesBreak, type);
            stopTimeline();
            try {
                int remainingSeries = programFormService.getExerciseInProgramSeriesByIndex(programFormId, currentExerciseIndex) - currentExerciseSeriesDone;
                setHandlerBasedOnTimelineType(isSeriesBreak, type, remainingSeries);
            } catch (IndexOutOfBoundsException | DatabaseAccessException e) {
                Platform.runLater(() -> trainingViewController.showAlert(e));
            }
        }
    }

    /**
     * Sets the handler based on the type of exercise.
     *
     * @param isSeriesBreak Whether the countdown is for a series break.
     * @param type The type of the exercise.
     * @param remainingSeries The remaining series for the exercise.
     */
    private void setHandlerBasedOnTimelineType(boolean isSeriesBreak, ExerciseType type, int remainingSeries) {
        if (isSeriesBreak) {
            trainingViewController.onExerciseBreakCountdownEnd(remainingSeries, type == ExerciseType.DURATION);
        } else if (type == ExerciseType.DURATION) {
            trainingViewController.onDurationExerciseCountdownEnd(remainingSeries);
        } else {
            handleNextExerciseButtonClick();
        }
    }

    /**
     * Stops the timeline for the countdown timer.
     */
    private void stopTimeline() {
        if (timeline != null) {
            timeline.stop();
        }
    }

    /**
     * Populates the current exercise in the training view.
     *
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private void populateCurrentExercise() throws DatabaseAccessException {
        ExerciseForm exerciseForm = exerciseFormService.getExerciseFormById(currentExerciseId);
        String exerciseName = exerciseForm.getName();
        String exerciseDescription = exerciseForm.getDescription();
        ExerciseType exerciseType = exerciseForm.getExerciseType();
        int series = programFormService.getExerciseInProgramSeriesByIndex(programFormId, currentExerciseIndex);
        trainingViewController.updateExerciseLabels(exerciseName, exerciseDescription, exerciseType, series, currentExercisePause, currentExerciseTypeSpecificParameter);
    }

}
