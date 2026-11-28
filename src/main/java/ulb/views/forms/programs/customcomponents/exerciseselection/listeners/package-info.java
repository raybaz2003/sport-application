/**
 * <p>This package contains listeners for the exercise selection in a program form view in the application.</p>
 *
 * <p>The application follows the Model-View-Controller (MVC) design pattern.
 * The listeners in this package are used to handle specific user interactions in the exercise selection section of a program form view.</p>
 *
 * <p>The following interfaces are included in this package:</p>
 *
 * <ul>
 *     <li>{@link ulb.views.forms.programs.customcomponents.exerciseselection.listeners.ExerciseButtonListener} - An interface that provides a method for hiding the exercise details pane.</li>
 *     <li>{@link ulb.views.forms.programs.customcomponents.exerciseselection.listeners.DeleteButtonListener} - An interface that provides a method for removing an exercise from the program.</li>
 *     <li>{@link ulb.views.forms.programs.customcomponents.exerciseselection.listeners.ExerciseInProgramButtonListener} - An interface that extends ExerciseButtonListener and provides methods for setting the visibility of the delete button and showing the exercise details pane.</li>
 *     <li>{@link ulb.views.forms.programs.customcomponents.exerciseselection.listeners.ExerciseToBeAddedButtonListener} - An interface that extends ExerciseButtonListener and provides a method for showing the variants of the exercise.</li>
 *     <li>{@link ulb.views.forms.programs.customcomponents.exerciseselection.listeners.ProgramExercisesVBoxListener} - An interface that provides methods for creating an exercise in the program, switching the position of an exercise in the program, creating a pause exercise in the program, getting the scroll pane of the exercise in program, showing and hiding the exercise details pane.</li>
 * </ul>
 *
 * @see ulb.controllers for the controller classes used in the application.
 * @see ulb.views for the view classes used in the application.
 * @see ulb.models for the model classes used in the application.
 */
package ulb.views.forms.programs.customcomponents.exerciseselection.listeners;