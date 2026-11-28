package ulb.views.specific.entrylist;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import ulb.views.utils.Chevron;
import ulb.views.ViewConstants;
import ulb.views.utils.Alertable;

import java.util.*;

/**
 * The EntryListViewController class is responsible for managing the UI for the list of entries.
 * It provides methods for setting up the list, updating the list, and handling user interactions with the list.
 */
public class EntryListViewController extends Alertable {

    @FXML
    private ScrollPane scrollPane;
    @FXML
    private AnchorPane formAnchorPane;
    @FXML
    private Label scopeTitle;
    @FXML
    private VBox entryListVBox;

    private EntryListListener entryListListener;
    private List<String> items = new ArrayList<>();

    /**
     * Creates a new form and displays it in the formAnchorPane.
     * This method is called when the "Add Form" button is clicked.
     */
    @FXML
    private void createForm() {
        entryListListener.createForm(formAnchorPane);
    }

    /**
     * Sets up the list of entries.
     */
    public void entryListSetup() {
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        entryListVBox.setSpacing(ViewConstants.DEFAULT_VBOX_VGAP);
    }

    /**
     * Sets the listener for this view controller.
     *
     * @param listener The listener to be set.
     */
    public void setListener(EntryListListener listener) {
        this.entryListListener = listener;
    }

    /**
     * Sets the title label for this view controller (Your Exercises or Your Programs).
     *
     * @param title The title to be set.
     */
    public void setTitleLabel(String title) {
        scopeTitle.setText(title);
    }

    /**
     * Sets the ids of the items for this view controller.
     *
     * @param formIds The IDs of the items to be set.
     */
    public void setItems(List<String> formIds) {
        this.items = formIds;
    }

    /**
     * Updates the GridPane with the current items.
     */
    public void updateGridPane() {
        entryListVBox.getChildren().clear();
        for (String formId : items) {
            Button newButton = buttonAndVariantsSetup(formId, new VBox());
            entryListVBox.getChildren().add(newButton);
        }
    }

    /**
     * Sets up a button with the given parameters.
     *
     * @param formId          The Id of the form associated with the button.
     * @param expandableBox The VBox containing the expandable buttons.
     * @return The button to be set up.
     */
    private Button buttonAndVariantsSetup(String formId, VBox expandableBox) {
        Button newButton = new Button(entryListListener.getFormName(formId));
        setupExpandableBox(formId, expandableBox);
        buttonSetup(newButton, formId);
        if (entryListListener.formHasVariants(formId)) {
            newButton.setOnMouseClicked(event -> expandVariants(expandableBox, newButton));
            setupChevronLabel(newButton);
        }
        return newButton;
    }

    /**
     * Sets up the expandable box for the given button.
     *
     * @param formId         The Id of the form associated with the button.
     * @param expandableBox The VBox containing the expandable buttons.
     */
    private void setupExpandableBox(String formId, VBox expandableBox) {
        expandableBox.setVisible(false);
        expandableBox.setSpacing(5);
        if (entryListListener.formHasVariants(formId)) {
            for (String variantId : entryListListener.getVariantsIds(formId)) {
                Button variantButton = createVariantButton(variantId);
                expandableBox.getChildren().add(variantButton);
            }
        }
    }

    /**
     * Creates a variant button for the given form.
     *
     * @param variantId The id of the form to create a variant button for.
     * @return The variant button.
     */
    private Button createVariantButton(String variantId) {
        Button variantButton = new Button(entryListListener.getFormName(variantId));
        variantButton.getStyleClass().addAll(ViewConstants.EXERCISE_VARIANT_BUTTON_STYLE_CLASS, ViewConstants.LIST_BUTTON_STYLE_CLASS);
        buttonSetup(variantButton, variantId);
        return variantButton;
    }

    /**
     * Sets up the chevron label for the given button.
     *
     * @param button The button to set up the chevron label for.
     */
    private void setupChevronLabel(Button button) {
        new Chevron(button, false, false);

    }

    /**
     * Expands or collapses the variants of the given button.
     *
     * @param expandableBox The VBox containing the expandable buttons.
     * @param button        The button to toggle the expandable box for.
     */
    public void expandVariants(VBox expandableBox, Button button) {
        toggleExpandableBox(expandableBox, button, !expandableBox.isVisible());
    }

    /**
     * Toggles the visibility of the expandable box.
     *
     * @param expandableBox The VBox containing the expandable buttons.
     * @param button        The button to toggle the expandable box for.
     * @param expand        Whether to expand or collapse the box.
     */
    private void toggleExpandableBox(VBox expandableBox, Button button, boolean expand) {
        new Chevron(button, expand, false);
        expandableBox.setVisible(expand);
        if (expand) {
            entryListVBox.getChildren().add(entryListVBox.getChildren().indexOf(button) + 1, expandableBox);
        } else {
            entryListVBox.getChildren().remove(expandableBox);
        }
    }

    /**
     * Sets up a button with the given parameters.
     *
     * @param newButton The button to be set up.
     * @param formId The ID of the form associated with the button.
     */
    private void buttonSetup(Button newButton, String formId) {
        newButton.setOnAction(event -> loadFormPage(formId, false));
        newButton.getStyleClass().add(ViewConstants.LIST_BUTTON_STYLE_CLASS);
        newButton.getStyleClass().add(ViewConstants.NORMAL_FONT_SIZE_STYLE_CLASS);
        newButton.maxWidthProperty().bind(entryListVBox.widthProperty());

        GridPane.setFillWidth(newButton, true);
        GridPane.setFillHeight(newButton, true);
    }

    /**
     * Loads the form page associated with the given form id.
     *
     * @param formId The id of the form to be loaded.
     * @param isAddFormButton Whether the button clicked was the "Add Form" button.
     */
    public void loadFormPage(String formId, boolean isAddFormButton) {
        createForm();
        if (!isAddFormButton) {
            entryListListener.launchFormInPreviewMode(formId, formAnchorPane);
        }
    }
}