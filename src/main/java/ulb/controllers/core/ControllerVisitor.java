package ulb.controllers.core;

import ulb.controllers.specific.EntryListController;
import ulb.controllers.specific.TrainingController;
import ulb.controllers.specific.forms.exercises.ExerciseFormPreviewController;
import ulb.controllers.specific.forms.programs.ProgramFormController;
import ulb.controllers.specific.forms.programs.ProgramFormPreviewController;

/**
 * Interface for the visitor pattern to visit all controllers.
 */
public interface ControllerVisitor {

    /**
     * Visits an entryListController.
     *
     * @param controller the controller to visit
     */
    void visit(EntryListController controller);

    /**
     * Visits an exerciseFormController.
     *
     * @param controller the controller to visit
     */
    void visit(ExerciseFormPreviewController controller);

    /**
     * Visits a programFormPreviewController.
     *
     * @param controller the controller to visit
     */
    void visit(ProgramFormPreviewController controller);

    /**
     * Visits a trainingController.
     *
     * @param controller the controller to visit
     */
    void visit(TrainingController controller);

    /**
     * Visits a programFormController.
     *
     * @param programController the controller to visit
     */
    void visit(ProgramFormController programController);
}
