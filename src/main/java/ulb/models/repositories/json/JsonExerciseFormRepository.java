package ulb.models.repositories.json;

import com.fasterxml.jackson.databind.type.TypeFactory;
import ulb.models.forms.exercises.ExerciseForm;
import ulb.models.ModelConstants;
import ulb.models.forms.common.NameLabel;
import ulb.models.exceptions.database.*;
import ulb.models.exceptions.database.categories.CategoryReadException;
import ulb.models.exceptions.database.categories.CategoryWriteException;
import ulb.models.exceptions.database.categories.VariantsReadException;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.exceptions.database.forms.FormReadException;
import ulb.models.exceptions.database.forms.FormSaveException;
import ulb.models.exceptions.database.muscles.MusclesReadException;
import ulb.models.exceptions.database.muscles.MusclesWriteException;
import ulb.models.repositories.interfaces.IExerciseFormRepository;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * A repository for exercise forms that reads and writes exercise forms to and from json files.
 */
public class JsonExerciseFormRepository extends JsonFormRepository implements IExerciseFormRepository {

    private final File exerciseFormDirectory;
    private final File muscleFile;
    private final File categoriesDirectory;

    /**
     * Constructs a JsonExerciseFormRepository.
     *
     * @throws InvalidFileException If an invalid file is encountered.
     */
    public JsonExerciseFormRepository() throws InvalidFileException {
        this.exerciseFormDirectory = jsonUtilities.openDirectory(ModelConstants.DEFAULT_USER_RESOURCES_ROOT_PATH + NameLabel.EXERCISE.getId());
        this.muscleFile = jsonUtilities.openFile(ModelConstants.DEFAULT_USER_RESOURCES_ROOT_PATH + ModelConstants.MUSCLES_JSON);
        this.categoriesDirectory = jsonUtilities.openDirectory(ModelConstants.DEFAULT_USER_RESOURCES_ROOT_PATH + "categories");
    }

    /**
     * Constructs a JsonExerciseFormRepository with a given path.
     * This is used for testing purposes.
     *
     * @param exerciseDirectoryPath The path to the directory containing the exercise forms.
     * @throws InvalidFileException If an invalid file is encountered.
     */
    public JsonExerciseFormRepository(String exerciseDirectoryPath, String muscleFile, String categoriesFile) throws InvalidFileException {
        this.exerciseFormDirectory = jsonUtilities.openDirectory(exerciseDirectoryPath);
        this.muscleFile = jsonUtilities.openFile(muscleFile);
        this.categoriesDirectory = jsonUtilities.openDirectory(categoriesFile);
    }

    /**
     * Finds an exercise form by its id.
     *
     * @param id The id of the exercise form.
     * @return The exercise form with the given id.
     * @throws FormNotFoundException If the form is not found.
     */
    @Override
    public ExerciseForm findById(String id) throws FormNotFoundException {
        return findFormById(id, exerciseFormDirectory, ExerciseForm.class);
    }

    /**
     * Saves an exercise form in a json file of the same name as the exercise form id.
     *
     * @param exerciseForm The exercise form to be saved.
     * @throws FormSaveException If the form cannot be saved.
     */
    @Override
    public void save(ExerciseForm exerciseForm) throws FormSaveException {
        saveForm(exerciseForm, exerciseFormDirectory);
    }

    /**
     * Reads all exercise forms from the json files in the exercise form directory.
     *
     * @return A list of exercise forms.
     */
    @Override
    public List<ExerciseForm> readAll() throws FormReadException {
        return readAllForms(exerciseFormDirectory, ExerciseForm.class);
    }

    /**
     * Writes the list of muscles to the json file.
     *
     * @param muscles The list of muscles to write.
     * @throws MusclesWriteException If an error occurs while writing the muscles.
     */
    @Override
    public void writeMuscles(List<String> muscles) throws MusclesWriteException {
        try {
            if (muscles != null) {
                objectMapper.writeValue(muscleFile, muscles);
            } else {
                throw new NullPointerException(ModelConstants.NULL_MUSCLES_EXCEPTION_MESSAGE);
            }
        } catch (Exception e) {
            throw new MusclesWriteException(ModelConstants.MUSCLES_WRITE_EXCEPTION_MESSAGE_FORMAT, e);
        }
    }

    /**
     * Reads the list of muscles from the json file.
     *
     * @return A list of muscles.
     * @throws MusclesReadException If an error occurs while reading the muscles.
     */
    @Override
    public List<String> readMuscles() throws MusclesReadException {
        try {
            return List.copyOf(objectMapper.readValue(muscleFile, TypeFactory.defaultInstance().constructCollectionType(List.class, String.class)));
        } catch (Exception e) {
            throw new MusclesReadException(ModelConstants.MUSCLES_READ_EXCEPTION_MESSAGE, e);
        }
    }

    /**
     * Updates the category with the new variant id.
     * If the variant id already exists in the category, it will not be added.
     *
     * @param category The category to update.
     * @param newVariantId The new variant id to add to the category.
     * @throws VariantsReadException If an error occurs while reading the variants.
     * @throws CategoryWriteException If an error occurs while writing the category.
     */
    @Override
    public void updateCategory(String category, String newVariantId) throws VariantsReadException, CategoryWriteException {
        Set<String> variants = new HashSet<>(readVariants(category));
        variants.add(newVariantId);
        writeCategory(category, List.copyOf(variants));
    }

    /**
     * Writes the category with the list of variants.
     *
     * @param category The category to write.
     * @param variants The list of variants to write.
     * @throws CategoryWriteException If an error occurs while writing the category.
     */
    @Override
    public void writeCategory(String category, List<String> variants) throws CategoryWriteException {
        try {
            if (variants != null && category != null) {
                File file = new File(String.format(ModelConstants.FORMS_JSON_FORMAT, categoriesDirectory.getPath(), category));
                objectMapper.writeValue(file, variants);
            } else {
                throw new NullPointerException(ModelConstants.NULL_CATEGORY_EXCEPTION_DEFAULT_MESSAGE);
            }
        } catch (Exception e) {
            throw new CategoryWriteException(String.format(ModelConstants.CATEGORY_WRITE_EXCEPTION_MESSAGE_FORMAT, category), e);
        }
    }

    /**
     * Reads the list of categories from the json files in the categories directory.
     *
     * @return A list of categories.
     * @throws CategoryReadException If an error occurs while reading the categories.
     */
    @Override
    public List<String> readCategories() throws CategoryReadException {
        try {
            List<File> files = jsonUtilities.listJsonFilesInDir(categoriesDirectory);
            List<String> categories = new ArrayList<>();
            for (File file : files) {
                categories.add(file.getName().replace(ModelConstants.JSON_EXTENSION, ""));
            }
            return List.copyOf(categories);
        } catch (Exception e) {
            throw new CategoryReadException(ModelConstants.CATEGORY_READ_EXCEPTION_MESSAGE, e);
        }
    }

    /**
     * Reads the list of variants from the category.
     *
     * @param category The category to read.
     * @return A list of variants ids.
     * @throws VariantsReadException If an error occurs while reading the variants.
     */
    @Override
    public List<String> readVariants(String category) throws VariantsReadException {
        try {
            List<File> files = jsonUtilities.listJsonFilesInDir(categoriesDirectory);
            for (File file : files) {
                if (file.getName().equals(category + ModelConstants.JSON_EXTENSION)) {
                    return List.copyOf(objectMapper.readValue(file, TypeFactory.defaultInstance().constructCollectionType(List.class, String.class)));
                }
            }
        } catch (Exception e) {
            throw new VariantsReadException(String.format(ModelConstants.CATEGORY_READ_EXCEPTION_MESSAGE_FORMAT, category), e);
        }
        throw new VariantsReadException(String.format(ModelConstants.CATEGORY_NOT_FOUND_EXCEPTION_MESSAGE, category));
    }
}
