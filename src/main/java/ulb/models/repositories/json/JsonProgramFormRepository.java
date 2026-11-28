package ulb.models.repositories.json;

import ulb.models.ModelConstants;
import ulb.models.forms.common.NameLabel;
import ulb.models.forms.programs.ProgramForm;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.exceptions.database.forms.FormReadException;
import ulb.models.exceptions.database.forms.FormSaveException;
import ulb.models.exceptions.database.InvalidFileException;
import ulb.models.repositories.interfaces.IProgramFormRepository;

import java.io.File;
import java.util.List;

/**
 * A repository for program forms that reads and writes program forms to and from json files.
 */
public class JsonProgramFormRepository extends JsonFormRepository implements IProgramFormRepository {

    private final File programFormDirectory;

    /**
     * Constructs a JsonProgramFormRepository.
     *
     * @throws InvalidFileException If an invalid file is encountered.
     */
    public JsonProgramFormRepository() throws InvalidFileException {
        this.programFormDirectory = jsonUtilities.openDirectory(ModelConstants.DEFAULT_USER_RESOURCES_ROOT_PATH + NameLabel.PROGRAM.getId());
    }

    /**
     * Constructs a JsonProgramFormRepository with a given path.
     * This is used for testing purposes.
     *
     * @param programDirectoryPath The path to the directory containing the program forms.
     * @throws InvalidFileException If an invalid file is encountered.
     */
    public JsonProgramFormRepository(String programDirectoryPath) throws InvalidFileException {
        this.programFormDirectory = jsonUtilities.openDirectory(programDirectoryPath);
    }

    /**
     * Finds an exercise form by its id.
     *
     * @param id The id of the exercise form.
     * @return The exercise form with the given id.
     * @throws FormNotFoundException If the form is not found.
     */
    @Override
    public ProgramForm findById(String id) throws FormNotFoundException {
        return findFormById(id, programFormDirectory, ProgramForm.class);
    }

    /**
     * Saves a program form.
     *
     * @param programForm The program form to saveForm.
     * @throws FormSaveException If the form cannot be saved.
     */
    @Override
    public void save(ProgramForm programForm) throws FormSaveException {
        saveForm(programForm, programFormDirectory);
    }

    /**
     * Reads all program forms.
     *
     * @return A list of all program forms.
     * @throws FormReadException If the forms cannot be read.
     */
    @Override
    public List<ProgramForm> readAll() throws FormReadException {
        return readAllForms(programFormDirectory, ProgramForm.class);
    }


}
