package ulb.views.specific.trainingview;

import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;
import ulb.AppLogger;
import ulb.models.*;
import ulb.models.forms.exercises.ExerciseType;
import ulb.views.ViewConstants;
import ulb.views.utils.Alertable;


/**
 * The TrainingViewController class is responsible for managing the UI for the training view.
 * It provides methods for handling user interactions with the view and updating the view's fields.
 */
public class TrainingViewController extends Alertable {

    @FXML
    private Label breakTimerInfoLabel;
    @FXML
    private Label breakTimerLabel;
    @FXML
    private Button startExerciseBreakButton;
    @FXML
    private Label numberOfRemainingSeriesLabel;
    @FXML
    public Label pauseTimer;
    @FXML
    private Label trainingDescriptionLabel;
    @FXML
    private Label trainingNameLabel;
    @FXML
    private Label ongoingExerciseNameLabel;
    @FXML
    private Label ongoingExerciseDescriptionLabel;
    @FXML
    private Label ongoingExerciseInstructionsLabel;
    @FXML
    private Label ongoingExerciseRestingTimeLabel;
    @FXML
    private Label ongoingExerciseRemainingTimeLabel;
    @FXML
    private Button startDurationExerciseButton;
    @FXML
    private Label ongoingExerciseTimeLabel;
    @FXML
    private Button nextExerciseButton;
    @FXML
    private ProgressBar trainingProgressBar;
    @FXML
    private Label nextExerciseLabel;
    @FXML
    private Label trainingProgressLabel;

    private TrainingListener listener;

    /**
     * Handles the action of clicking the "Next Exercise" button.
     * This method calls the listener's handleNextExerciseButtonClick method.
     */
    @FXML
    private void onNextExerciseButtonClick() {
        listener.handleNextExerciseButtonClick();
    }

    /**
     * Handles the action of clicking the "Back Home" button.
     * This method calls the listener's handleBackHomeClick method.
     */
    @FXML
    private void onBackHomeClick() {
        listener.handleBackHomeClick();
    }

    /**
     * Handles the action of clicking the "Start Exercise Break" button.
     * This method sets the visibility of the break timer and calls the listener's handleStartExerciseBreakClick method.
     */
    @FXML
    public void onStartExerciseBreakClick() {
        setBreakTimerVisibility(true);
        startDurationExerciseButton.setVisible(false);
        startExerciseBreakButton.setVisible(false);
        listener.handleStartExerciseBreakClick();
    }

    /**
     * Handles the action of clicking the "Start Timer For Duration Exercise" button.
     * This method sets the visibility of the start duration exercise button and calls the listener's handleStartTimerClick method.
     */
    @FXML
    private void onStartTimerForDurationExerciseClick() {
        startDurationExerciseButton.setVisible(false);
        startExerciseBreakButton.setVisible(false);
        ongoingExerciseRemainingTimeLabel.setVisible(true);
        listener.handleStartTimerClick();
    }

    /**
     * Sets the listener for this view controller.
     *
     * @param listener The listener to be set.
     */
    public void setListener(TrainingListener listener) {
        this.listener = listener;
    }

    /**
     * Updates the training start labels with the given program form.
     *
     * @param programName The name of the program form to be used to update the labels.
     * @param programDescription The description of the program form to be used to update the labels.
     */
    public void updateTrainingStartLabels(String programName, String programDescription) {
        trainingNameLabel.setText(programName);
        trainingDescriptionLabel.setText(programDescription);
    }

    /**
     * Updates the countdown label with the given time.
     *
     * @param time The time to be used to update the countdown label.
     * @param isSeriesBreak A boolean indicating whether the countdown is for a series break.
     * @param type The type of the exercise.
     */
    public void updateCountdownLabel(int time, boolean isSeriesBreak, ExerciseType type) {
        if (isSeriesBreak) {
            breakTimerLabel.setText(formatTime(time));
        } else switch (type) {
            case ExerciseType.PAUSE -> pauseTimer.setText(formatTime(time));
            case ExerciseType.DURATION -> ongoingExerciseRemainingTimeLabel.setText(formatTime(time));
            default -> {
                Exception exception = new Exception(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE);
                AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, exception);
                showAlert(exception);
            }
        }
    }

    /**
     * Formats the given time in seconds to a string in the format "mm:ss".
     *
     * @param seconds The time in seconds to be formatted.
     * @return The formatted time.
     */
    private String formatTime(int seconds) {
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        return String.format(ViewConstants.TIMER_TEXT_FORMAT, minutes, remainingSeconds);
    }

    /**
     * Updates the exercise labels with the given exercise form and exercise in program.
     *
     * @param exerciseName name of the exercise
     * @param exerciseDescription description of the exercise
     * @param exerciseType type of the exercise
     * @param series number of series of the exercise in the program
     * @param pauseTime pauseTime between series of the exercise in the program
     * @param typeSpecificParameter value of the type specific parameter of the exercise in the program
     */
    public void updateExerciseLabels(String exerciseName, String exerciseDescription, ExerciseType exerciseType, int series, int pauseTime, int typeSpecificParameter) {
        ongoingExerciseNameLabel.setText(exerciseName);
        ongoingExerciseDescriptionLabel.setText(exerciseDescription);

        String seriesText = series == 1 ? ViewConstants.SINGULAR_SERIES_TEXT : ViewConstants.PLURAL_SERIES_TEXT;
        String instructionsText = getInstructionsText(exerciseType, typeSpecificParameter);
        ongoingExerciseInstructionsLabel.setText(String.format(ViewConstants.INSTRUCTIONS_TEXT_FORMAT, series, seriesText, typeSpecificParameter, instructionsText));
        numberOfRemainingSeriesLabel.setText(String.format(ViewConstants.DIGIT_SPACE_STRING_FORMAT, series, seriesText));

        String pauseText = pauseTime == 1 ? ViewConstants.SINGULAR_TIME_MEASUREMENT_UNIT : ViewConstants.PLURAL_TIME_MEASUREMENT_UNIT;
        ongoingExerciseRestingTimeLabel.setText(String.format(ViewConstants.DIGIT_SPACE_STRING_FORMAT, pauseTime, pauseText));

        setDurationExerciseControlsVisibility(exerciseType == ExerciseType.DURATION);

        boolean shouldHideButton = series <= 1 || pauseTime == 0;
        startExerciseBreakButton.setVisible(!shouldHideButton);
    }

    /**
     * Sets the visibility of the duration exercise controls.
     *
     * @param visible A boolean indicating whether the duration exercise controls should be visible.
     */
    private void setDurationExerciseControlsVisibility(boolean visible) {
        ongoingExerciseTimeLabel.setVisible(visible);
        startDurationExerciseButton.setVisible(visible);
    }

    /**
     * Returns the instructions text for the given exercise in program.
     *
     * @param exerciseType The exercise type.
     * @param typeSpecificParameter The type specific parameter.
     * @return The instructions text.
     */
    private String getInstructionsText(ExerciseType exerciseType, int typeSpecificParameter) {
        String instructionsText;
        boolean isSingular = typeSpecificParameter == 1;
        switch (exerciseType) {
            case REPETITIONS ->
                    instructionsText = isSingular ? ViewConstants.SINGULAR_REPETITIONS_TEXT : ViewConstants.PLURAL_REPETITIONS_TEXT;
            case DISTANCE ->
                    instructionsText = isSingular ? ViewConstants.SINGULAR_MEASUREMENT_UNIT : ViewConstants.PLURAL_MEASUREMENT_UNIT;
            case DURATION ->
                    instructionsText = isSingular ? ViewConstants.SINGULAR_TIME_MEASUREMENT_UNIT : ViewConstants.PLURAL_TIME_MEASUREMENT_UNIT;
            default -> instructionsText = "";
        }
        return instructionsText;
    }

    /**
     * Updates the "Next Exercise" button with the given parameters.
     *
     * @param isLastExercise A boolean indicating whether the current exercise is the last exercise.
     * @param isPause A boolean indicating whether the current exercise is a pause.
     */
    public void updateNextExerciseButton(boolean isLastExercise, boolean isPause) {
        if (isLastExercise) {
            nextExerciseButton.setText(ViewConstants.LAST_EXERCISE_BUTTON_TEXT);
        } else {
            nextExerciseButton.setText(isPause ? ViewConstants.SKIP_EXERCISE_BUTTON_TEXT : ViewConstants.NEXT_EXERCISE_BUTTON_TEXT);
        }
    }

    /**
     * Handles the end of an exercise break countdown.
     *
     * @param remainingSeries The number of remaining series.
     * @param isDuration A boolean indicating whether the exercise is a duration exercise.
     */
    public void onExerciseBreakCountdownEnd(int remainingSeries, boolean isDuration) {
        setBreakTimerVisibility(false);
        String seriesText = remainingSeries == 1 ? ViewConstants.SINGULAR_SERIES_TEXT : ViewConstants.PLURAL_SERIES_TEXT;
        numberOfRemainingSeriesLabel.setText(String.format(ViewConstants.DIGIT_SPACE_STRING_FORMAT, remainingSeries, seriesText));
        startExerciseBreakButton.setVisible(remainingSeries != 1);
        if (isDuration) {
            startDurationExerciseButton.setVisible(true);
        }
    }

    /**
     * Sets the visibility of the break timer.
     *
     * @param visible A boolean indicating whether the break timer should be visible.
     */
    private void setBreakTimerVisibility(boolean visible) {
        breakTimerLabel.setVisible(visible);
        breakTimerInfoLabel.setVisible(visible);
    }

    /**
     * Handles the end of a duration exercise countdown.
     *
     * @param remainingSeries The number of remaining series.
     */
    public void onDurationExerciseCountdownEnd(int remainingSeries) {
        startExerciseBreakButton.setVisible(remainingSeries != 1);
        ongoingExerciseRemainingTimeLabel.setVisible(false);
    }

    /**
     * Updates the progress bar with the given progress.
     *
     * @param previousProgress The previous progress.
     * @param currentProgress  The current progress.
     */
    public void updateProgressBar(double previousProgress, double currentProgress) {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(trainingProgressBar.progressProperty(), previousProgress)),
                new KeyFrame(Duration.seconds(0.7), new KeyValue(trainingProgressBar.progressProperty(), currentProgress, Interpolator.EASE_BOTH)) // Transition vers l'étape suivante, par exemple +0.2
        );
        timeline.play();
    }

    /**
     * Updates the next exercise label with the given next exercise name.
     *
     * @param nextExerciseName The next exercise name to be used to update the label.
     */
    public void updateNextExerciseLabel(String nextExerciseName) {
        String nextExerciseLabelText = nextExerciseName == null ? "" : String.format(ViewConstants.NEXT_EXERCISE_LABEL_FORMAT, nextExerciseName);
        nextExerciseLabel.setText(nextExerciseLabelText);
    }

    /**
     * Updates the training progress label with the given progress.
     *
     * @param progress The progress to be used to update the label.
     */
    public void updateTrainingProgressLabel(String progress) {
        trainingProgressLabel.setText(progress);
    }

    public void changeTimerLabelColor(boolean isSeriesBreak, ExerciseType exerciseType) {
        Label timerLabel = getTimerLabelBasedOnPage(isSeriesBreak, exerciseType);
        timerLabel.setStyle("-fx-text-fill: #ff0000;");

    }

    public void resetTimerLabelColor(boolean isSeriesBreak, ExerciseType exerciseType) {
        Label timerLabel = getTimerLabelBasedOnPage(isSeriesBreak, exerciseType);
        timerLabel.setStyle("-fx-text-fill: #ffffff;");
    }

    private Label getTimerLabelBasedOnPage(boolean isSeriesBreak, ExerciseType exerciseType) {
        Label timerLabel;
        if (exerciseType == ExerciseType.PAUSE) {
            timerLabel = pauseTimer;
        } else if (isSeriesBreak) {
            timerLabel = breakTimerLabel;
        } else {
            timerLabel = ongoingExerciseRemainingTimeLabel;
        }
        return timerLabel;
    }
}