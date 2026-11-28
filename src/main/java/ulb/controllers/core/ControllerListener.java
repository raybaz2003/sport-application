package ulb.controllers.core;

import javafx.scene.layout.Pane;
import ulb.models.FxmlName;
import ulb.models.forms.common.NameLabel;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.exceptions.nullexceptions.NullRootException;
import ulb.models.services.interfaces.IExerciseFormService;
import ulb.models.services.interfaces.IProgramFormService;

import java.io.IOException;

/**
 * This interface defines the methods that a controller should implement.
 * It is used to ensure that all controllers have a consistent set of methods.
 */
public interface ControllerListener {

    /**
     * Changes the current view to a new view.
     *
     * @param fxmlName The name of the FXML file for the new view.
     * @param oldPane  The old pane to replace.
     * @throws IOException If an I/O error occurs while loading the FXML file.
     * @throws NullRootException If the root is null.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    void changeView(FxmlName fxmlName, Pane oldPane) throws IOException, NullRootException, DatabaseAccessException;

    /**
     * Sets the current scope.
     *
     * @param nameLabel The new scope.
     */
    void setScope(NameLabel nameLabel);

    /**
     * Gets the current scope.
     *
     * @return The current scope.
     */
    NameLabel getScope();

    /**
     * Updates the entry list.
     *
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    void updateEntryList() throws DatabaseAccessException;

    /**
     * Launches a form in preview mode.
     *
     * @param id The id of the form to launch.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    void launchFormInPreviewMode(String id) throws DatabaseAccessException;

    /**
     * Sets the id of the training program.
     *
     * @param id The id of the training program.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     * @throws IOException If an I/O error occurs.
     */
    void setTrainingProgramId(String id) throws DatabaseAccessException, IOException;

    /**
     * Launches the training program with a given program form.
     *
     * @param programFormId The id of the program form.
     */
    void launchProgramFormWithInitialData(String programFormId) throws DatabaseAccessException;

    /**
     * Gets the exercise form service.
     *
     * @return The exercise form service.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    IExerciseFormService getExerciseFormService() throws DatabaseAccessException;

    /**
     * Gets the program form service.
     *
     * @return The program form service.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    IProgramFormService getProgramFormService() throws DatabaseAccessException;

    /**
     * Exits the program.
     */
    void exitProgram();
}