package ulb.models.services.implementations;

import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.programs.ProgramForm;
import ulb.models.forms.common.ValidationResult;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.exceptions.database.forms.FormReadException;
import ulb.models.exceptions.database.forms.FormSaveException;
import ulb.models.repositories.interfaces.IProgramFormRepository;
import ulb.models.services.interfaces.IProgramFormService;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for ProgramForm model.
 */
public class ProgramFormService implements IProgramFormService {

    private final IProgramFormRepository repository;

    /**
     * Constructor for ProgramFormService.
     *
     * @param repository Repository for ProgramForm model.
     */
    public ProgramFormService(IProgramFormRepository repository) {
        this.repository = repository;
    }

    /**
     * Get ProgramForm by id.
     *
     * @param id Id of the ProgramForm.
     * @return ProgramForm with the given id.
     * @throws FormNotFoundException If the ProgramForm with the given id is not found.
     */
    @Override
    public ProgramForm getProgramFormById(String id) throws FormNotFoundException {
        return repository.findById(id);
    }

    /**
     * Creates a new ProgramForm, checks its validity, saves it to the database if valid, and returns the validation result.
     *
     * @param id                 the id of the program.
     * @param name               the name of the program.
     * @param description        the description of the program.
     * @param difficulty         the difficulty level of the program.
     * @param exercisesInProgram the list of exercises in the program.
     * @return the validation result.
     * @throws FormSaveException if the ProgramForm could not be saved.
     */
    @Override
    public ValidationResult createProgramForm(String id, String name, String description, int difficulty, List<ExerciseInProgram> exercisesInProgram) throws FormSaveException {
        ProgramForm programForm = new ProgramForm(name, description, difficulty, exercisesInProgram);
        if (id != null) {
            programForm.setExistingID(id);
        }
        ValidationResult result = programForm.validate();
        if (result.isValid()) {
            repository.save(programForm);
        }
        return result;
    }

    /**
     * Read all ProgramForms from the repository.
     *
     * @return List of all ProgramForms.
     * @throws FormReadException If the ProgramForms could not be read.
     */
    private List<ProgramForm> readProgramForms() throws FormReadException {
        return repository.readAll();
    }

    /**
     * Read all the IDs from the ProgramForms in the repository.
     *
     * @return List of all ProgramForms IDs.
     * @throws FormReadException If the ProgramForms could not be read.
     */
    @Override
    public List<String> readProgramFormsIds() throws FormReadException {
        List<ProgramForm> programForms= readProgramForms();
        List<String> programFormsIds = new ArrayList<>();
        for (ProgramForm programForm : programForms){
            programFormsIds.add(programForm.getId());
        }
        return programFormsIds;
    }

    /**
     * Gets all exercises in a program.
     *
     * @param programId ID of the program.
     * @return List of exercises in the program.
     * @throws FormNotFoundException If the ProgramForm with the given id is not found.
     */
    @Override
    public List<ExerciseInProgram> getExercisesInProgram(String programId) throws FormNotFoundException {
        return getProgramFormById(programId).getExercises();
    }

    /**
     * Get an exercise in a program by index in the list of exercises.
     *
     * @param programId the ID of the program.
     * @param index     the index of the exercise in the list of exercises.
     * @return the exercise in the program at the given index.
     * @throws FormNotFoundException     If the ProgramForm with the given id is not found.
     * @throws IndexOutOfBoundsException If the index is out of bounds.
     */
    @Override
    public ExerciseInProgram getExerciseInProgramByIndex(String programId, int index) throws FormNotFoundException, IndexOutOfBoundsException {
        List<ExerciseInProgram> exercisesInProgram = getExercisesInProgram(programId);
        return exercisesInProgram.get(index);
    }

    /**
     * Get the id of an exercise in a program by index in the list of exercises.
     *
     * @param programId the ID of the program.
     * @param index     the index of the exercise in the list of exercises.
     * @return the ID of the exercise in the program at the given index.
     * @throws FormNotFoundException     If the ProgramForm with the given id is not found.
     * @throws IndexOutOfBoundsException If the index is out of bounds.
     */
    @Override
    public String getExerciseInProgramIdByIndex(String programId, int index) throws FormNotFoundException, IndexOutOfBoundsException {
        return getExerciseInProgramByIndex(programId, index).getExerciseId();
    }

    /**
     * Get the number of series of an exercise in a program by index in the list of exercises.
     *
     * @param programId the ID of the program.
     * @param index     the index of the exercise in the list of exercises.
     * @return the number of series in the program at the given index.
     * @throws FormNotFoundException     If the ProgramForm with the given id is not found.
     * @throws IndexOutOfBoundsException If the index is out of bounds.
     */
    @Override
    public int getExerciseInProgramSeriesByIndex(String programId, int index) throws FormNotFoundException, IndexOutOfBoundsException {
        return getExerciseInProgramByIndex(programId, index).getSeries();
    }

    /**
     * Returns the amount of exercises in a program
     *
     * @param programId the ID of the program
     * @return the amount of exercises in a program
     * @throws FormNotFoundException    If the ProgramForm with the given id is not found.
     */
    @Override
    public int getAmountOfExercisesInProgram(String programId) throws FormNotFoundException {
        return getExercisesInProgram(programId).size();
    }

    /**
     * Returns the name of the program
     *
     * @param id the ID of the program
     * @return the name of the program
     * @throws FormNotFoundException If the ProgramForm with the given id is not found.
     */
    @Override
    public String getProgramNameById(String id) throws FormNotFoundException {
        return getProgramFormById(id).getName();
    }
}
