package ulb.models.services.implementations;

import ulb.models.exceptions.database.*;
import ulb.models.exceptions.database.categories.CategoryReadException;
import ulb.models.exceptions.database.categories.CategoryWriteException;
import ulb.models.exceptions.database.categories.VariantsReadException;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.exceptions.database.forms.FormReadException;
import ulb.models.exceptions.database.muscles.MusclesReadException;
import ulb.models.exceptions.database.muscles.MusclesWriteException;
import ulb.models.forms.common.ValidationResult;
import ulb.models.forms.exercises.ExerciseForm;
import ulb.models.forms.exercises.ExerciseType;
import ulb.models.forms.exercises.PauseExercise;
import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.repositories.interfaces.IExerciseFormRepository;
import ulb.models.services.interfaces.IExerciseFormService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * Service class for ExerciseForm model.
 */
public class ExerciseFormService implements IExerciseFormService {

    private final IExerciseFormRepository repository;

    /**
     * Constructor for ExerciseFormService.
     *
     * @param repository Repository for ExerciseForm model.
     */
    public ExerciseFormService(IExerciseFormRepository repository) {
        this.repository = repository;
    }

    /**
     * Get an ExerciseForm by its id.
     *
     * @param id The id of the ExerciseForm.
     * @return ExerciseForm with the given id.
     * @throws FormNotFoundException If the ExerciseForm with the given id is not found.
     */
    @Override
    public ExerciseForm getExerciseFormById(String id) throws FormNotFoundException {
        if (Objects.equals(id, "0")) {
            return new PauseExercise();
        }
        return repository.findById(id);
    }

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
    @Override
    public ValidationResult createExerciseForm(String name, String description, int difficulty, ExerciseType exerciseType, String category, List<String> muscles) throws DatabaseAccessException {
        ExerciseForm exerciseForm = new ExerciseForm(name, description, difficulty, exerciseType, category, muscles);
        exerciseForm.setExistingCategories(readCategories());
        ValidationResult result = exerciseForm.validate();
        if (result.isValid()) {
            repository.save(exerciseForm);
            category = category.isEmpty() ? exerciseForm.getName() : category;
            updateCategory(category, exerciseForm.getId());
        }
        return result;
    }

    /**
     * Read all ExerciseForms from the repository.
     *
     * @return List of all ExerciseForms.
     * @throws FormReadException If the ExerciseForms could not be read.
     */
    @Override
    public List<ExerciseForm> readExerciseForms() throws FormReadException {
        return repository.readAll();
    }

    /**
     * Read all the IDs from the ExerciseForms in the repository.
     *
     * @return List of all ExerciseForms IDs.
     * @throws FormReadException If the ExerciseForms could not be read.
     */
    @Override
    public List<String> readExerciseFormsIds() throws FormReadException {
        List<ExerciseForm> exerciseForms= readExerciseForms();
        List<String> exerciseFormsIds = new ArrayList<>();
        for (ExerciseForm exerciseForm : exerciseForms){
            exerciseFormsIds.add(exerciseForm.getId());
        }
        return exerciseFormsIds;
    }

    /**
     * Read the muscles from the database.
     *
     * @return List of muscles.
     * @throws MusclesReadException If the muscles could not be read.
     */
    @Override
    public List<String> readMuscles() throws MusclesReadException {
        return repository.readMuscles();
    }

    /**
     * Save a new muscle to the database.
     *
     * @param muscle Muscle to save.
     * @return List of muscles.
     * @throws MusclesReadException If the muscles could not be read.
     * @throws MusclesWriteException If the muscles could not be written.
     */
    @Override
    public List<String> saveNewMuscle(String muscle) throws MusclesReadException, MusclesWriteException {
        List<String> muscles = new ArrayList<>(readMuscles());
        addElementIfNotPresent(muscle, muscles);
        repository.writeMuscles(muscles);
        return List.copyOf(muscles);
    }

    /**
     * Update the variants of a category.
     * If the category does not exist, it will be created.
     *
     * @param category Category to update.
     * @param variantId Variant to add to the category.
     * @throws VariantsReadException If the variants could not be read.
     * @throws CategoryWriteException If the category could not be written.
     * @throws CategoryReadException If the category could not be read.
     */
    @Override
    public void updateCategory(String category, String variantId) throws VariantsReadException, CategoryWriteException, CategoryReadException {
        if (readCategories().contains(category)) {
            repository.updateCategory(category, variantId);
        } else {
            saveNewCategory(category);
        }
    }

    /**
     * Save a new category to the database.
     *
     * @param category Category to save.
     * @throws CategoryWriteException If the categories could not be written.
     */
    private void saveNewCategory(String category) throws CategoryWriteException {
        repository.writeCategory(category, new ArrayList<>());
    }

    /**
     * Read all categories from the database.
     *
     * @return List of categories.
     * @throws CategoryReadException If the categories could not be read.
     */
    @Override
    public List<String> readCategories() throws CategoryReadException {
        return repository.readCategories();
    }

    /**
     * Read all variants of a category.
     *
     * @param category Category to read.
     * @return List of variants.
     * @throws VariantsReadException If the variants could not be read.
     */
    @Override
    public List<String> readCategoryVariants(String category) throws VariantsReadException {
        return repository.readVariants(category);
    }

    /**
     * Create an ExerciseInProgram object.
     *
     * @param exerciseToBeAddedIndex The index of the exerciseForm in the list of exercises.
     * @return The created ExerciseInProgram object.
     * @throws FormReadException If the ExerciseForms could not be read.
     * @throws VariantsReadException If the variants could not be read.
     * @throws FormNotFoundException If the exercise type with the given id is not found.
     */
    @Override
    public ExerciseInProgram createExerciseInProgram(int exerciseToBeAddedIndex) throws FormReadException, VariantsReadException, FormNotFoundException {
        List<Integer> exercisesIndex = getExercisesIndex();
        ExerciseForm baseExercise = exerciseToBeAddedIndex == -1 ? new PauseExercise() : readExerciseForms().get(exercisesIndex.get(exerciseToBeAddedIndex));  // -1 is the index for a pause exercise
        return new ExerciseInProgram(baseExercise.getId(), 0, 0, 1);
    }

    /**
     * Create a list with the correct order of index after reuniting exercises from the same category together
     *
     * @return the list containing the index of the sorted exercises
     * @throws FormReadException     If the ExerciseForms could not be read.
     * @throws VariantsReadException If the variants could not be read.
     * @throws FormNotFoundException If the exercise type with the given id is not found.
     */
    private List<Integer> getExercisesIndex() throws FormReadException, VariantsReadException, FormNotFoundException {
        List<Integer> exercisesIndex = new ArrayList<>();
        List<ExerciseForm> exerciseForms = readExerciseForms();
        for (ExerciseForm exerciseForm : exerciseForms){
            if (exerciseForm.getCategory().isEmpty()){
                exercisesIndex.add(exerciseForms.indexOf(exerciseForm));
                List<String> variants = readCategoryVariants(exerciseForm.getName());
                if (!variants.isEmpty()){
                    for (String variant : variants){
                        exercisesIndex.add(exerciseForms.indexOf(getExerciseFormById(variant)));
                    }
                }
            }
        }
        return exercisesIndex;
    }

    /**
     * Get the exercise name by id.
     *
     * @param id ID of the exercise form.
     * @return The exercise name with the given id.
     * @throws FormNotFoundException If the exercise type with the given id is not found.
     */
    @Override
    public String getExerciseNameById(String id) throws FormNotFoundException {
        return getExerciseFormById(id).getName();
    }

    /**
     * Get the exercise type by id.
     *
     * @param id ID of the exercise type.
     * @return The exercise type with the given id.
     * @throws FormNotFoundException If the exercise type with the given id is not found.
     */
    @Override
    public ExerciseType getExerciseTypeById(String id) throws FormNotFoundException {
        return getExerciseFormById(id).getExerciseType();
    }

    /**
     * Returns true if the exercise has variants.
     *
     * @param formId The id of the exercise form.
     * @return True if the exercise has variants.
     */
    @Override
    public boolean exerciseHasVariants(String formId) {
        try {
            return !readCategoryVariants(getExerciseNameById(formId)).isEmpty();
        } catch (VariantsReadException | FormNotFoundException e) {
            return false;
        }
    }

    /**
     * Returns true if the exercise is a generic exercise.
     *
     * @param exerciseId The id of the exercise.
     * @return True if the exercise is a generic exercise.
     */
    @Override
    public boolean isGenericExercise(String exerciseId) throws FormNotFoundException {
        return getExerciseFormById(exerciseId).getCategory().isEmpty();
    }


    /**
     * Add element to list if not present.
     * Sort the list after adding the element.
     * The element will be capitalized.
     *
     * @param element Element to add.
     * @param list List to add the element to.
     */
    private void addElementIfNotPresent(String element, List<String> list) {
        element = element.substring(0, 1).toUpperCase() + element.substring(1).toLowerCase();
        if (!list.contains(element)) {
            list.add(element);
            list.sort(Comparator.naturalOrder());
        }
    }


}
