package ulb.views.forms.programs.listeners;


/**
 * The ProgramFormPreviewListener interface provides methods for handling button click events in the program form preview.
 * It is used in the context of a program form preview, where each button corresponds to a different exercise in the program.
 */
public interface ProgramFormPreviewListener {

    /**
     * Handles the event of an exercise button click.
     *
     * @param index The index of the exercise in the list.
     */
    void handleExerciseButtonClick(int index);

    /**
     * Launches the program.
     */
    void launchProgram();

    /**
     * Launches the program form modification.
     */
    void launchProgramFormModification();
}
