package ulb.views.specific.trainingview;


/**
 * The TrainingListener interface provides methods for handling actions related to a training session.
 * It is used in the context of a training session, where each session can have multiple exercises and breaks.
 */
public interface TrainingListener {

    /**
     * Handles the action of clicking the "Next Exercise" button.
     *
     */
    void handleNextExerciseButtonClick();

    /**
     * Handles the action of clicking the "Back Home" button.
     *
     */
    void handleBackHomeClick();

    /**
     * Handles the action of clicking the "Start Timer" button in a duration exercise.
     * This method should start a timer for the current exercise.
     */
    void handleStartTimerClick();

    /**
     * Handles the action of clicking the "Start Exercise Break" button.
     */
    void handleStartExerciseBreakClick();
}