package ulb.views.forms.programs.listeners;

import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.exercises.ExerciseType;
import ulb.views.forms.FormListener;

import java.util.List;

/**
 * The ProgramFormListener interface extends the FormListener interface and provides methods for handling actions related to a program form.
 * It is used in the context of a program form, where each program can have multiple exercises associated with it.
 */
public interface ProgramFormListener extends FormListener {

    /**
     * Adds an exercise to the program.
     *
     * @param exerciseToBeAddedIndex The index of the exercise to be added.
     * @param placedExerciseIndex    The index of the exercise in the program where the new exercise will be added.
     */
    void addExerciseInProgram(int exerciseToBeAddedIndex, int placedExerciseIndex);

    /**
     * Switches the position of two exercises in the program.
     *
     * @param exercisePosition The position of the exercise to be moved.
     * @param newPosition      The new position of the exercise.
     */
    void switchExercisePositionInProgram(int exercisePosition, int newPosition);

    /**
     * Removes an exercise from the program.
     *
     * @param exerciseIndex The index of the exercise to be removed.
     */
    void removeExerciseInProgram(int exerciseIndex);

    /**
     * Modifies an exercise in the program.
     *
     * @param index             The index of the exercise to be modified.
     * @param specificParameter The specific parameter to be modified.
     * @param pauseTime         The pause time of the exercise.
     * @param series            The series of the exercise.
     */
    void modifyExerciseInProgram(int index, String specificParameter, String pauseTime, String series);

    /**
     * Returns the exercise in the program at the specified index.
     *
     * @param exerciseIndex The index of the exercise in the program.
     * @return The exercise in the program at the specified index.
     */
    ExerciseInProgram getExerciseInProgram(int exerciseIndex);

    /**
     * Returns if the exercise with the specified name is in the program.
     *
     * @param exerciseName The name of the exercise.
     * @return True if the exercise is in the program, false otherwise.
     */
    boolean hasExercise(String exerciseName);

    /**
     * Returns the list of variants names of the exercise with the specified name.
     *
     * @param exerciseName The name of the exercise.
     * @return The list of variants of the exercise with the specified name.
     */

    List<String> getVariantNames(String exerciseName);
    /**
     * Returns the exercise type of the exercise with the specified ID.
     *
     * @param exerciseId The ID of the exercise.
     * @return The exercise type of the exercise with the specified ID.
     */
    ExerciseType getExerciseType(String exerciseId);
}