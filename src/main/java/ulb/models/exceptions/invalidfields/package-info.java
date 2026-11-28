/**
 * This package contains the exception classes related to invalid fields in the application.
 * <p>
 * These exceptions are used to handle and report errors that occur during the validation of form fields.
 * Each exception class corresponds to a specific type of error that can occur.
 * <p>
 * The following exceptions are included in this package:
 * <p>
 * - {@link ulb.models.exceptions.invalidfields.InvalidCategoryException} - Thrown when a form's category is invalid.
 * - {@link ulb.models.exceptions.invalidfields.InvalidDescriptionException} - Thrown when a form's description is invalid.
 * - {@link ulb.models.exceptions.invalidfields.InvalidExerciseTypeException} - Thrown when an invalid exercise type is encountered.
 * - {@link ulb.models.exceptions.invalidfields.InvalidExerciseSelectionException} - Thrown when a program form's exercise selection is invalid.
 * - {@link ulb.models.exceptions.invalidfields.InvalidFieldException} - This is the base class for all invalid field exceptions.
 * - {@link ulb.models.exceptions.invalidfields.InvalidMuscleSelectionException} - Thrown when an invalid muscle selection is encountered in a form.
 * - {@link ulb.models.exceptions.invalidfields.InvalidNameException} - Thrown when a form's name is invalid.
 * <p>
 * Each exception class extends the {@link ulb.models.exceptions.invalidfields.InvalidFieldException} class, and provides constructors for creating a new instance of the exception with a specific error message.
 *
 * @see ulb.models for the model classes used in the application.
 * @see ulb.controllers for the controller classes used in the application.
 */
package ulb.models.exceptions.invalidfields;