/**
 * This package contains the exception classes for the application.
 * <p>
 * These exceptions are used to handle and report errors that occur during the execution of the application.
 * Each exception class corresponds to a specific type of error that can occur.
 * <p>
 * The following packages are included in the exceptions package:
 * <p>
 *     - {@link ulb.models.exceptions.database} - Contains exceptions related to database access. <br>
 *     - {@link ulb.models.exceptions.invalidfields} - Contains exceptions related to invalid fields in the application. <br>
 *     - {@link ulb.models.exceptions.nullexceptions} - Contains exceptions related to null objects in the application. <br>
 * <p>
 * The following sub-packages are included in the database package:
 *     - {@link ulb.models.exceptions.database.categories} - Contains exceptions related to categories in the database. <br>
 *     - {@link ulb.models.exceptions.database.forms} - Contains exceptions related to forms in the database. <br>
 *     - {@link ulb.models.exceptions.database.muscles} - Contains exceptions related to muscles in the database. <br>
 * <p>
 * The following exceptions are included in the sub-packages:
 * <p>
 * - {@link ulb.models.exceptions.database.categories.CategoryReadException} - Thrown when an error occurs while reading categories from the database. <br>
 * - {@link ulb.models.exceptions.database.categories.CategoryWriteException} - Thrown when an error occurs while writing categories to the database. <br>
 * - {@link ulb.models.exceptions.database.categories.VariantsReadException} - Thrown when an error occurs while reading variants from the database.     <br>
 * - {@link ulb.models.exceptions.database.forms.FormNotFoundException} - Thrown when a form is not found in the database. <br>
 * - {@link ulb.models.exceptions.database.forms.FormReadException} - Thrown when an error occurs while reading forms from the database. <br>
 * - {@link ulb.models.exceptions.database.forms.FormSaveException} - Thrown when an error occurs while saving a form to the database. <br>
 * - {@link ulb.models.exceptions.database.muscles.MusclesReadException} - Thrown when an error occurs while reading muscles from the database. <br>
 * - {@link ulb.models.exceptions.database.muscles.MusclesWriteException} - Thrown when an error occurs while writing muscles to the database. <br>
 * - {@link ulb.models.exceptions.database.DatabaseAccessException} - Thrown when an error occurs while accessing the database. <br>
 * - {@link ulb.models.exceptions.database.InvalidFileException} - Thrown when an invalid file is encountered. <br>
 * - {@link ulb.models.exceptions.invalidfields.InvalidCategoryException} - Thrown when an invalid category is encountered. <br>
 * - {@link ulb.models.exceptions.invalidfields.InvalidDescriptionException} - Thrown when a form's description is invalid. <br>
 * - {@link ulb.models.exceptions.invalidfields.InvalidExerciseSelectionException} - Thrown when a program form's exercise selection is invalid. <br>
 * - {@link ulb.models.exceptions.invalidfields.InvalidExerciseTypeException} - Thrown when an invalid exercise type is encountered.   <br>
 * - {@link ulb.models.exceptions.invalidfields.InvalidMuscleSelectionException} - Thrown when an invalid muscle selection is encountered in a form. <br>
 * - {@link ulb.models.exceptions.invalidfields.InvalidNameException} - Thrown when a form's name is invalid. <br>
 * - {@link ulb.models.exceptions.nullexceptions.NullRootException} - Thrown when a null root is encountered. <br>
 * - {@link ulb.models.exceptions.nullexceptions.NullStageException} - Thrown when a null stage is encountered. <br>
 * <p>
 * Each exception class extends either the Exception class or a specific subclass of Exception, and provides a constructor for creating a new instance of the exception with a specific error message.
 *
 * @see ulb.models for the model classes used in the application.
 * @see ulb.controllers for the controller classes used in the application.
 */
package ulb.models.exceptions;