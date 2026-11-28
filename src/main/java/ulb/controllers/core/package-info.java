/**
 * This package contains the core controller classes for the application.
 *
 * <p>The core controller classes are responsible for defining the base functionality of all controllers,
 * providing a listener interface for communication between controllers, and implementing a visitor pattern
 * for handling different types of controllers.</p>
 *
 * <p>The following classes and interfaces are included in this package:</p>
 *
 * <ul>
 *     <li>{@link ulb.controllers.core.Controller} - The base class for all controllers in the application.</li>
 *     <li>{@link ulb.controllers.core.ControllerListener} - An interface defining methods that a controller should implement.</li>
 *     <li>{@link ulb.controllers.core.ControllerVisitor} - An interface for the visitor pattern to visit all controllers.</li>
 * </ul>
 *
 * @see ulb.controllers for the specific controller classes used in the application.
 * @see ulb.models for the model classes used in the application.
 */
package ulb.controllers.core;