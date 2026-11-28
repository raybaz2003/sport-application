/**
 * This package contains the exception classes related to database operations for the application.
 * <p>
 * These exceptions are used to handle and report errors that occur during the execution of database operations.
 * Each exception class corresponds to a specific type of error that can occur.
 * <p>
 * The following exceptions are included in this package:
 * <p>
 * - {@link ulb.models.exceptions.database.DatabaseAccessException} - This is the base class for all database access exceptions.
 * - {@link ulb.models.exceptions.database.InvalidFileException} - Thrown when an invalid file is encountered.
 * <p>
 * This package also contains the following sub-packages:
 * <p>
 * - {@link ulb.models.exceptions.database.categories} - Contains exception classes related to category operations in the database.
 * - {@link ulb.models.exceptions.database.forms} - Contains exception classes related to form operations in the database.
 * - {@link ulb.models.exceptions.database.muscles} - Contains exception classes related to muscle operations in the database.
 * <p>
 * Each exception class provides constructors for creating a new instance of the exception with a specific error message and an optional cause.
 *
 * @see ulb.models for the model classes used in the application.
 * @see ulb.controllers for the controller classes used in the application.
 */
package ulb.models.exceptions.database;