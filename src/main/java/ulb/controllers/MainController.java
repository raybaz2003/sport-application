package ulb.controllers;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import ulb.AppLogger;
import ulb.controllers.core.Controller;
import ulb.controllers.core.ControllerListener;
import ulb.controllers.core.ControllerVisitor;
import ulb.controllers.factories.*;
import ulb.controllers.factories.forms.exercises.ExerciseFormControllerFactory;
import ulb.controllers.factories.forms.exercises.ExerciseFormPreviewControllerFactory;
import ulb.controllers.factories.forms.programs.ProgramFormControllerFactory;
import ulb.controllers.factories.forms.programs.ProgramFormPreviewControllerFactory;
import ulb.controllers.specific.forms.exercises.ExerciseFormPreviewController;
import ulb.controllers.specific.forms.programs.ProgramFormController;
import ulb.controllers.specific.forms.programs.ProgramFormPreviewController;
import ulb.controllers.specific.EntryListController;
import ulb.controllers.specific.TrainingController;
import ulb.models.FxmlName;
import ulb.models.ModelConstants;
import ulb.models.forms.common.NameLabel;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.exceptions.nullexceptions.NullRootException;
import ulb.models.exceptions.nullexceptions.NullStageException;
import ulb.models.services.implementations.ServiceFactory;
import ulb.models.services.interfaces.IExerciseFormService;
import ulb.models.services.interfaces.IProgramFormService;
import ulb.views.utils.WindowStarter;

import java.io.IOException;
import java.util.Map;

/**
 * This class is the main controller for the application.
 * It is responsible for managing the application's views and controllers.
 */
public class MainController extends Application implements ControllerListener, ControllerVisitor {

    private NameLabel currentScope;
    private Stage currentStage;
    private final Map<FxmlName, ControllerFactory> controllerFactories = Map.of(
            FxmlName.MAIN, new SidebarControllerFactory(),
            FxmlName.EXERCISES_OR_PROGRAMS, new EntryListControllerFactory(),
            FxmlName.EXERCISE_FORM, new ExerciseFormControllerFactory(),
            FxmlName.EXERCISE_FORM_PREVIEW, new ExerciseFormPreviewControllerFactory(),
            FxmlName.PROGRAM_FORM, new ProgramFormControllerFactory(),
            FxmlName.PROGRAM_FORM_PREVIEW, new ProgramFormPreviewControllerFactory(),
            FxmlName.TRAINING_START, new TrainingControllerFactory()
    );
    private EntryListController currentEntryListController;
    private ExerciseFormPreviewController currentExerciseFormPreviewController;
    private ProgramFormPreviewController currentProgramFormPreviewController;
    private ProgramFormController currentProgramFormController;
    private TrainingController currentTrainingController;
    private final ServiceFactory serviceFactory = new ServiceFactory();
    private final WindowStarter windowStarter = new WindowStarter();


    /**
     * The entry point of the JavaFX application.
     * Launches the application and starts the JavaFX runtime.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            AppLogger.start(); // This does not throw an exception, if it fails, it logs the error and exits the application
            launch(args);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
        }
    }

    /**
     * Starts the JavaFX application.
     *
     * @param stage the primary stage for this application
     * @throws Exception if an error occurs during application start
     */
    @Override
    public void start(Stage stage) throws Exception {
        if (stage == null) {
            throw new NullStageException();
        }
        currentStage = stage;

        loadViewAndController(FxmlName.MAIN, null);
        AppLogger.info("App started");
    }

    /**
     * Loads a view and its controller.
     *
     * @param fxmlName the name of the FXML file for the view
     * @param oldPane the old pane to replace
     * @throws IOException if an I/O error occurs when loading the view
     * @throws NullRootException if the root is null
     * @throws DatabaseAccessException if an error occurs while accessing the database
     */
    private void loadViewAndController(FxmlName fxmlName, Pane oldPane) throws NullRootException, DatabaseAccessException, IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(String.format(ModelConstants.FILE_PATH_TEXT_FORMAT, "", "", fxmlName.getPath(), ".fxml")));
        Parent root = fxmlLoader.load();
        if (controllerFactories.containsKey(fxmlName)) {        // No need to create a new controller for ONGOING_EXERCISE, PAUSE, TRAINING_END
            initializeController(fxmlName, fxmlLoader);
        }
        configureView(fxmlName, oldPane, root, fxmlLoader);
    }

    /**
     * Initializes a controller.
     *
     * @param fxmlName the name of the FXML file for the view
     * @param fxmlLoader the FXML loader
     * @throws DatabaseAccessException if an error occurs while accessing the database
     */
    private void initializeController(FxmlName fxmlName, FXMLLoader fxmlLoader) throws DatabaseAccessException {
        ControllerFactory controllerFactory = controllerFactories.get(fxmlName);
        Controller currentController = controllerFactory.create(fxmlLoader, this);
        currentController.accept(this);
        // This is the visitor pattern, it is used to set the current controller in the visitor,
        // which is the MainController in this case. It replaces the need for a
        // switch statement with instanceof checks.
    }

    /**
     * Configures the view.
     *
     * @param fxmlName the name of the FXML file for the view
     * @param oldPane the old pane to replace
     * @param root the root of the view
     * @param fxmlLoader the FXML loader
     * @throws NullRootException if the root is null
     */
    private void configureView(FxmlName fxmlName, Pane oldPane, Parent root, FXMLLoader fxmlLoader) throws NullRootException {
        switch (fxmlName) {
            case MAIN, TRAINING_START -> windowStarter.setupWindow(currentStage, root);
            case EXERCISES_OR_PROGRAMS, PROGRAM_FORM, EXERCISE_FORM, EXERCISE_FORM_PREVIEW, PROGRAM_FORM_PREVIEW ->
                    replacePane(oldPane, root);
            case ONGOING_EXERCISE, PAUSE, TRAINING_END -> handleTrainingViewControllerSwitch(fxmlLoader, root);
        }
    }

    /**
     * Handles the switch to the training view controller.
     *
     * @param fxmlLoader the FXML loader
     * @param root the root of the view
     */
    private void handleTrainingViewControllerSwitch(FXMLLoader fxmlLoader, Parent root) {
        currentTrainingController.setTrainingViewController(fxmlLoader.getController());
        windowStarter.setupWindow(currentStage, root);
    }

    /**
     * Replaces an old pane with a new root.
     *
     * @param oldRoot the root of the old pane to replace
     * @param newRoot the new root to replace the old pane with
     * @throws NullRootException if the root is null
     */
    private void replacePane(Pane oldRoot, Parent newRoot) throws NullRootException {
        oldRoot.getChildren().clear();
        if (newRoot == null) {
            throw new NullRootException();
        }
        AnchorPane.setTopAnchor(newRoot, 0.0);
        AnchorPane.setRightAnchor(newRoot, 0.0);
        AnchorPane.setBottomAnchor(newRoot, 0.0);
        AnchorPane.setLeftAnchor(newRoot, 0.0);
        oldRoot.getChildren().add(newRoot);
    }

    /**
     * Changes the view.
     *
     * @param fxmlName the name of the FXML file for the new view
     * @param oldPane the old pane to replace
     * @throws IOException if an I/O error occurs when loading the view
     * @throws NullRootException if the root is null
     * @throws DatabaseAccessException if an error occurs while accessing the database
     */
    @Override
    public void changeView(FxmlName fxmlName, Pane oldPane) throws IOException, NullRootException, DatabaseAccessException {
        AppLogger.info("Changing view to " + fxmlName.getPath());
        loadViewAndController(fxmlName, oldPane);
    }

    /**
     * Sets the current scope.
     *
     * @param nameLabel the new scope
     */
    @Override
    public void setScope(NameLabel nameLabel) {
        currentScope = nameLabel;
    }

    /**
     * Gets the current scope.
     *
     * @return The current scope.
     */
    @Override
    public NameLabel getScope() {
        return currentScope;
    }

    /**
     * Updates the entry list.
     *
     * @throws DatabaseAccessException if an error occurs while accessing the database
     */
    @Override
    public void updateEntryList() throws DatabaseAccessException {
        currentEntryListController.populateEntryListView();
    }

    /**
     * Launches a form in preview mode.
     *
     * @param id the id of the form to launch
     * @throws DatabaseAccessException if an error occurs while accessing the database
     */
    @Override
    public void launchFormInPreviewMode(String id) throws DatabaseAccessException {
        AppLogger.info("Launching " + currentScope.getId() + " form in preview mode. ID: " + id);
        if (currentScope == NameLabel.EXERCISE) {
            currentExerciseFormPreviewController.populateForm(id);
        } else if (currentScope == NameLabel.PROGRAM) {
            currentProgramFormPreviewController.setProgramFormId(id);
            currentProgramFormPreviewController.populateForm();
        }
    }

    /**
     * Sets the id of the training program.
     * This is used to set the training program for the training view.
     *
     * @param id the id of the training program
     * @throws DatabaseAccessException if an error occurs while accessing the database
     */
    @Override
    public void setTrainingProgramId(String id) throws DatabaseAccessException {
        currentTrainingController.setTrainingProgramById(id);
    }

    /**
     * Launches a program form with initial data.
     *
     * @param programFormId the id of the program form
     * @throws DatabaseAccessException if an error occurs while accessing the database
     */
    @Override
    public void launchProgramFormWithInitialData(String programFormId) throws DatabaseAccessException {
        currentProgramFormController.setupInitialProgram(programFormId);
    }

    /**
     * Gets the exercise form service.
     *
     * @return The exercise form service.
     */
    @Override
    public IExerciseFormService getExerciseFormService() throws DatabaseAccessException {
        return serviceFactory.getExerciseFormService();
    }

    /**
     * Gets the program form service.
     *
     * @return The program form service.
     */
    @Override
    public IProgramFormService getProgramFormService() throws DatabaseAccessException {
        return serviceFactory.getProgramFormService();
    }

    /**
     * Exits the program.
     */
    @Override
    public void exitProgram() {
        AppLogger.info("Exiting program");
        currentStage.close();
    }

    /**
     * Visits an entryListController. (Visitor pattern)
     *
     * @param controller the controller to visit
     */
    @Override
    public void visit(EntryListController controller) {
        currentEntryListController = controller;
    }

    /**
     * Visits an exerciseFormPreviewController. (Visitor pattern)
     *
     * @param controller the controller to visit
     */
    @Override
    public void visit(ExerciseFormPreviewController controller) {
        currentExerciseFormPreviewController = controller;
    }

    /**
     * Visits a programFormPreviewController. (Visitor pattern)
     *
     * @param controller the controller to visit
     */
    @Override
    public void visit(ProgramFormPreviewController controller) {
        currentProgramFormPreviewController = controller;
    }

    /**
     * Visits a trainingController. (Visitor pattern)
     *
     * @param controller the controller to visit
     */
    @Override
    public void visit(TrainingController controller) {
        currentTrainingController = controller;
    }

    /**
     * Visits a programFormController. (Visitor pattern)
     *
     * @param programFormController the controller to visit
     */
    @Override
    public void visit(ProgramFormController programFormController) {
        currentProgramFormController = programFormController;
    }
}