package ulb.models.forms.exercises;

import com.fasterxml.jackson.annotation.JsonIgnore;
import ulb.models.ModelConstants;
import ulb.models.exceptions.invalidfields.InvalidCategoryException;
import ulb.models.exceptions.invalidfields.InvalidExerciseTypeException;
import ulb.models.exceptions.invalidfields.InvalidMuscleSelectionException;
import ulb.models.forms.common.Form;
import ulb.models.forms.common.ValidationResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * The ExerciseForm class extends the Form class and represents a form for exercises.
 * It contains a list of muscles involved in the exercise.
 */
public class ExerciseForm extends Form {
    // List of muscles involved in the exercise
    private final List<String> muscles;
    // List of existing categories
    @JsonIgnore
    private List<String> existingCategories;
    // The category of the form
    private String category;
    private ExerciseType exerciseType;

    /**
     * Constructor for ExerciseForm.
     * Initializes the list of muscles.
     */
    public ExerciseForm() {
        muscles = new ArrayList<>();
    }

    /**
     * Constructor for ExerciseForm.
     * Initializes the name, description, a list of muscles, the exercise type and the category.
     * It is used by tests.
     *
     * @param name        the name of the exercise.
     * @param description the description of the exercise.
     * @param difficulty  the difficulty level of the exercise.
     * @param exerciseType the type of the exercise.
     * @param category the category of the exercise.
     */
    public ExerciseForm(String name, String description, int difficulty, ExerciseType exerciseType, String category) {
        super(name, description, difficulty);
        setExerciseType(exerciseType);
        muscles = new ArrayList<>();
        this.category = category;
    }

    /**
     * Constructor for ExerciseForm.
     * Initializes the name, description, difficulty, exercise type, category, and list of muscles.
     *
     * @param name         the name of the exercise.
     * @param description  the description of the exercise.
     * @param difficulty   the difficulty level of the exercise.
     * @param exerciseType the type of the exercise.
     * @param category     the category of the exercise.
     * @param muscles      the list of muscles involved in the exercise.
     */
    public ExerciseForm(String name, String description, int difficulty, ExerciseType exerciseType, String category, List<String> muscles) {
        super(name, description, difficulty);
        setExerciseType(exerciseType);
        this.category = category;
        this.muscles = muscles;
    }


    /**
     * Adds a muscle to the list of muscles.
     *
     * @param muscle the muscle to be added.
     */
    public void addMuscle(String muscle) {
        muscles.add(muscle);
    }

    /**
     * Removes a muscle from the list of muscles.
     *
     * @param muscle the muscle to be removed.
     */
    public void removeMuscle(String muscle) {
        muscles.remove(muscle);
    }

    /**
     * Returns the list of muscles.
     *
     * @return the list of muscles.
     */
    public List<String> getMuscles() {
        return muscles;
    }

    /**
     * Returns the exercise type.
     *
     * @return the exercise type.
     */
    public ExerciseType getExerciseType() {
        return exerciseType;
    }

    /**
     * Sets the exercise type.
     *
     * @param exerciseType the exercise type to be set.
     */
    public void setExerciseType(ExerciseType exerciseType) {
        this.exerciseType = exerciseType;
    }

    /**
     * Checks if this ExerciseForm is equal to another object.
     * The two objects are equal if they are both ExerciseForms, their superclasses are equal, their lists of muscles are equal,
     * their exercise types are equal, and their categories are equal.
     *
     * @param obj the object to be compared with this ExerciseForm.
     * @return true if the two objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof ExerciseForm e2) {
            ArrayList<String> copiedMuscles1 = new ArrayList<>(muscles);
            ArrayList<String> copiedMuscles2 = new ArrayList<>(e2.muscles);
            copiedMuscles1.sort(String::compareTo);
            copiedMuscles2.sort(String::compareTo);

            return super.equals(e2) && copiedMuscles1.equals(copiedMuscles2) &&
                    getExerciseType() == e2.getExerciseType() &&
                    Objects.equals(getCategory(), e2.getCategory());
        }
        return false;
    }

    /**
     * Get the category of the form.
     *
     * @return the category of the form.
     */
    public String getCategory() {
        return category;
    }
    /**
     * Set the category of the form.
     *
     * @param category the new difficulty of the form.
     */
    public void setCategory(String category){
        this.category = category;
    }

    /**
     * Checks if the form is valid.
     *
     * @return the result of the validation.
     */
    @Override
    public ValidationResult validate() {
        ValidationResult result = super.validate();
        areMusclesValid(result);
        isExerciseTypeValid(result);
        isCategoryValid(result);
        return result;
    }

    /**
     * Checks if the list of muscles is valid.
     *
     * @param validationResult the result of the validation.
     */
    @JsonIgnore
    private void areMusclesValid(ValidationResult validationResult) {
        if (getMuscles().isEmpty()) {
            validationResult.addException(new InvalidMuscleSelectionException());
        }
    }

    /**
     * Checks if the exercise type is valid.
     *
     * @param validationResult the result of the validation.
     */
    private void isExerciseTypeValid(ValidationResult validationResult) {
        if (getExerciseType() == null) {
            validationResult.addException(new InvalidExerciseTypeException());
        }
    }

    /**
     * Validates the tag of the form.
     *
     * @param validationResult the result of the validation.
     */
    @JsonIgnore
    private void isCategoryValid(ValidationResult validationResult) {
        if (getCategory() == null || (!getCategory().isEmpty() && !getExistingCategories().contains(category))) {
            validationResult.addException(new InvalidCategoryException(ModelConstants.NON_EXISTENT_CATEGORY_EXCEPTION_MESSAGE));
        }
    }

    /**
     * Sets the list of existing categories.
     *
     * @param existingCategories the list of existing categories.
     */
    @JsonIgnore
    public void setExistingCategories(List<String> existingCategories) {
        this.existingCategories = existingCategories;
    }

    /**
     * Returns the list of existing categories.
     *
     * @return the list of existing categories.
     */
    @JsonIgnore
    public List<String> getExistingCategories() {
        return existingCategories;
    }
}

