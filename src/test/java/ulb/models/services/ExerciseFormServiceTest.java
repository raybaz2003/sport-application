package ulb.models.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ulb.models.forms.exercises.ExerciseForm;
import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.exercises.ExerciseType;
import ulb.models.forms.common.ValidationResult;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.exceptions.database.categories.CategoryReadException;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.exceptions.database.categories.VariantsReadException;
import ulb.models.repositories.json.JsonExerciseFormRepository;
import ulb.models.services.implementations.ExerciseFormService;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static java.lang.Thread.sleep;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.fail;

class ExerciseFormServiceTest {

    Path path1, path2;
    File file1, file2;
    @TempDir
    Path tempDir;
    private ExerciseFormService exerciseFormService;

    @BeforeEach
    void setUp() {
        try {
            path1 = tempDir.resolve("testfile1.json");
            path2 = tempDir.resolve("testfile2.json");
            file1 = path1.toFile();
            file2 = path2.toFile();
            boolean file1Created = file1.createNewFile();
            boolean file2Created = file2.createNewFile();

            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir.toString(), path1.toString(), tempDir.toString()));

            if (!file1Created || !file2Created) {
                throw new IOException("Could not create one or both of the test files");
            }
        } catch (Exception e) {
            fail("Error creating temporary test file in " + this.getClass().getSimpleName(), e);
        }
    }


    private ExerciseForm manuallyWriteDataToTempFile(File file, ExerciseForm data) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonData = objectMapper.writeValueAsString(data);
        Files.write(Paths.get(file.getAbsolutePath()), jsonData.getBytes());
        return data;
    }

    @Test
    void findByIdShouldReturnCorrectDataWhenFileExistsAndIsValid() {
        try {
            ExerciseForm newForm = new ExerciseForm("Name", "Description", 1, ExerciseType.DURATION, "default category");
            ExerciseForm expectedForm = manuallyWriteDataToTempFile(file1, newForm);
            String filenameWithoutExtension = file1.getName().substring(0, file1.getName().lastIndexOf('.'));
            ExerciseForm actualData = exerciseFormService.getExerciseFormById(filenameWithoutExtension);
            assertEquals(expectedForm, actualData);
        } catch (Exception e) {
            fail("Should not throw exception when writing to file", e);
        }
    }

    @Test
    void findByIdShouldThrowFormNotFoundExceptionWhenDataTypeIsNotExerciseForm() {
        try {
            String filenameWithoutExtension = file1.getName().substring(0, file1.getName().lastIndexOf('.'));
            assertThrows(FormNotFoundException.class, () -> exerciseFormService.getExerciseFormById(filenameWithoutExtension));
        } catch (Exception e) {
            fail("Should not throw exception when writing to file", e);
        }
    }

    @Test
    void findByIdThrowsInvalidFileExceptionWhenIdDoesNotExist() {
        assertThrows(FormNotFoundException.class, () -> exerciseFormService.getExerciseFormById("nonexistent"));
    }

    @Test
    void saveShouldWriteExerciseFormToFileWhenExerciseFormIsValid() {
        try {
            List<String> muscles = List.of("Biceps", "Triceps", "Quadriceps");
            // a valid category is required for the form to be valid -> "" is a valid category
            ExerciseForm newForm = new ExerciseForm("Name", "Description", 1, ExerciseType.DURATION, "", muscles);
            ValidationResult result = exerciseFormService.createExerciseForm(newForm.getName(), newForm.getDescription(), newForm.getDifficulty(), newForm.getExerciseType(), newForm.getCategory(), newForm.getMuscles());
            String filenameWithoutExtension = result.getValidatedFormID();
            newForm.setExistingID(filenameWithoutExtension);
            ExerciseForm actualData = exerciseFormService.getExerciseFormById(filenameWithoutExtension);
            assertEquals(newForm, actualData);
        } catch (Exception e) {
            fail("Should not throw exception when saving valid ExerciseForm", e);
        }
    }

    @Test
    void readAndWriteMusclesShouldWorkProperlyWhenDataIsValid() {
        try {
            JsonExerciseFormRepository jsonExerciseFormRepository = new JsonExerciseFormRepository(tempDir.toString(), path1.toString(), tempDir.toString());
            jsonExerciseFormRepository.writeMuscles(new ArrayList<>());
            List<String> muscles = List.of("Biceps");
            exerciseFormService.saveNewMuscle("Biceps");
            List<String> actualData = exerciseFormService.readMuscles();
            assertEquals(muscles, actualData);
        } catch (Exception e) {
            fail("Should not throw exception when writing valid data to file", e);
        }
    }

    @Test
    void readMusclesReturnsEmptyListWhenFileIsEmpty() {
        try {
            JsonExerciseFormRepository jsonExerciseFormRepository = new JsonExerciseFormRepository(tempDir.toString(), path1.toString(), tempDir.toString());
            jsonExerciseFormRepository.writeMuscles(new ArrayList<>());
            List<String> actualMuscles = exerciseFormService.readMuscles();
            assertTrue(actualMuscles.isEmpty());
        } catch (Exception e) {
            fail("Should not throw exception when reading empty file", e);
        }
    }

    @Test
    void addingAMuscleThatAlreadyIsInTheFileShouldNotDuplicateIt() {
        try {
            JsonExerciseFormRepository jsonExerciseFormRepository = new JsonExerciseFormRepository(tempDir.toString(), path1.toString(), tempDir.toString());
            jsonExerciseFormRepository.writeMuscles(new ArrayList<>());
            List<String> muscles = Arrays.asList("Biceps", "Triceps", "Quadriceps");
            exerciseFormService.saveNewMuscle(muscles.getFirst());
            exerciseFormService.saveNewMuscle(muscles.get(1));
            exerciseFormService.saveNewMuscle(muscles.getLast());
            List<String> actualData = exerciseFormService.readMuscles();
            exerciseFormService.saveNewMuscle(muscles.getFirst());
            List<String> actualDataAfterAddingDuplicate = exerciseFormService.readMuscles();
            muscles.sort(Comparator.naturalOrder());
            assertEquals(muscles, actualData);
            assertEquals(actualData, actualDataAfterAddingDuplicate);
        } catch (Exception e) {
            fail("Should not throw exception when adding a muscle that already exists", e);
        }
    }

    @Test
    void readExerciseFormsReturnsAllFormsWhenRepositoryHasData() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));
            List<String> muscles = List.of("Biceps", "Triceps", "Quadriceps");
            ExerciseForm form1 = new ExerciseForm("Form 1", "Description 1", 1, ExerciseType.DURATION, "", muscles);
            ValidationResult result1 = exerciseFormService.createExerciseForm(form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExerciseType(), form1.getCategory(), form1.getMuscles());
            form1.setExistingID(result1.getValidatedFormID());
            sleep(1000);    // Forced delay to ensure that the second form has a different timestamp
            ExerciseForm form2 = new ExerciseForm("Form 2", "Description 2", 2, ExerciseType.DURATION, "", muscles);
            ValidationResult result2 = exerciseFormService.createExerciseForm(form2.getName(), form2.getDescription(), form2.getDifficulty(), form2.getExerciseType(), form2.getCategory(), form2.getMuscles());
            form2.setExistingID(result2.getValidatedFormID());


            List<ExerciseForm> allForms = exerciseFormService.readExerciseForms();

            assertEquals(2, allForms.size());
            assertTrue(allForms.contains(form1));
            assertTrue(allForms.contains(form2));
        } catch (Exception e) {
            fail("Should not throw exception when reading valid ProgramForms", e);
        }
    }

    @Test
    void readProgramFormsReturnsEmptyListWhenRepositoryIsEmpty() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir2.toString()));
            List<ExerciseForm> allForms = exerciseFormService.readExerciseForms();
            assertTrue(allForms.isEmpty());
        } catch (Exception e) {
            fail("Should not throw exception when reading from empty repository", e);
        }
    }

    @Test
    void updateCategoryShouldUpdateExistingCategory() {
        try {
            String existingCategory = "Existing Category";
            String variantId = "Variant 1";
            exerciseFormService.updateCategory(existingCategory, "");
            exerciseFormService.updateCategory(existingCategory, variantId);
            List<String> variants = exerciseFormService.readCategoryVariants(existingCategory);
            assertTrue(variants.contains(variantId));
        } catch (Exception e) {
            fail("Should not throw exception when updating existing category", e);
        }
    }

    @Test
    void updateCategoryShouldCreateNewCategoryWhenCategoryDoesNotExist() {
        try {
            String newCategory = "New Category";
            String variantId = "Variant 1";
            exerciseFormService.updateCategory(newCategory, variantId);
            List<String> categories = exerciseFormService.readCategories();
            assertTrue(categories.contains(newCategory));
        } catch (Exception e) {
            fail("Should not throw exception when creating new category", e);
        }
    }

    @Test
    void readCategoriesReturnsEmptyListWhenNoCategoriesExist() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir2.toString()));
            List<String> categories = exerciseFormService.readCategories();
            assertTrue(categories.isEmpty());
        } catch (Exception e) {
            fail("Should not throw exception when reading categories", e);
        }
    }

    @Test
    void saveNewCategoryShouldCreateNewCategory() {
        try {
            String newCategory = "New Category";
            exerciseFormService.updateCategory(newCategory, "");
            List<String> categories = exerciseFormService.readCategories();
            assertTrue(categories.contains(newCategory));
        } catch (Exception e) {
            fail("Should not throw exception when saving new category", e);
        }
    }

    @Test
    void readCategoryVariantsReturnsEmptyListWhenCategoryHasNoVariants() {
        try {
            String newCategory = "New Category";
            exerciseFormService.updateCategory(newCategory, "");
            List<String> variants = exerciseFormService.readCategoryVariants(newCategory);
            assertTrue(variants.isEmpty());
        } catch (Exception e) {
            fail("Should not throw exception when reading variants of a category", e);
        }
    }

    @Test
    void creatingJsonExerciseFormRepositoryWithDefaultConstructorShouldNotThrowException() {
        assertDoesNotThrow(() -> new JsonExerciseFormRepository());
    }

    @Test
    void readVariantsReturnsCorrectVariantsWhenCategoryExists() {
        try {
            String category = "Existing Category";
            exerciseFormService.updateCategory(category, "");
            List<String> expectedVariants = Arrays.asList("Variant 1", "Variant 2");
            exerciseFormService.updateCategory(category, expectedVariants.getFirst());
            exerciseFormService.updateCategory(category, expectedVariants.getLast());
            List<String> actualVariants = new ArrayList<>(exerciseFormService.readCategoryVariants(category));
            expectedVariants.sort(Comparator.naturalOrder());
            actualVariants.sort(Comparator.naturalOrder());
            assertEquals(expectedVariants, actualVariants);
        } catch (Exception e) {
            fail("Should not throw exception when reading variants of an existing category", e);
        }
    }

    @Test
    void readVariantsThrowsVariantsReadExceptionWhenCategoryDoesNotExist() {
        String nonExistentCategory = "Non Existent Category";
        assertThrows(VariantsReadException.class, () -> exerciseFormService.readCategoryVariants(nonExistentCategory));
    }

    @Test
    void readVariantsThrowsVariantsReadExceptionWhenErrorOccursDuringReading() {
        try {
            String category = "Existing Category";
            exerciseFormService.updateCategory(category, "");
            List<String> variants = Arrays.asList("Variant 1", "Variant 2");
            exerciseFormService.updateCategory(category, variants.getFirst());
            exerciseFormService.updateCategory(category, variants.getLast());

            // Simulate an error during reading by deleting the category file
            File categoryFile = new File(tempDir.toString(), category + ".json");
            assertTrue(categoryFile.delete());
            assertThrows(VariantsReadException.class, () -> exerciseFormService.readCategoryVariants(category));
        } catch (Exception e) {
            fail("Should not throw exception when reading variants of an existing category", e);
        }
    }

    @Test
    void readVariantsShouldThrowVariantsReadExceptionWhenCategoryFileIsFilledWithInvalidData() {
        try {
            String category = "Existing Category";
            exerciseFormService.updateCategory(category, "");
            List<String> variants = Arrays.asList("Variant 1", "Variant 2");
            exerciseFormService.updateCategory(category, variants.getFirst());
            exerciseFormService.updateCategory(category, variants.getLast());

            // Simulate an error during reading by writing invalid data to the category file
            String invalidData = "Invalid Data";
            Files.write(Paths.get(tempDir.toString(), category + ".json"), invalidData.getBytes());
            assertThrows(VariantsReadException.class, () -> exerciseFormService.readCategoryVariants(category));
        } catch (Exception e) {
            fail("Should not throw exception when reading variants of an existing category", e);
        }
    }

    @Test
    void readCategoriesShouldThrowCategoryReadExceptionWhenDirectoryDoesNotExist() {
        try {
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir.toString(), path1.toString(), tempDir.toString()));
            // Delete the directory after passing it to the service
            Files.walk(tempDir)
                    .sorted(Comparator.reverseOrder())
                    .map(Path::toFile)
                    .forEach(File::delete);
            assertThrows(CategoryReadException.class, () -> exerciseFormService.readCategories());
        } catch (Exception e) {
            fail("Should not throw exception when reading categories from a non-existent directory", e);
        }
    }

    @Test
    void createExerciseFormShouldReturnInvalidValidationResultIfExerciseIsInvalid() {
        try {
            ValidationResult result = exerciseFormService.createExerciseForm("", "", 0, ExerciseType.DURATION, "", new ArrayList<>());
            assertFalse(result.isValid());
        } catch (DatabaseAccessException e) {
            fail("Should not throw exception when creating invalid ExerciseForm", e);
        }
    }

    @Test
    void createExerciseFormShouldReturnValidValidationResultIfExerciseIsAVariant() {
        try {
            String category = "Existing Category";
            exerciseFormService.updateCategory(category, "");
            List<String> variants = Arrays.asList("Variant 1", "Variant 2");
            exerciseFormService.updateCategory(category, variants.getFirst());
            exerciseFormService.updateCategory(category, variants.getLast());
            ValidationResult result = exerciseFormService.createExerciseForm("Name", "Description", 1, ExerciseType.DURATION, category, List.of("Biceps"));
            assertTrue(result.isValid());
        } catch (DatabaseAccessException e) {
            fail("Should not throw exception when creating valid ExerciseForm", e);
        }
    }

    @Test
    void readExerciseFormsIdsShouldReturnCorrectIdsWhenRepositoryHasData() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));
            List<String> muscles = List.of("Biceps", "Triceps", "Quadriceps");
            ExerciseForm form1 = new ExerciseForm("Form 1", "Description 1", 1, ExerciseType.DURATION, "", muscles);
            ValidationResult result1 = exerciseFormService.createExerciseForm(form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExerciseType(), form1.getCategory(), form1.getMuscles());
            form1.setExistingID(result1.getValidatedFormID());
            sleep(1000);    // Forced delay to ensure that the second form has a different timestamp
            ExerciseForm form2 = new ExerciseForm("Form 2", "Description 2", 2, ExerciseType.DURATION, "", muscles);
            ValidationResult result2 = exerciseFormService.createExerciseForm(form2.getName(), form2.getDescription(), form2.getDifficulty(), form2.getExerciseType(), form2.getCategory(), form2.getMuscles());
            form2.setExistingID(result2.getValidatedFormID());

            List<String> allForms = exerciseFormService.readExerciseFormsIds();
            assertEquals(2, allForms.size());
            assertTrue(allForms.contains(form1.getId()));
            assertTrue(allForms.contains(form2.getId()));
        } catch (Exception e) {
            fail("Should not throw exception when reading valid ProgramForms", e);
        }
    }

    @Test
    void readExerciseFormsIdsShouldReturnEmptyListWhenRepositoryIsEmpty() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir2.toString()));
            List<String> allForms = exerciseFormService.readExerciseFormsIds();
            assertTrue(allForms.isEmpty());
        } catch (Exception e) {
            fail("Should not throw exception when reading from empty repository", e);
        }
    }

    @Test
    void createExerciseInProgramShouldReturnCorrectExerciseInProgramWhenNoExceptionsAreThrown() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));
            List<String> muscles = List.of("Biceps", "Triceps", "Quadriceps");

            ExerciseForm genericForm = new ExerciseForm("A", "Generic Description", 1, ExerciseType.DURATION, "", muscles);
            ValidationResult genericResult = exerciseFormService.createExerciseForm(genericForm.getName(), genericForm.getDescription(), genericForm.getDifficulty(), genericForm.getExerciseType(), genericForm.getCategory(), genericForm.getMuscles());
            genericForm.setExistingID(genericResult.getValidatedFormID());
            sleep(1000);    // Forced delay to ensure that the second form has a different timestamp
            ExerciseForm form1 = new ExerciseForm("B", "Description 1", 1, ExerciseType.DURATION, genericForm.getName(), muscles);
            ValidationResult result1 = exerciseFormService.createExerciseForm(form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExerciseType(), form1.getCategory(), form1.getMuscles());
            form1.setExistingID(result1.getValidatedFormID());

            ExerciseInProgram exerciseInProgram = exerciseFormService.createExerciseInProgram(1);
            assertEquals(exerciseInProgram.getExerciseId(), form1.getId());
        } catch (Exception e) {
            fail("Should not throw exception when creating exercise in program", e);
        }
    }

    @Test
    void createExerciseInProgramShouldReturnPauseExerciseWhenIdIsNegativeOne() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));
            ExerciseInProgram exerciseInProgram = exerciseFormService.createExerciseInProgram(-1);
            assertEquals("0", exerciseInProgram.getExerciseId());
        } catch (Exception e) {
            fail("Should not throw exception when creating pause exercise in program", e);
        }
    }

    @Test
    void getExerciseNameByIdShouldReturnCorrectNameWhenIdIsCorrect() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));
            List<String> muscles = List.of("Biceps", "Triceps", "Quadriceps");

            ExerciseForm form1 = new ExerciseForm("Form 1", "Description 1", 2, ExerciseType.DURATION, "", muscles);
            ValidationResult result1 = exerciseFormService.createExerciseForm(form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExerciseType(), form1.getCategory(), form1.getMuscles());
            form1.setExistingID(result1.getValidatedFormID());

            String actualName = exerciseFormService.getExerciseNameById(form1.getId());
            assertEquals(form1.getName(), actualName);
        } catch (Exception e) {
            fail("Should not throw exception when getting the name of an exercise", e);
        }
    }

    @Test
    void getExerciseNameByIdShouldReturnPauseExerciseNameWhenIdIsZero() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));

            String id = "0";
            String actualName = exerciseFormService.getExerciseNameById(id);
            assertEquals("PAUSE", actualName);
        } catch (Exception e) {
            fail("Should not throw exception when getting the name of an exercise", e);
        }
    }

    @Test
    void getExerciseTypeByIdShouldReturnCorrectTypeWhenIdIsCorrect() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));
            List<String> muscles = List.of("Biceps", "Triceps", "Quadriceps");

            ExerciseForm form1 = new ExerciseForm("Form 1", "Description 1", 1, ExerciseType.DURATION, "", muscles);
            ValidationResult result1 = exerciseFormService.createExerciseForm(form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExerciseType(), form1.getCategory(), form1.getMuscles());

            ExerciseType actualType = exerciseFormService.getExerciseTypeById(result1.getValidatedFormID());
            assertEquals(ExerciseType.DURATION, actualType);
        } catch (Exception e) {
            fail("Should not throw exception when getting the type of an exercise", e);
        }
    }

    @Test
    void getExerciseTypeByIdShouldReturnPauseExerciseTypeWhenIdIsZero() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));

            String id = "0";
            ExerciseType actualType = exerciseFormService.getExerciseTypeById(id);
            assertEquals(ExerciseType.PAUSE, actualType);
        } catch (Exception e) {
            fail("Should not throw exception when getting the type of an exercise", e);
        }
    }

    @Test
    void exerciseHasVariantsShouldReturnTrueWhenExerciseHasVariants() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));
            List<String> muscles = List.of("Biceps", "Triceps", "Quadriceps");

            ExerciseForm genericForm = new ExerciseForm("Generic Form", "Generic Description", 1, ExerciseType.DURATION, "", muscles);
            ValidationResult result1 = exerciseFormService.createExerciseForm(genericForm.getName(), genericForm.getDescription(), genericForm.getDifficulty(), genericForm.getExerciseType(), genericForm.getCategory(), genericForm.getMuscles());
            genericForm.setExistingID(result1.getValidatedFormID());
            sleep(1000);    // Forced delay to ensure that the second form has a different timestamp
            ExerciseForm form1 = new ExerciseForm("Form 1", "Description 1", 1, ExerciseType.DURATION, genericForm.getName(), muscles);
            ValidationResult result2 = exerciseFormService.createExerciseForm(form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExerciseType(), form1.getCategory(), form1.getMuscles());
            form1.setExistingID(result2.getValidatedFormID());

            boolean hasVariants = exerciseFormService.exerciseHasVariants(genericForm.getId());
            assertTrue(hasVariants);
        } catch (Exception e) {
            fail("Should not throw exception when checking if an exercise has variants", e);
        }
    }

    @Test
    void exerciseHasVariantsShouldReturnFalseWhenFormDoesNotExist() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));

            boolean hasVariants = exerciseFormService.exerciseHasVariants("nonexistent");
            assertFalse(hasVariants);
        } catch (Exception e) {
            fail("Should not throw exception when checking if an exercise has variants", e);
        }
    }

    @Test
    void isGenericExerciseShouldReturnTrueWhenExerciseIsGeneric() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));
            List<String> muscles = List.of("Biceps", "Triceps", "Quadriceps");

            ExerciseForm genericForm = new ExerciseForm("Generic Form", "Generic Description", 1, ExerciseType.DURATION, "", muscles);
            ValidationResult result1 = exerciseFormService.createExerciseForm(genericForm.getName(), genericForm.getDescription(), genericForm.getDifficulty(), genericForm.getExerciseType(), genericForm.getCategory(), genericForm.getMuscles());
            genericForm.setExistingID(result1.getValidatedFormID());

            boolean isGeneric = exerciseFormService.isGenericExercise(genericForm.getId());
            assertTrue(isGeneric);
        } catch (Exception e) {
            fail("Should not throw exception when checking if an exercise has variants", e);
        }
    }

    @Test
    void isGenericExerciseShouldReturnFalseWhenExerciseIsNotGeneric() {
        try {
            Path tempDir2 = Files.createTempDirectory("tempDir2");
            exerciseFormService = new ExerciseFormService(new JsonExerciseFormRepository(tempDir2.toString(), path1.toString(), tempDir.toString()));
            List<String> muscles = List.of("Biceps", "Triceps", "Quadriceps");

            ExerciseForm genericForm = new ExerciseForm("Generic Form", "Generic Description", 1, ExerciseType.DURATION, "", muscles);
            ValidationResult result1 = exerciseFormService.createExerciseForm(genericForm.getName(), genericForm.getDescription(), genericForm.getDifficulty(), genericForm.getExerciseType(), genericForm.getCategory(), genericForm.getMuscles());
            genericForm.setExistingID(result1.getValidatedFormID());
            sleep(1000);    // Forced delay to ensure that the second form has a different timestamp
            ExerciseForm form1 = new ExerciseForm("Form 1", "Description 1", 1, ExerciseType.DURATION, genericForm.getName(), muscles);
            ValidationResult result2 = exerciseFormService.createExerciseForm(form1.getName(), form1.getDescription(), form1.getDifficulty(), form1.getExerciseType(), form1.getCategory(), form1.getMuscles());
            form1.setExistingID(result2.getValidatedFormID());

            boolean isGeneric = exerciseFormService.isGenericExercise(form1.getId());
            assertFalse(isGeneric);
        } catch (Exception e) {
            fail("Should not throw exception when checking if an exercise has variants", e);
        }
    }
}
