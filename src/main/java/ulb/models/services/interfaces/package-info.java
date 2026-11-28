/**
 * This package contains the interfaces of the services.
 * <p>
 * These interfaces are responsible for handling the business logic of the application, specifically for managing ExerciseForm and ProgramForm objects.
 * Each interface corresponds to a specific type of form (ExerciseForm or ProgramForm) and uses the corresponding repository interface from the {@link ulb.models.repositories.interfaces} package.
 * <p>
 * The following interfaces are included in this package:
 * <p>
 * - {@link ulb.models.services.interfaces.IExerciseFormService}: Handles the business logic for ExerciseForm objects. <br>
 * - {@link ulb.models.services.interfaces.IProgramFormService}: Handles the business logic for ProgramForm objects. <br>
 * <p>
 * Each interface provides methods for operations such as finding, saving, and reading forms, as well as managing muscles and categories.
 *
 * @see ulb.models Models: for the model classes used in the application.
 * @see ulb.models.services Services: for the service classes used in the application.
 * @see ulb.models.repositories.interfaces Interfaces: for the repository interfaces used in the application.
 */

package ulb.models.services.interfaces;