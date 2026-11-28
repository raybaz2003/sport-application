package ulb.views.forms.programs.viewcontrollers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import org.controlsfx.control.Rating;
import ulb.views.ViewConstants;
import ulb.views.forms.programs.listeners.ProgramFormPreviewListener;
import ulb.views.utils.Alertable;

import java.util.Objects;

/**
 * The ProgramFormPreviewViewController class is responsible for managing the UI for the preview of a program form.
 * It provides methods for showing a preview of the form with the given parameters.
 */
public class ProgramFormPreviewViewController extends Alertable {
    @FXML
    private AnchorPane programFormRootAnchorPane;
    @FXML
    private Label nameLabel;
    @FXML
    private TextFlow descriptionTextFlow;
    @FXML
    private Rating difficultyRating;
    @FXML
    private Label exerciseTypeLabel;
    @FXML
    private Label pauseLabel;
    @FXML
    private Label seriesLabel;
    @FXML
    private Label param1Label;
    @FXML
    private Label param2Label;
    @FXML
    private Label param3Label;
    @FXML
    private Label selectedExerciseLabel;
    @FXML
    private AnchorPane exerciseDetailsAnchorPane;
    @FXML
    private GridPane programExerciseListGridPane;
    @FXML
    private Button launchProgramButton;
    @FXML
    private Button modifyProgramButton;
    @FXML
    private AnchorPane programViewAnchorPane;
    private ProgramFormPreviewListener listener;

    /**
     * Initializes the controller.
     * This method sets the action of the modifyProgramButton to launch the program form modification.
     */
    @FXML
    private void initialize() {
        modifyProgramButton.setOnAction(event -> listener.launchProgramFormModification());
    }

    /**
     * Sets the listener for this view controller.
     *
     * @param listener The listener to be set.
     */
    public void setListener(ProgramFormPreviewListener listener) {
        this.listener = listener;
    }

    /**
     * Updates the selected exercise label.
     * If an exercise is selected, the label displays the name of the exercise.
     * Otherwise, the label is cleared.
     *
     * @param selectedExerciseName The name of the selected exercise.
     */
    public void updateLabelSelected(String selectedExerciseName){
        selectedExerciseLabel.setText(String.format(ViewConstants.SELECTED_EXERCISE_TEXT_FORMAT, Objects.requireNonNullElse(selectedExerciseName, "")));
    }

    /**
     * Adds a button to the grid pane at the specified row. The button represents an exercise.
     *
     * @param rowIndex The row index where the button will be added.
     */
    public void addButtonToGridPane(String exerciseName, int rowIndex) {
        GridPane selectedGridPane = programExerciseListGridPane;
        Button newButton = createButton(exerciseName, rowIndex);
        buttonSetup(newButton);
        selectedGridPane.add(newButton, 0, rowIndex);
    }

    /**
     * Creates a new button with the specified exercise, selection status, and index.
     *
     * @param index The index of the exercise.
     * @return The newly created button.
     */
    private Button createButton(String exerciseName, int index) {
        Button newButton = new Button(exerciseName);
        newButton.setOnMouseClicked(event -> handleExerciseButtonClick(index));
        return newButton;
    }

    /**
     * Sets up a button by customizing it and setting its maximum width and height.
     *
     * @param newButton The button to be set up.
     */
    private void buttonSetup(Button newButton) {
        newButton.getStyleClass().add(ViewConstants.EXERCISE_BUTTON_STYLE_CLASS);
        newButton.setMaxWidth(Double.MAX_VALUE);
        GridPane.setFillWidth(newButton, true);
        GridPane.setFillHeight(newButton, true);
    }
    
    /**
     * Handles the action of clicking an exercise button.
     * This method calls the listener's handleExerciseButtonClick method and updates the text and action of the addToProgramButton and clearExerciseButton.
     *
     * @param index The index of the exercise.
     */
    private void handleExerciseButtonClick(int index) {
        listener.handleExerciseButtonClick(index);
        exerciseDetailsAnchorPane.setVisible(true);
    }


    /**
     * Changes the exercise type label.
     *
     * @param exerciseType The exercise type to be set in the exerciseTypeLabel.
     */
    public void changeExerciseTypeLabel(String exerciseType) {
        exerciseTypeLabel.setText(exerciseType);
    }

    /**
     * Sets the visibility of the secondary labels and text fields.
     *
     * @param isVisible A boolean indicating whether the secondary labels and text fields should be visible.
     */
    public void setSecondaryLabelsVisibility(boolean isVisible) {
        pauseLabel.setVisible(isVisible);
        seriesLabel.setVisible(isVisible);
        param2Label.setVisible(isVisible);
        param3Label.setVisible(isVisible);
    }

    /**
     * Sets the parameters in the text fields.
     *
     * @param repetitions The repetitions to be set in the param1TextField.
     * @param pauseTime The pause time to be set in the param2TextField.
     * @param series The series to be set in the param3TextField.
     */
    public void setParameters(String repetitions, String pauseTime, String series) {
        param1Label.setText(repetitions);
        param2Label.setText(pauseTime);
        param3Label.setText(series);
    }

    /**
     * Shows a preview of the form with the given parameters.
     * This method sets the text fields, rating, and selected exercises, updates the grid pane, removes the arrow and exercise list anchor pane, expands the program view anchor pane, disables interaction, and makes the launch program button visible.
     *
     * @param name The name to be set in the nameField.
     * @param description The description to be set in the descriptionField.
     * @param difficulty The difficulty to be set in the difficultyRating.
     */
    public void showPreview(String name, String description, int difficulty) {
        nameLabel.setText(name);
        descriptionTextFlow.getChildren().clear();
        descriptionTextFlow.getChildren().add(new Text(description));
        difficultyRating.setRating(difficulty);
        GridPane.setColumnSpan(programViewAnchorPane, GridPane.REMAINING);
        disableDifficultyRatingInteraction();
        launchProgramButton.setVisible(true);
    }

    /**
     * Disables interaction with the form.
     * This method makes the rating unchangeable.
     */
    private void disableDifficultyRatingInteraction() {
        difficultyRating.setUpdateOnHover(false);
        difficultyRating.setMouseTransparent(true);
    }

    /**
     * Handles the action of clicking the "Launch Program" button.
     * The program is launched and an alert box is displayed if an exception is thrown.
     */
    @FXML
    public void onLaunchProgramButtonClick() {
        listener.launchProgram();
    }

    /**
     * Gets the root pane of the view controller.
     *
     * @return The root pane of the view controller.
     */
    public Pane getRootPane() {
        return programFormRootAnchorPane;
    }

}
