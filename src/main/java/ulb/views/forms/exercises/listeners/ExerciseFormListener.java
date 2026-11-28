package ulb.views.forms.exercises.listeners;


import ulb.views.forms.FormListener;

/**
 * The ExerciseFormListener interface extends the FormListener interface and provides methods for handling muscle-related actions in an exercise form.
 * It is used in the context of an exercise form, where each exercise can have multiple muscles associated with it.
 */
public interface ExerciseFormListener extends FormListener {

    /**
     * Handles the action of clicking a muscle button in the UI.
     *
     * @param text The text of the muscle button that was clicked.
     */
    void handleMuscleButtonClick(String text);

    /**
     * Handles the action of adding a muscle to an exercise.
     *
     * @param text The text of the muscle to be added.
     */
    void onMuscleAdded(String text);
}