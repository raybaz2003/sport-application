/**
 * <p>This package contains the listeners for the program form view in the application.</p>
 *
 * <p>The application follows the Model-View-Controller (MVC) design pattern.
 * The listeners in this package are used to handle specific user interactions in the program form view.</p>
 *
 * <p>The following interfaces are included in this package:</p>
 *
 * <ul>
 *     <li>{@link ulb.views.forms.programs.listeners.ProgramFormListener} - An interface that provides methods for handling actions related to a program form. It is used in the context of a program form, where each program can have multiple exercises associated with it.</li>
 *     <li>{@link ulb.views.forms.programs.listeners.ProgramFormPreviewListener} - An interface that provides methods for handling button click events in the program form preview. It is used in the context of a program form preview, where each button corresponds to a different exercise in the program.</li>
 * </ul>
 *
 * @see ulb.controllers for the controller classes used in the application.
 * @see ulb.views for the view classes used in the application.
 * @see ulb.models for the model classes used in the application.
 */
package ulb.views.forms.programs.listeners;