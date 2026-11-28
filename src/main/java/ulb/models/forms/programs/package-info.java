/**
 * This package contains classes for program forms in the application.
 *
 * <p>The classes in this package are responsible for defining and validating program forms.
 * These forms are used to capture and validate user input related to programs in the application.</p>
 *
 * <p>The following classes are included in this package:</p>
 *
 * <ul>
 *     <li>{@link ulb.models.forms.programs.ProgramForm} - A class that represents a form for programs. It contains a list of exercisesInProgram.</li>
 *     <li>{@link ulb.models.forms.programs.ExerciseInProgram} - A class that represents an exercise in a program. It contains the ID of the exercise, the pause time, a type-specific parameter, the number of series, and the type of exercise.</li>
 * </ul>
 *
 * @see ulb.models.forms.common for the common form classes.
 * @see ulb.models.services.implementations.ProgramFormService for the service class of the program forms.
 * @see ulb.models.services.interfaces.IProgramFormService for the interface through which the application interacts with the database for program forms.
 */
package ulb.models.forms.programs;