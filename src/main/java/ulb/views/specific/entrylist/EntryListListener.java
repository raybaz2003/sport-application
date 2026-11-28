package ulb.views.specific.entrylist;

import javafx.scene.layout.Pane;

import java.util.List;

/**
 * The EntryListListener interface provides methods for creating and launching forms.
 * It is used in the context of a list of entries, where each entry corresponds to a form.
 */
public interface EntryListListener {

    /**
     * Creates a new form and replaces the old pane with the new form's pane.
     *
     * @param oldPane The pane to be replaced.
     */
    void createForm(Pane oldPane);

    /**
     * Launches a form in preview mode.
     *
     * @param name The name of the form to be launched.
     * @param oldPane The pane to be replaced.
     */
    void launchFormInPreviewMode(String name, Pane oldPane);

    /**
     * Gets the name from a Form
     * @param formId the Id of the form to look for
     * @return the String representing the name of the form
     */
    String getFormName(String formId);

    /**
     * Checks if an exercise has variants
     *
     * @param formId the Id of the exercise to look for
     * @return a boolean representing if the exercise has variants
     */
    boolean formHasVariants(String formId);

    /**
     * Get the ids of the variants of a form by its id.
     *
     * @param formId The id of the form.
     * @return The list of ids of the variants of the form.
     */
    List<String> getVariantsIds(String formId);
}