/**
 * This package contains classes for exercise forms in the application.
 *
 * <p>The classes in this package are responsible for defining and validating exercise forms.
 * These forms are used to capture and validate user input related to exercises in the application.</p>
 *
 * <p>The following classes are included in this package:</p>
 *
 * <ul>
 *     <li>{@link ulb.models.forms.exercises.ExerciseForm} - A class that represents an exercise form with a name, description, difficulty level, a list of muscles involved, an exercise type, and a category.</li>
 *     <li>{@link ulb.models.forms.exercises.ExerciseType} - An enum that represents the different types of exercises in the application.</li>
 *     <li>{@link ulb.models.forms.exercises.PauseExercise} - A class that represents a pause exercise in the application.</li>
 * </ul>
 *
 * @see ulb.models.forms.common for the common form classes.
 * @see ulb.models.services.implementations.ExerciseFormService for the exercise service class of the exercise forms.
 * @see ulb.models.services.interfaces.IExerciseFormService for the interface through which the application interacts with the database for exercise forms.
 */
package ulb.models.forms.exercises;