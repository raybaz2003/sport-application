package ulb.models.repositories.interfaces;

import ulb.models.forms.exercises.ExerciseForm;
import ulb.models.exceptions.database.categories.CategoryReadException;
import ulb.models.exceptions.database.categories.CategoryWriteException;
import ulb.models.exceptions.database.categories.VariantsReadException;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.exceptions.database.forms.FormReadException;
import ulb.models.exceptions.database.forms.FormSaveException;
import ulb.models.exceptions.database.muscles.MusclesReadException;
import ulb.models.exceptions.database.muscles.MusclesWriteException;

import java.util.List;

/**
 * Interface for the exercise form repository.
 */
public interface IExerciseFormRepository {
    /**
     * Finds an exercise form by its id.
     *
     * @param id The id of the exercise form.
     * @return The exercise form with the given id.
     * @throws FormNotFoundException If the form is not found.
     */
    ExerciseForm findById(String id) throws FormNotFoundException;

    /**
     * Saves an exercise form.
     *
     * @param exerciseForm The exercise form to be saved.
     * @throws FormSaveException If an error occurs while saving the exercise form.
     */
    void save(ExerciseForm exerciseForm) throws FormSaveException;

    /**
     * Reads all exercise forms from the database.
     *
     * @return A list of all exercise forms.
     * @throws FormReadException If an error occurs while reading the exercise forms.
     */
    List<ExerciseForm> readAll() throws FormReadException;

    /**
     * Writes the list of muscles to the database.
     *
     * @param muscles The list of muscles to write.
     * @throws MusclesWriteException if an error occurs while writing the muscles.
     */
    void writeMuscles(List<String> muscles) throws MusclesWriteException;

    /**
     * Reads the list of muscles from the database.
     *
     * @return A list of muscles.
     * @throws MusclesReadException if an error occurs while reading the muscles.
     */
    List<String> readMuscles() throws MusclesReadException;

    /**
     * Updates the category by adding a new variant id.
     *
     * @param category The category to update.
     * @param newVariantId The new variant id to add.
     * @throws VariantsReadException if an error occurs while reading the variants.
     * @throws CategoryWriteException if an error occurs while writing the category.
     */
    void updateCategory(String category, String newVariantId) throws VariantsReadException, CategoryWriteException;

    /**
     * Writes the category and its variants to the database.
     *
     * @param category The category to write.
     * @param variants The list of variants to write.
     * @throws CategoryWriteException if an error occurs while writing the category.
     */
    void writeCategory(String category, List<String> variants) throws CategoryWriteException;

    /**
     * Reads the variants of a category from the database.
     *
     * @param category The category to read.
     * @return A list of variants ids
     * @throws VariantsReadException if an error occurs while reading the variants.
     */
    List<String> readVariants(String category) throws VariantsReadException;

    /**
     * Reads the categories from the database.
     *
     * @return A list of categories.
     * @throws CategoryReadException if an error occurs while reading the categories.
     */
    List<String> readCategories() throws CategoryReadException;

}
