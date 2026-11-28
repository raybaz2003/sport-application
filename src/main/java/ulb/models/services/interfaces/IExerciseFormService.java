package ulb.models.services.interfaces;

import ulb.models.forms.exercises.ExerciseForm;
import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.exercises.ExerciseType;
import ulb.models.forms.common.ValidationResult;
import ulb.models.exceptions.database.*;
import ulb.models.exceptions.database.categories.CategoryReadException;
import ulb.models.exceptions.database.categories.CategoryWriteException;
import ulb.models.exceptions.database.categories.VariantsReadException;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.exceptions.database.forms.FormReadException;
import ulb.models.exceptions.database.muscles.MusclesReadException;
import ulb.models.exceptions.database.muscles.MusclesWriteException;

import java.util.List;

/**
 * This interface represents the service layer for the ExerciseForm model.
 */
public interface IExerciseFormService {

    /**
     * Get an ExerciseForm by its id.
     *
     * @param id The id of the ExerciseForm.
     * @return ExerciseForm with the given id.
     * @throws FormNotFoundException If the ExerciseForm with the given id is not found.
     */
    ExerciseForm getExerciseFormById(String id) throws FormNotFoundException;

    /**
     * Creates a new ExerciseForm, checks its validity, saves it to the database if valid, and returns the validation result.
     *
     * @param name the name of the exercise.
     * @param description the description of the exercise.
     * @param difficulty the difficulty level of the exercise.
     * @param exerciseType the type of the exercise.
     * @param category the category of the exercise.
     * @param muscles the muscles involved in the exercise.
     * @return the validation result.
     * @throws DatabaseAccessException if an error occurs while accessing the database.
     */
    ValidationResult createExerciseForm(String name, String description, int difficulty, ExerciseType exerciseType, String category, List<String> muscles) throws DatabaseAccessException;

    /**
     * Read all ExerciseForms from the repository.
     *
     * @return List of all ExerciseForms.
     * @throws FormReadException If the ExerciseForms could not be read.
     */
    List<ExerciseForm> readExerciseForms() throws FormReadException;

    /**
     * Read all the IDs from the ExerciseForms in the repository.
     *
     * @return List of all ExerciseForms IDs.
     * @throws FormReadException If the ExerciseForms could not be read.
     */
    List<String> readExerciseFormsIds() throws FormReadException;

    /**
     * Read the muscles from the database.
     *
     * @return List of muscles.
     * @throws MusclesReadException If the muscles could not be read.
     */
    List<String> readMuscles() throws MusclesReadException;

    /**
     * Save a new muscle to the database.
     *
     * @param muscle Muscle to save.
     * @return List of muscles.
     * @throws MusclesReadException  If the muscles could not be read.
     * @throws MusclesWriteException If the muscles could not be written.
     */
    List<String> saveNewMuscle(String muscle) throws MusclesReadException, MusclesWriteException;

    /**
     * Update the variant of a category.
     * If the category does not exist, it will be created.
     *
     * @param category  Category to update.
     * @param variantId Variant to add to the category.
     * @throws VariantsReadException  If the variants could not be read.
     * @throws CategoryWriteException If the category could not be written.
     * @throws CategoryReadException  If the category could not be read.
     */
    void updateCategory(String category, String variantId) throws VariantsReadException, CategoryWriteException, CategoryReadException;

    /**
     * Read all categories from the database.
     *
     * @return List of categories.
     * @throws CategoryReadException If the categories could not be read.
     */
    List<String> readCategories() throws CategoryReadException;

    /**
     * Read all variants of a category.
     *
     * @param category Category to read.
     * @return List of variants.
     * @throws VariantsReadException If the variants could not be read.
     */
    List<String> readCategoryVariants(String category) throws VariantsReadException;

    /**
     * Create an ExerciseInProgram object.
     *
     * @param exerciseToBeAddedIndex The index of the exerciseForm in the list of exercises.
     * @return The created ExerciseInProgram object.
     * @throws FormReadException If the ExerciseInProgram could not be created.
     * @throws VariantsReadException If the variants could not be read.
     * @throws FormNotFoundException If the exercise type with the given id is not found.
     */
    ExerciseInProgram createExerciseInProgram(int exerciseToBeAddedIndex) throws FormReadException, VariantsReadException, FormNotFoundException;

    /**
     * Get the exercise name by id.
     *
     * @param id ID of the exercise form.
     * @return The exercise name with the given id.
     * @throws FormNotFoundException If the exercise type with the given id is not found.
     */
    String getExerciseNameById(String id) throws FormNotFoundException;

    /**
     * Get the exercise type by id.
     *
     * @param id ID of the exercise type.
     * @return The exercise type with the given id.
     * @throws FormNotFoundException If the exercise type with the given id is not found.
     */
    ExerciseType getExerciseTypeById(String id) throws FormNotFoundException;

    /**
     * Returns true if the exercise has variants.
     *
     * @param formId The id of the exercise form.
     * @return True if the exercise has variants.
     */
    boolean exerciseHasVariants(String formId);

    /**
     * Returns true if the exercise is a generic exercise.
     *
     * @param exerciseId The id of the exercise.
     * @return True if the exercise is a generic exercise.
     */
    boolean isGenericExercise(String exerciseId) throws FormNotFoundException;
}
