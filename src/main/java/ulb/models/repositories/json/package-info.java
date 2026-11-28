/**
 * This package contains classes for handling the reading and writing of various forms to and from JSON files.
 *
 * <p>The classes in this package are responsible for persisting and retrieving data in the form of JSON files.
 * These classes implement the repository interfaces defined in the {@link ulb.models.repositories.interfaces} package.</p>
 * These classes are a Json implementation of the repository pattern. Each repository class uses the Jackson library to read and write JSON.
 *
 * <p>The following classes are included in this package:</p>
 *
 * <ul>
 *     <li>{@link ulb.models.repositories.json.JsonFormRepository} - An abstract class that provides common functionality for reading and writing forms to and from JSON files.</li>
 *     <li>{@link ulb.models.repositories.json.JsonExerciseFormRepository} - A class for handling the reading and writing of exercise forms to and from JSON files.</li>
 *     <li>{@link ulb.models.repositories.json.JsonProgramFormRepository} - A class for handling the reading and writing of program forms to and from JSON files.</li>
 *     <li>{@link ulb.models.repositories.json.JsonUtilities} - A utility class for reading and writing JSON files.</li>
 * </ul>
 *
 * @see ulb.models.repositories.interfaces for the interfaces these classes implement.
 * @see ulb.models for the model classes used in the application.
 */
package ulb.models.repositories.json;