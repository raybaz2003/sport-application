package ulb.controllers.specific.forms.exercises;

import ulb.AppLogger;
import ulb.controllers.core.ControllerListener;
import ulb.controllers.specific.forms.FormController;
import ulb.models.*;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.forms.common.ValidationResult;
import ulb.models.services.interfaces.IExerciseFormService;
import ulb.views.forms.exercises.listeners.ExerciseFormListener;
import ulb.views.forms.exercises.viewcontrollers.ExerciseFormViewController;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * This class is responsible for controlling the exercise form view.
 * It implements the ExerciseFormListener interface to handle events from the view.
 */
public class ExerciseFormController extends FormController implements ExerciseFormListener {

    private final ExerciseFormViewController exerciseFormViewController;
    private final IExerciseFormService exerciseFormService;
    private final Set<String> selectedMuscles = new HashSet<>();

    /**
     * Constructs an ExerciseFormController.
     *
     * @param viewController The view controller for the exercise form view.
     * @param mainController The main controller.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public ExerciseFormController(ExerciseFormViewController viewController, ControllerListener mainController) throws DatabaseAccessException {
        super(mainController, viewController, FxmlName.EXERCISE_FORM_PREVIEW);
        this.exerciseFormViewController = viewController;
        this.exerciseFormService = mainController.getExerciseFormService();
        setupViewController();
    }

    /**
     * Sets up the view controller.
     *
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    private void setupViewController() throws DatabaseAccessException {
        exerciseFormViewController.setListener(this);
        exerciseFormViewController.setRadioButtonsLabels();
        exerciseFormViewController.makeMusclesGridPane(exerciseFormService.readMuscles(), List.copyOf(selectedMuscles));
        exerciseFormViewController.setCategories(exerciseFormService.readCategories());
        exerciseFormViewController.setupAutoCompletion();
    }


    /**
     * Handles the event of a muscle button click.
     *
     * @param muscle The muscle associated with the button.
     */
    @Override
    public void handleMuscleButtonClick(String muscle) {
        if (!selectedMuscles.remove(muscle)) {
            selectedMuscles.add(muscle);
        }
        exerciseFormViewController.setSelectedMuscles(List.copyOf(selectedMuscles));
    }

    /**
     * Handles the event of a muscle being added.
     *
     * @param newMuscle The new muscle to add
     */
    @Override
    public void onMuscleAdded(String newMuscle) {
        try {
            exerciseFormViewController.makeMusclesGridPane(exerciseFormService.saveNewMuscle(newMuscle), List.copyOf(selectedMuscles));
        } catch (DatabaseAccessException e) {
            AppLogger.warning(ModelConstants.ERROR_ADDING_MUSCLE_DEFAULT_MESSAGE, e);
            exerciseFormViewController.showAlert(e);
        } catch (Exception e) {
            AppLogger.severe(ModelConstants.UNEXPECTED_ERROR_DEFAULT_MESSAGE, e);
            exerciseFormViewController.showAlert(e);
        }
    }

    /**
     * Creates and validates the exercise form.
     *
     * @return The result of the validation.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    @Override
    protected ValidationResult createAndValidateForm() throws DatabaseAccessException {
        return exerciseFormService.createExerciseForm(
                exerciseFormViewController.getNameField(),
                exerciseFormViewController.getDescriptionField(),
                exerciseFormViewController.getDifficultyRating(),
                exerciseFormViewController.getExerciseType(),
                exerciseFormViewController.getCategoryField(),
                List.copyOf(selectedMuscles)
        );
    }

}