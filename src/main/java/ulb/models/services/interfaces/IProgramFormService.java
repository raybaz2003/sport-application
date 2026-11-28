package ulb.models.services.interfaces;

import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.programs.ProgramForm;
import ulb.models.forms.common.ValidationResult;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.exceptions.database.forms.FormReadException;
import ulb.models.exceptions.database.forms.FormSaveException;

import java.util.List;

/**
 * This interface represents the service layer for the ProgramForm model.
 */
public interface IProgramFormService {

    /**
     * Get a ProgramForm by its id.
     *
     * @param id Id of the ProgramForm.
     * @return ProgramForm with the given id.
     * @throws FormNotFoundException If the ProgramForm with the given id is not found.
     */
    ProgramForm getProgramFormById(String id) throws FormNotFoundException;

    /**
     * Creates a new ProgramForm, checks its validity, saves it to the database if valid, and returns the validation result.
     *
     * @param id                the id of the program.
     * @param name               the name of the program.
     * @param description        the description of the program.
     * @param difficulty         the difficulty level of the program.
     * @param exercisesInProgram the list of exercises in the program.
     * @return the validation result.
     * @throws FormSaveException if the ProgramForm could not be saved.
     */
    ValidationResult createProgramForm(String id, String name, String description, int difficulty, List<ExerciseInProgram> exercisesInProgram) throws FormSaveException;

    /**
     * Read all the IDs from the ProgramForms in the repository.
     *
     * @return List of all ProgramForms IDs.
     * @throws FormReadException If the ProgramForms could not be read.
     */
    List<String> readProgramFormsIds() throws FormReadException;

    /**
     * Gets all exercises in a program.
     *
     * @param programId ID of the program.
     * @return List of exercises in the program.
     * @throws FormNotFoundException If the ProgramForm with the given id is not found.
     */
    List<ExerciseInProgram> getExercisesInProgram(String programId) throws FormNotFoundException;

    /**
     * Get an exercise in a program by index in the list of exercises.
     *
     * @param programId the ID of the program.
     * @param index     the index of the exercise in the list of exercises.
     * @return the exercise in the program at the given index.
     * @throws FormNotFoundException     If the ProgramForm with the given id is not found.
     * @throws IndexOutOfBoundsException If the index is out of bounds.
     */
    ExerciseInProgram getExerciseInProgramByIndex(String programId, int index) throws FormNotFoundException, IndexOutOfBoundsException;

    /**
     * Get the id of an exercise in a program by index in the list of exercises.
     *
     * @param programId the ID of the program.
     * @param index     the index of the exercise in the list of exercises.
     * @return the ID of the exercise in the program at the given index.
     * @throws FormNotFoundException     If the ProgramForm with the given id is not found.
     * @throws IndexOutOfBoundsException If the index is out of bounds.
     */
    String getExerciseInProgramIdByIndex(String programId, int index) throws FormNotFoundException, IndexOutOfBoundsException;

    /**
     * Get the number of series of an exercise in a program by index in the list of exercises.
     *
     * @param programId the ID of the program.
     * @param index     the index of the exercise in the list of exercises.
     * @return the number of series in the program at the given index.
     * @throws FormNotFoundException     If the ProgramForm with the given id is not found.
     * @throws IndexOutOfBoundsException If the index is out of bounds.
     */
    int getExerciseInProgramSeriesByIndex(String programId, int index) throws FormNotFoundException, IndexOutOfBoundsException;

    /**
     * Returns the amount of exercises in a program
     * @param programId the ID of the program
     * @return the amount of exercises in a program
     * @throws FormNotFoundException    If the ProgramForm with the given id is not found.
     */
    int getAmountOfExercisesInProgram(String programId) throws FormNotFoundException;

    /**
     *Returns the name of the program
     * @param id the ID of the program
     * @return the name of the program
     * @throws FormNotFoundException    If the ProgramForm with the given id is not found.
     */
    String getProgramNameById(String id) throws FormNotFoundException;

}
