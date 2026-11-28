package ulb.views.forms.exercises.viewcontrollers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import ulb.models.forms.exercises.ExerciseType;
import ulb.models.exceptions.invalidfields.InvalidCategoryException;
import ulb.models.exceptions.invalidfields.InvalidDescriptionException;
import ulb.models.exceptions.invalidfields.InvalidFieldException;
import ulb.models.exceptions.invalidfields.InvalidNameException;
import ulb.views.forms.exercises.customcomponents.MusclesGridPane;
import ulb.views.ViewConstants;
import ulb.views.forms.exercises.listeners.ExerciseFormListener;
import ulb.views.forms.FormViewController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * The ExerciseFormViewController class is responsible for managing the UI for the exercise form.
 * It provides methods for handling user interactions with the form and updating the form's fields.
 */
public class ExerciseFormViewController extends FormViewController {
    @FXML
    private AnchorPane exerciseFormRootAnchorPane;
    @FXML
    private RadioButton radioButtonReps;
    @FXML
    private RadioButton radioButtonDist;
    @FXML
    private RadioButton radioButtonDur;
    @FXML
    private TextField muscleTextField;
    @FXML
    private ToggleGroup exerciseTypeToggleGroup;
    @FXML
    private TextField categoryTextField;
    @FXML
    private TextField suggestionTextField;
    @FXML
    private GridPane muscleGridPane;
    private ExerciseFormListener listener;
    private List<String> categories = new ArrayList<>();
    private String currentSuggestion = "";
    private MusclesGridPane musclesGridPaneHandler;

    /**
     * Handles the action of pressing the muscleButton.
     * This method adds a new muscle to the muscle list and updates the muscleGridPane.
     */
    @FXML
    public void handleMuscleButtonClick() {
        if (!muscleTextField.isVisible()) {
            muscleTextField.setVisible(true);
        } else {
            if (!muscleTextField.getText().isEmpty()) {
                listener.onMuscleAdded(muscleTextField.getText());
                muscleTextField.clear();
                muscleTextField.setVisible(false);
            }
        }
    }

    /**
     * Handles the action of clicking the submit button.
     * This method validates the form submission, cleans the fields, and loads a new form.
     */
    @FXML
    public void handleSubmitButton() {
        resetErrorsStyle();
        listener.submitForm();
    }

    /**
     * Returns the root pane of the view controller.
     *
     * @return The root pane of the view controller.
     */
    @Override
    public AnchorPane getRootPane() {
        return exerciseFormRootAnchorPane;
    }

    /**
     * Sets the listener for this view controller.
     *
     * @param listener The listener to be set.
     */
    public void setListener(ExerciseFormListener listener) {
        this.listener = listener;
    }

    /**
     * Sets the labels for the radio buttons.
     */
    public void setRadioButtonsLabels() {
        radioButtonReps.setText(ExerciseType.REPETITIONS.getRadioButtonLabel());
        radioButtonDist.setText(ExerciseType.DISTANCE.getRadioButtonLabel());
        radioButtonDur.setText(ExerciseType.DURATION.getRadioButtonLabel());
    }

    /**
     * Makes the musclesGridPane.
     */
    public void makeMusclesGridPane(List<String> muscles, List<String> selectedMuscles) {
        musclesGridPaneHandler = new MusclesGridPane(muscleGridPane, muscles, false, listener);
        setSelectedMuscles(selectedMuscles);
    }

    /**
     * Sets the selected muscles in the musclesGridPane.
     *
     * @param selectedMuscles The selected muscles to be set.
     */
    public void setSelectedMuscles(List<String> selectedMuscles) {
        musclesGridPaneHandler.setSelectedMuscles(selectedMuscles);
    }

    /**
     * Returns the correct textInputControl associated with the given exception.
     *
     * @param exception The exception to get the textInputControl for.
     * @return The textInputControl associated with the given exception.
     */
    @Override
    protected TextInputControl getTextFieldAssociatedWithException(InvalidFieldException exception) {
        HashMap<Class<? extends InvalidFieldException>, TextInputControl> exceptionToTextField = new HashMap<>();
        exceptionToTextField.put(InvalidNameException.class, nameField);
        exceptionToTextField.put(InvalidDescriptionException.class, descriptionField);
        exceptionToTextField.put(InvalidCategoryException.class, categoryTextField);

        return exceptionToTextField.get(exception.getClass());
    }

    /**
     * Returns the text in the nameField.
     *
     * @return The text in the nameField.
     */
    public String getNameField() {
        return nameField.getText();
    }

    /**
     * Returns the text in the descriptionField.
     *
     * @return The text in the descriptionField.
     */
    public String getDescriptionField() {
        return descriptionField.getText();
    }

    /**
     * Returns the rating in the difficultyRating.
     *
     * @return The rating in the difficultyRating.
     */
    public int getDifficultyRating() {
        return (int) difficultyRating.getRating();
    }

    /**
     * Returns the exercise type selected in the exerciseTypeToggleGroup.
     * If no toggle is selected, returns ExerciseType.ERROR.
     *
     * @return The selected exercise type.
     */
    public ExerciseType getExerciseType() {
        RadioButton selectedToggle = (RadioButton) exerciseTypeToggleGroup.getSelectedToggle();
        if (selectedToggle == null) {
            return ExerciseType.ERROR;
        }
        for (ExerciseType type : ExerciseType.values()) {
            if (type.getRadioButtonLabel().equals(selectedToggle.getText())) {
                return type;
            }
        }
        return ExerciseType.ERROR;
    }

    /**
     * Sets up the auto-completion for the categoryTextField.
     */
    public void setupAutoCompletion(){
        setSuggestionTextFieldStyle();
        categoryTextField.textProperty().addListener((observable, oldValue, newValue) -> suggestionTextField.setText(getSuggestion(newValue)));
        categoryTextField.addEventFilter(KeyEvent.KEY_PRESSED, this::setTabAsListenerToFillTextField);
    }

    /**
     * Sets the style of the suggestionTextField.
     */
    private void setSuggestionTextFieldStyle() {
        suggestionTextField.setEditable(false);
        suggestionTextField.setMouseTransparent(true);
        suggestionTextField.setFocusTraversable(false);
    }

    /**
     * Sets the tab key as a listener to fill the categoryTextField.
     *
     * @param event The key event.
     */
    private void setTabAsListenerToFillTextField(KeyEvent event) {
        if (event.getCode() == KeyCode.TAB) {
            if (!currentSuggestion.isEmpty()) {
                categoryTextField.setText(currentSuggestion);
                categoryTextField.positionCaret(currentSuggestion.length());
            }
            event.consume(); // Consume the event to prevent default behavior
        }
    }

    /**
     * Returns the best suggestion for the input.
     *
     * @param input The input to be completed.
     * @return The best suggestion for the input.
     */
    private String getSuggestion(String input) {
        if (!input.isEmpty()) {
            for (String s : categories) {
                if (s.toLowerCase().startsWith(input.toLowerCase())) {
                    currentSuggestion = s;
                    return input + s.substring(input.length());
                }
            }
        }
        currentSuggestion = "";
        return currentSuggestion;
    }

    /**
     * Sets the categories for this view controller.
     *
     * @param categories The categories to be set.
     */
    public void setCategories(List<String> categories) {
        this.categories = categories;
    }

    /**
     * Returns the text in the categoryField.
     *
     * @return The text in the categoryField.
     */
    public String getCategoryField() {
        return categoryTextField.getText();
    }

    /**
     * Resets the style of the error fields.
     */
    @Override
    protected void resetErrorsStyle() {
        super.resetErrorsStyle();
        categoryTextField.setStyle(ViewConstants.BORDER_STYLE_TRANSPARENT);
    }
}
