/**
 * This package contains the exception classes related to category operations in the database for the application.
 * <p>
 * These exceptions are used to handle and report errors that occur during the execution of category-related database operations.
 * Each exception class corresponds to a specific type of error that can occur.
 * <p>
 * The following exceptions are included in this package:
 * <p>
 * - {@link ulb.models.exceptions.database.categories.CategoryReadException} - Thrown when an error occurs while reading categories from the database.
 * - {@link ulb.models.exceptions.database.categories.CategoryWriteException} - Thrown when an error occurs while writing categories to the database.
 * - {@link ulb.models.exceptions.database.categories.VariantsReadException} - Thrown when an error occurs while reading variants from the database.
 * <p>
 * Each exception class extends the {@link ulb.models.exceptions.database.DatabaseAccessException} class, and provides constructors for creating a new instance of the exception with a specific error message and an optional cause.
 *
 * @see ulb.models for the model classes used in the application.
 * @see ulb.controllers for the controller classes used in the application.
 */
package ulb.models.exceptions.database.categories;