package ulb.models.services.implementations;

import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.repositories.json.JsonExerciseFormRepository;
import ulb.models.repositories.json.JsonProgramFormRepository;
import ulb.models.services.interfaces.IExerciseFormService;
import ulb.models.services.interfaces.IProgramFormService;

/**
 * This class is responsible for creating various services.
 */
public class ServiceFactory {

    /**
     * Returns an instance of the ExerciseFormService.
     *
     * @return An instance of the ExerciseFormService.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public IExerciseFormService getExerciseFormService() throws DatabaseAccessException {
        return new ExerciseFormService(new JsonExerciseFormRepository());
    }

    /**
     * Returns an instance of the ProgramFormService.
     *
     * @return An instance of the ProgramFormService.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public IProgramFormService getProgramFormService() throws DatabaseAccessException {
        return new ProgramFormService(new JsonProgramFormRepository());
    }
}
