/**
 * This package contains the controller classes for the application.
 * <p>
 * The application follows the Model-View-Controller (MVC) design pattern.
 * Each controller class corresponds to a specific view in the application.
 * The controllers handle the interaction between the user interface (view) and the data (model).
 *
 * <p>The following subpackages are included in this package:</p>
 * <ul>
 *     <li>{@link ulb.controllers.core} - Contains the core controller classes used in the application.</li>
 *     <li>{@link ulb.controllers.factories} - Contains the controller factories used in the application.</li>
 *     <li>{@link ulb.controllers.specific} - Contains the specific controller classes used in the application.</li>
 * </ul>
 * <p>
 * The following controllers are included in this package:
 * <p>
 * <p> {@link ulb.controllers.MainController} - The main controller for the application, responsible for managing the application's views and controllers. </p>
 * <p>
 * The controllers are instantiated by the {@link ulb.controllers.MainController} class that uses factories located in the {@link ulb.controllers.factories} package.
 * <p>
 * Each controller class implements specific listener interfaces to handle events from the corresponding view.
 * <p>
 * The controllers also implement the visitor pattern to allow for easy traversal of all controllers in the application.
 * The {@link ulb.controllers.core.ControllerVisitor} interface defines the methods for visiting each controller.
 * <p>
 * The controllers interact with the database through service and repository classes.
 *
 * @see ulb.models for the model classes used in the application.
 * @see ulb.views for the view classes used in the application.
 */
package ulb.controllers;