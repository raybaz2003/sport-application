package ulb.controllers.specific.forms.exercises;


import ulb.controllers.core.Controller;
import ulb.controllers.core.ControllerListener;
import ulb.controllers.core.ControllerVisitor;
import ulb.models.forms.exercises.ExerciseForm;
import ulb.models.forms.exercises.ExerciseType;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.services.interfaces.IExerciseFormService;
import ulb.views.forms.exercises.viewcontrollers.ExerciseFormPreviewViewController;

import java.util.List;

/**
 * Controller for the exercise form preview view.
 */
public class ExerciseFormPreviewController extends Controller {
    private final ExerciseFormPreviewViewController viewController;
    private final IExerciseFormService exerciseFormService;

    /**
     * Constructor for the ExerciseFormPreviewController.
     *
     * @param viewController The view controller for the exercise form preview view.
     * @param mainController The main controller.
     * @throws DatabaseAccessException If an error occurs while accessing the database.
     */
    public ExerciseFormPreviewController(ExerciseFormPreviewViewController viewController, ControllerListener mainController) throws DatabaseAccessException {
        super(mainController);
        this.viewController = viewController;
        this.exerciseFormService = mainController.getExerciseFormService();
    }

    /**
     * Accepts a visitor to visit this controller
     *
     * @param visitor the visitor
     */
    @Override
    public void accept(ControllerVisitor visitor) {
        visitor.visit(this);
    }

    /**
     * Populates the form with the exercise form data.
     *
     * @param id The id of the exercise form.
     * @throws FormNotFoundException If the exercise form is not found.
     */
    public void populateForm(String id) throws FormNotFoundException {
        ExerciseForm exerciseForm = exerciseFormService.getExerciseFormById(id);
        String exerciseName = exerciseForm.getName();
        String exerciseDescription = exerciseForm.getDescription();
        String exerciseCategory = exerciseForm.getCategory();
        ExerciseType exerciseType = exerciseForm.getExerciseType();
        int exerciseDifficulty = exerciseForm.getDifficulty();
        List<String> exerciseMuscles = exerciseForm.getMuscles();
        viewController.showPreview(exerciseName, exerciseCategory, exerciseDescription, exerciseType, exerciseDifficulty, exerciseMuscles);
    }

}
