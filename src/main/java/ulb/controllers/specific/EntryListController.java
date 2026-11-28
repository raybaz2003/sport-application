package ulb.controllers.specific;

import javafx.scene.layout.Pane;
import ulb.AppLogger;
import ulb.controllers.core.Controller;
import ulb.controllers.core.ControllerListener;
import ulb.controllers.core.ControllerVisitor;
import ulb.models.*;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.forms.common.NameLabel;
import ulb.models.services.interfaces.IExerciseFormService;
import ulb.models.services.interfaces.IProgramFormService;
import ulb.views.specific.entrylist.EntryListListener;
import ulb.views.specific.entrylist.EntryListViewController;

import java.util.*;

/**
 * This class is responsible for controlling the entry list view.
 * It implements the EntryListListener interface to handle events from the view.
 */
public class EntryListController extends Controller implements EntryListListener {
    private final EntryListViewController entryListViewController;
    private final NameLabel scope;
    private final IExerciseFormService exerciseFormService;
    private final IProgramFormService programFormService;

    /**
     * Constructs an EntryListController.
     *
     * @param entryListViewController The view controller for the entry list view.
     * @param mainController          The main controller.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public EntryListController(EntryListViewController entryListViewController, ControllerListener mainController) throws DatabaseAccessException {
        super(mainController);
        this.entryListViewController = entryListViewController;
        this.scope = mainController.getScope();
        this.exerciseFormService = mainController.getExerciseFormService();
        this.programFormService = mainController.getProgramFormService();
        this.entryListViewController.setListener(this);
        this.entryListViewController.setTitleLabel(scope.getName());
        this.entryListViewController.entryListSetup();
        populateEntryListView();
    }

    /**
     * Accepts a visitor. (Visitor Design Pattern)
     *
     * @param visitor The visitor to accept.
     */
    @Override
    public void accept(ControllerVisitor visitor) {
        visitor.visit(this);
    }

    /**
     * Populates the entry list view with items.
     *
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public void populateEntryListView() throws DatabaseAccessException {
        List<String> items = readItems();
        if (scope == NameLabel.EXERCISE) {
            items = sortItems(items);
        }
        entryListViewController.setItems(items);
        entryListViewController.updateGridPane();
    }

    /**
     * Sorts the items based on their category.
     * Generic exercises are followed by their variants.
     *
     * @param items The items to sort.
     * @return A List of Form objects.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private List<String> sortItems(List<String> items) throws DatabaseAccessException {
        List<String> sortedItems = new ArrayList<>();
        for (String item : items) {
            addExerciseAndVariants(item, sortedItems);
        }
        return sortedItems;
    }

    /**
     * Adds an exercise to the list of sorted items if it is a generic exercise.
     *
     * @param exerciseId  The ID of the exercise to add.
     * @param sortedItems The list of sorted items.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private void addExerciseAndVariants(String exerciseId, List<String> sortedItems) throws DatabaseAccessException {
        if (exerciseFormService.isGenericExercise(exerciseId)) {             // Empty category -> generic exercise
            sortedItems.add(exerciseId);
        }
    }

    /**
     * Reads the Ids of items from the database based on the scope using the appropriate service.
     *
     * @return A List of String representing IDs from Form objects.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private List<String> readItems() throws DatabaseAccessException {
        List<String> items = new ArrayList<>();
        if (scope == NameLabel.EXERCISE) {
            items = exerciseFormService.readExerciseFormsIds();
        } else if (scope == NameLabel.PROGRAM) {
            items = programFormService.readProgramFormsIds();
        }
        return items;
    }

    /**
     * Calls the main controller to change the view to the form creation view.
     *
     * @param oldPane The old pane to replace.
     */
    @Override
    public void createForm(Pane oldPane) {
        FxmlName fxmlName = scope == NameLabel.EXERCISE ? FxmlName.EXERCISE_FORM : FxmlName.PROGRAM_FORM;
        changeView(fxmlName, oldPane, entryListViewController);
    }

    /**
     * Calls the main controller to change the view to the form preview view.
     *
     * @param id The id of the form to launch.
     * @param oldPane The old pane to replace.
     */
    @Override
    public void launchFormInPreviewMode(String id, Pane oldPane) {
        try {
            FxmlName fxmlName = scope == NameLabel.EXERCISE ? FxmlName.EXERCISE_FORM_PREVIEW : FxmlName.PROGRAM_FORM_PREVIEW;
            changeView(fxmlName, oldPane, entryListViewController);
            mainController.launchFormInPreviewMode(id);
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_FORM_DEFAULT_MESSAGE , e);
            entryListViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            entryListViewController.showAlert(e);
        }
    }

    /**
     * Gets the name from a Form
     *
     * @param formId the Id of the form to look for
     * @return the String representing the name of the form
     */
    @Override
    public String getFormName(String formId) {
        try {
            return scope == NameLabel.EXERCISE ? exerciseFormService.getExerciseNameById(formId) : programFormService.getProgramNameById(formId);
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_FORM_DEFAULT_MESSAGE, e);
            entryListViewController.showAlert(e);
            return "";
        }
    }

    /**
     * Checks if an exercise has variants
     *
     * @param formId the Id of the exercise to look for
     * @return a boolean representing if the exercise has variants
     */
    @Override
    public boolean formHasVariants(String formId) {
        return exerciseFormService.exerciseHasVariants(formId);
    }

    /**
     * Get the ids of the variants of a form by its id.
     *
     * @param formId The id of the form.
     * @return The list of ids of the variants of the form.
     */
    @Override
    public List<String> getVariantsIds(String formId) {
        try {
            return exerciseFormService.readCategoryVariants(exerciseFormService.getExerciseNameById(formId));
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_LOADING_FORM_DEFAULT_MESSAGE, e);
            entryListViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            entryListViewController.showAlert(e);
        }
        return new ArrayList<>();
    }
}