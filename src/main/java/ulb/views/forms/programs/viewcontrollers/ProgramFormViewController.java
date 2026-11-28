package ulb.views.forms.programs.viewcontrollers;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import ulb.models.forms.programs.ExerciseInProgram;
import ulb.models.forms.exercises.ExerciseType;
import ulb.models.exceptions.invalidfields.*;
import ulb.views.utils.Chevron;
import ulb.views.ViewConstants;
import ulb.views.forms.programs.customcomponents.exercisedetails.components.ExerciseDetailsFXMLComponents;
import ulb.views.forms.programs.customcomponents.exercisedetails.components.ExerciseDetailsPane;
import ulb.views.forms.programs.customcomponents.exercisedetails.listeners.ExerciseDetailsPaneListener;
import ulb.views.forms.programs.customcomponents.exerciseselection.components.*;
import ulb.views.forms.programs.customcomponents.exerciseselection.listeners.DeleteButtonListener;
import ulb.views.forms.programs.customcomponents.exerciseselection.listeners.ExerciseInProgramButtonListener;
import ulb.views.forms.programs.customcomponents.exerciseselection.listeners.ProgramExercisesVBoxListener;
import ulb.views.forms.programs.listeners.ProgramFormListener;
import ulb.views.forms.programs.customcomponents.exerciseselection.listeners.ExerciseToBeAddedButtonListener;
import ulb.views.forms.FormViewController;

import java.util.HashMap;
import java.util.List;


/**
 * The ProgramFormViewController class is responsible for managing the UI for the program form.
 * It provides methods for handling user interactions with the form and updating the form's fields.
 */
public class ProgramFormViewController extends FormViewController implements
        ExerciseToBeAddedButtonListener, ExerciseInProgramButtonListener,
        ProgramExercisesVBoxListener, DeleteButtonListener, ExerciseDetailsPaneListener {
    @FXML
    private AnchorPane programFormRootAnchorPane;
    @FXML
    private AnchorPane exerciseDetailsAnchorPane;
    @FXML
    private PauseToBeAddedButton pauseButton;
    @FXML
    private Button submitProgramButton;
    @FXML
    private DeleteButton deleteExerciseButton;
    @FXML
    private Button registerDetailsButton;
    @FXML
    private ScrollPane exerciseListScrollPane;
    @FXML
    private ScrollPane programExerciseListScrollPane;
    @FXML
    private VBox exerciseListVBox;
    @FXML
    private ProgramExercisesVBox programExerciseListVBox;
    @FXML
    private TextField specificParameterTextField;
    @FXML
    private TextField pauseTextField;
    @FXML
    private TextField seriesTextField;
    @FXML
    private Label selectedExerciseLabel;
    @FXML
    private Label exerciseTypeLabel;
    @FXML
    private Label pauseLabel;
    @FXML
    private Label seriesLabel;

    private ProgramFormListener listener;
    private ExerciseDetailsPane exerciseDetailsPane;

    /**
     * Initializes the controller.
     */
    @FXML
    private void initialize() {
        exerciseDetailsPaneSetup();
        setupObservers();
        setupVisuals();
        programExerciseListVBox.setup();
    }

    /**
     * Sets up the exerciseDetailsPane class.
     */
    private void exerciseDetailsPaneSetup() {
        ExerciseDetailsFXMLComponents exerciseDetailsFXMLComponents = new ExerciseDetailsFXMLComponents(exerciseDetailsAnchorPane, specificParameterTextField,
                pauseTextField, seriesTextField, registerDetailsButton,
                exerciseTypeLabel, pauseLabel, seriesLabel, selectedExerciseLabel);
        exerciseDetailsPane = new ExerciseDetailsPane(exerciseDetailsFXMLComponents, this);
    }

    /**
     * Sets up the observers for this view controller.
     */
    private void setupObservers() {
        programExerciseListVBox.setViewListener(this);
        deleteExerciseButton.setListener(this);
    }

    /**
     * Sets up the visuals for this view controller.
     */
    private void setupVisuals() {
        setupDynamicButtons();
        setupScrollsPanes();
    }

    /**
     * Sets up the dynamic buttons for this view controller.
     */
    private void setupDynamicButtons() {
        programFormRootAnchorPane.widthProperty().addListener((observable, oldValue, newValue) ->
                setupButtonsWidthDynamics(newValue.doubleValue())
        );
        setupSubmitButton();
    }

    /**
     * Sets up the submit button for this view controller.
     */
    private void setupSubmitButton() {
        AnchorPane.setTopAnchor(submitProgramButton, ViewConstants.SUBMIT_BUTTON_BOTTOM_TOP_CONSTRAINTS);
        AnchorPane.setBottomAnchor(submitProgramButton, ViewConstants.SUBMIT_BUTTON_BOTTOM_TOP_CONSTRAINTS);
        submitProgramButton.setOnAction(event -> submitProgram());
    }

    /**
     * Sets up the width of the buttons based on the width of the view.
     *
     * @param value The width of the view.
     */
    private void setupButtonsWidthDynamics(double value) {
        setupSubmitButtonWidth(value);
        pauseButton.setupButtonWidth(value);
    }

    /**
     * Sets up the width of the submit button based on the width of the view.
     *
     * @param value The width of the view.
     */
    private void setupSubmitButtonWidth(double value) {
        double horizontalConstraint = Math.max(value * ViewConstants.EXERCISES_LIST_SCENE_WIDTH_RATIO,
                (value - ViewConstants.SUBMIT_BUTTON_MAX_WIDTH) / 2);
        AnchorPane.setLeftAnchor(submitProgramButton, horizontalConstraint);
        AnchorPane.setRightAnchor(submitProgramButton, horizontalConstraint);
    }

    /**
     * Sets up the scroll pane by disabling the vertical and horizontal scroll bars
     * and setting the vertical gap for the grid panes.
     */
    private void setupScrollsPanes() {
        exerciseListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        exerciseListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        programExerciseListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        programExerciseListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    }

    /**
     * Sets up the initial data for the program form.
     *
     * @param programName The name of the program form to be set.
     * @param programDescription The description of the program form to be set.
     * @param programDifficulty The difficulty of the program form to be set.
     */
    public void setupInitialData(String programName, String programDescription, int programDifficulty) {
        nameField.setText(programName);
        descriptionField.setText(programDescription);
        difficultyRating.setRating(programDifficulty);
    }

    /**
     * Add a new ExerciseInProgramButton of an existing exercise in the ProgramForm.
     *
     * @param index The index of the exercise.
     * @param exerciseName The name of the exercise.
     */
    public void addExistingExerciseButton(int index, String exerciseName) {
        ExerciseInProgramButton exerciseInProgramButton = new ExerciseInProgramButton();
        exerciseInProgramButton.setText(exerciseName);
        exerciseInProgramButton.setExerciseIndex(index);
        exerciseInProgramButton.setViewListener(this);
        programExerciseListVBox.addExerciseButton(exerciseInProgramButton);
    }

    /**
     * Sets the listener for this view controller.
     *
     * @param listener The listener to be set.
     */
    public void setListener(ProgramFormListener listener) {
        this.listener = listener;
    }

    /**
     * Submits the program form.
     */
    private void submitProgram() {
        resetErrorsStyle();
        listener.submitForm();
    }

    /**
     * Shows the delete button.
     *
     * @param isVisible True if the delete button should be visible, false otherwise.
     */
    @Override
    public void setDeleteButtonVisibility(boolean isVisible) {
        deleteExerciseButton.setVisible(isVisible);
    }

    /**
     * Creates an exercise in program button.
     *
     * @param exerciseToBeAddedIndex index of the exercise to be added
     * @param placeIndex             index of the place where the exercise should be added
     * @return The created exercise in program button.
     */
    @Override
    public ExerciseInProgramButton createExerciseInProgram(int exerciseToBeAddedIndex, int placeIndex) {
        listener.addExerciseInProgram(exerciseToBeAddedIndex, placeIndex);
        ExerciseInProgramButton exerciseInProgramButton = new ExerciseInProgramButton();
        exerciseInProgramButton.setExerciseIndex(placeIndex);
        exerciseInProgramButton.setViewListener(this);
        String buttonText = exerciseToBeAddedIndex == -1 ? "PAUSE" :
                ((Button) exerciseListVBox.getChildren().get(exerciseToBeAddedIndex)).getText();
        exerciseInProgramButton.setText(buttonText);
        return exerciseInProgramButton;
    }

    /**
     * Switches the exercise in program position.
     *
     * @param oldExerciseIndex The old index of the exercise.
     * @param newExerciseIndex The new index of the exercise.
     */
    @Override
    public void switchExerciseInProgramPosition(int oldExerciseIndex ,int newExerciseIndex){
        listener.switchExercisePositionInProgram(oldExerciseIndex, newExerciseIndex);
    }

    /**
     * Creates a pause exercise.
     *
     * @param placeIndex The index of the place where the exercise should be added.
     * @return The created pause exercise.
     */
    @Override
    public ExerciseInProgramButton createPauseExercise(int placeIndex) {
        return createExerciseInProgram(-1, placeIndex);
    }

    /**
     * Removes an exercise from the program.
     *
     * @param exerciseIndex The index of the exercise to be removed.
     */
    @Override
    public void removeExerciseFromProgram(int exerciseIndex) {
        programExerciseListVBox.removeExercise(exerciseIndex);
        listener.removeExerciseInProgram(exerciseIndex);
    }

    /**
     * Adds an exercise to be added button.
     *
     * @param exerciseName The name of the exercise.
     */
    public void addExerciseToBeAddedButton(String exerciseName) {
        if (listener.hasExercise(exerciseName)) {
            ExerciseToBeAddedButton exerciseToBeAddedButton = createExerciseButton(exerciseName, exerciseListVBox.getChildren().size());
            exerciseListVBox.getChildren().add(exerciseToBeAddedButton);
            List<String> variantNames = listener.getVariantNames(exerciseName);
            if (!variantNames.isEmpty()) {
                new Chevron(exerciseToBeAddedButton, false, true);
                addVariantButtons(variantNames);
            }
        }
    }

    /**
     * Creates an exercise to be added button.
     *
     * @param exerciseName The name of the exercise.
     * @param index        The index of the exercise.
     * @return The created exercise to be added button.
     */
    private ExerciseToBeAddedButton createExerciseButton(String exerciseName, int index) {
        ExerciseToBeAddedButton exerciseButton = new ExerciseToBeAddedButton();
        exerciseButton.setExerciseIndex(index);
        exerciseButton.setButtonText(exerciseName);
        exerciseButton.setViewListener(this);
        return exerciseButton;
    }

    /**
     * Adds the variant buttons for the given exercise.
     *
     * @param variantNames The names of the variants of the exercise.
     */
    private void addVariantButtons(List<String> variantNames) {
        for (String variantName : variantNames) {
            ExerciseToBeAddedButton variantButton = createExerciseButton(variantName
                    , exerciseListVBox.getChildren().size());
            variantButton.getStyleClass().add(ViewConstants.EXERCISE_VARIANT_BUTTON_STYLE_CLASS);
            variantButton.setVisible(false);
            variantButton.setManaged(false);
            exerciseListVBox.getChildren().add(variantButton);
        }
    }

    /**
     * Shows the exercise details pane.
     *
     * @param exerciseInProgramIndex The index of the exercise in the program.
     */
    @Override
    public void showExerciseDetailsPane(int exerciseInProgramIndex) {
        ExerciseInProgram exercise = listener.getExerciseInProgram(exerciseInProgramIndex);
        String exerciseName = ((ExerciseInProgramButton)
                programExerciseListVBox.getChildren().get(exerciseInProgramIndex)).getText();
        ExerciseType exerciseType = listener.getExerciseType(exercise.getExerciseId());
        if (exerciseType != null) {
            exerciseDetailsPane.showExerciseDetailsPane(exerciseInProgramIndex, exercise, exerciseName, exerciseType);
        }
    }

    /**
     * Hides the exercise details pane.
     */
    @Override
    public void hideExerciseDetailsPane() {
        exerciseDetailsPane.setExerciseDetailsPaneVisibility(false);
    }

    /**
     * Saves the exercise in the program details.
     *
     * @param exerciseIndex The index of the exercise in the program.
     */
    @Override
    public void saveExerciseInProgramDetails(int exerciseIndex) {
        listener.modifyExerciseInProgram(exerciseIndex, exerciseDetailsPane.getSpecificParameter(),
                exerciseDetailsPane.getPauseTime(), exerciseDetailsPane.getSeries());
        hideExerciseDetailsPane();
    }

    /**
     * Returns the root pane of the program form.
     *
     * @return The root pane of the program form.
     */
    @Override
    public Pane getRootPane() {
        return programFormRootAnchorPane;
    }

    /**
     * Returns the scroll pane of the exercises that are in the program.
     *
     * @return The scroll pane of the exercise list.
     */
    @Override
    public ScrollPane getExerciseInProgramScrollPane() {
        return programExerciseListScrollPane;
    }

    /**
     * Returns the name of the program.
     *
     * @return The name of the program.
     */
    public String getName() {
        return nameField.getText();
    }

    /**
     * Returns the description of the program.
     *
     * @return The description of the program.
     */
    public String getDescription() {
        return descriptionField.getText();
    }

    /**
     * Returns the difficulty rating of the program.
     *
     * @return The difficulty rating of the program.
     */
    public int getDifficultyRating() {
        return (int) difficultyRating.getRating();
    }


    /**
     * Shows the variants of an exercise.
     *
     * @param indexCategoryButton The variants of the exercise.
     */
    @Override
    public void showVariants(int indexCategoryButton) {
        String exerciseName = ((Button) exerciseListVBox.getChildren().get(indexCategoryButton)).getText();
        if (!listener.hasExercise(exerciseName)) {
            return;
        }
        for (String variant : listener.getVariantNames(exerciseName)) {
            for (Node node : exerciseListVBox.getChildren()) {
                ExerciseToBeAddedButton button = (ExerciseToBeAddedButton) node;
                if (button.getText().equals(variant)) {
                    setVariantVisibility(indexCategoryButton, button);
                    break;
                }
            }
        }
    }

    /**
     * Sets the visibility of the variant.
     *
     * @param indexCategoryButton The index of the category button.
     * @param button             The button to set the visibility for.
     */
    private void setVariantVisibility(int indexCategoryButton, ExerciseToBeAddedButton button) {
        boolean isButtonVisible = button.isVisible();
        boolean expand = !isButtonVisible;
        new Chevron((Button) exerciseListVBox.getChildren().get(indexCategoryButton), expand, true);
        button.setVisible(!isButtonVisible);
        button.setManaged(!isButtonVisible);
    }

    /**
     * Returns the text field associated with the given exception.
     *
     * @param exception The exception to get the text field for.
     * @return The text field associated with the given exception.
     */
    @Override
    protected TextInputControl getTextFieldAssociatedWithException(InvalidFieldException exception) {
        HashMap<Class<? extends InvalidFieldException>, TextInputControl> exceptionToTextField = new HashMap<>();
        exceptionToTextField.put(InvalidNameException.class, nameField);
        exceptionToTextField.put(InvalidDescriptionException.class, descriptionField);

        return exceptionToTextField.get(exception.getClass());
    }
}
