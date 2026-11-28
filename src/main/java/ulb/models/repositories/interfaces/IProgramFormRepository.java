package ulb.models.repositories.interfaces;

import ulb.models.forms.programs.ProgramForm;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.exceptions.database.forms.FormReadException;
import ulb.models.exceptions.database.forms.FormSaveException;

import java.util.List;

/**
 * Interface for ProgramFormRepository
 */
public interface IProgramFormRepository {

    /**
     * Find a ProgramForm by its id
     *
     * @param id The id of the ProgramForm
     * @return The ProgramForm with the given id
     * @throws FormNotFoundException If the ProgramForm with the given id is not found
     */
    ProgramForm findById(String id) throws FormNotFoundException;

    /**
     * Save a ProgramForm
     *
     * @param programForm The ProgramForm to save
     * @throws FormSaveException If the ProgramForm could not be saved
     */
    void save(ProgramForm programForm) throws FormSaveException;

    /**
     * Read all ProgramForms from the repository
     *
     * @return A list of all ProgramForms
     * @throws FormReadException If the ProgramForms could not be read
     */
    List<ProgramForm> readAll() throws FormReadException;
}
