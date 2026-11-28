package ulb.models.forms.programs;

import ulb.models.exceptions.invalidfields.InvalidExerciseSelectionException;
import ulb.models.forms.common.Form;
import ulb.models.forms.common.ValidationResult;

import java.util.ArrayList;
import java.util.List;

/**
 * The ProgramForm class extends the Form class and represents a form for programs.
 * It contains a list of exercises, pause time and repetitions for each exercise.
 */
public class ProgramForm extends Form {
    // List of exercises in the program
    private final List<ExerciseInProgram> exercises = new ArrayList<>();

    /**
     * Constructor for ProgramForm.
     * Initializes the list of exercises.
     */
    public ProgramForm() {
        setExercises(new ArrayList<>());
    }


    /**
     * Constructor for ProgramForm.
     * Initializes the name, description, difficulty and list of exercises.
     *
     * @param name               the name of the program.
     * @param description        the description of the program.
     * @param difficulty         the difficulty level of the program.
     * @param exercisesInProgram the list of exercises in the program.
     */
    public ProgramForm(String name, String description, int difficulty, List<ExerciseInProgram> exercisesInProgram) {
        super(name, description, difficulty);
        setExercises(exercisesInProgram);
        setId();
    }

    /**
     * Sets the list of exercises in the program.
     *
     * @param exercises the list of exercises to be set.
     */
    public void setExercises(List<ExerciseInProgram> exercises) {
        this.exercises.clear();
        this.exercises.addAll(exercises);
    }

    /**
     * Adds an exercise to the list of exercises.
     *
     * @param exercise the exercise to be added.
     */
    public void addExercise(ExerciseInProgram exercise) {
        exercises.add(exercise);
    }

    /**
     * Removes an exercise from the list of exercises.
     *
     * @param exercise the exercise to be removed.
     */
    public void removeExercise(ExerciseInProgram exercise) {
        exercises.remove(exercise);
    }

    /**
     * Returns the list of exercises in the program.
     *
     * @return the list of exercises in the program.
     */
    public List<ExerciseInProgram> getExercises() {
        return this.exercises;
    }

    /**
     * Checks if the list of exercises is valid.
     *
     * @param validationResult the result of the validation.
     */
    private void areExercisesValid(ValidationResult validationResult) {
        if (getExercises().isEmpty()) {
            validationResult.addException(new InvalidExerciseSelectionException());
        }
    }

    /**
     * Validates the ProgramForm.
     *
     * @return the result of the validation.
     */
    @Override
    public ValidationResult validate() {
        ValidationResult result = super.validate();
        areExercisesValid(result);
        return result;
    }

    /**
     * Checks if this ProgramForm is equal to another object.
     * The two objects are equal if they are both ProgramForms, their superclasses are equal, and their lists of exercises are equal.
     *
     * @param obj the object to be compared with this ProgramForm.
     * @return true if the two objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof ProgramForm p2) {
            ArrayList<ExerciseInProgram> copiedExercises1 = new ArrayList<>(getExercises());
            ArrayList<ExerciseInProgram> copiedExercises2 = new ArrayList<>(p2.getExercises());
            copiedExercises1.sort(ExerciseInProgram::compareTo);
            copiedExercises2.sort(ExerciseInProgram::compareTo);
            return super.equals(p2) && copiedExercises1.equals(copiedExercises2);
        }
        return false;
    }
}