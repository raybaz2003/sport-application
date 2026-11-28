/**
 * This package contains the interface definitions for the repositories in the application.
 * <p>
 * These interfaces define the contract for the repositories, which are responsible for data access and manipulation.
 * Each interface corresponds to a specific type of repository and defines methods for operations such as finding, saving, and reading data.
 * <p>
 * The following interfaces are included in this package:
 * <p>
 * - {@link ulb.models.repositories.interfaces.IExerciseFormRepository} - Defines the contract for a repository that manages ExerciseForm objects. <br>
 * - {@link ulb.models.repositories.interfaces.IProgramFormRepository} - Defines the contract for a repository that manages ProgramForm objects. <br>
 * <p>
 * Each interface defines methods that can throw specific exceptions, which are defined in the {@link ulb.models.exceptions} package.
 *
 * @see ulb.models for the model classes used in the application.
 * @see ulb.models.exceptions for the exception classes used in the application.
 */
package ulb.models.repositories.interfaces;