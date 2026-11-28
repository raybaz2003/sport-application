package ulb.views.forms.exercises.viewcontrollers;

import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import org.controlsfx.control.Rating;
import ulb.models.forms.exercises.ExerciseType;
import ulb.views.forms.exercises.customcomponents.MusclesGridPane;

import java.util.List;

/**
 * The ExerciseFormPreviewViewController class is responsible for managing the UI for the preview of an exercise form.
 * It provides methods for showing a preview of the form with the given parameters.
 */
public class ExerciseFormPreviewViewController {
    @FXML
    private Label categoryLabel;
    @FXML
    private TextFlow descriptionTextFlow;
    @FXML
    private Label typeLabel;
    @FXML
    private Label nameLabel;
    @FXML
    private GridPane muscleGridPane;
    @FXML
    private Rating difficultyRating;


    /**
     * Disables interaction with the form.
     * This method makes the rating unchangeable and the muscle buttons un-clickable.
     */
    private void disableInteraction() {
        categoryLabel.setCursor(Cursor.DEFAULT);
        descriptionTextFlow.setCursor(Cursor.DEFAULT);
        difficultyRating.setUpdateOnHover(false);
        difficultyRating.setMouseTransparent(true);
        for (Node button : muscleGridPane.getChildren()) {
            button.setDisable(true);
        }
    }

    /**
     * Shows a preview of the form with the given parameters.
     * This method sets the text fields, rating, and selected toggle, adds muscle buttons to the muscleGridPane, and disables interaction with the form.
     *
     * @param name The name to be set in the nameField.
     * @param category The category to be set in the categoryField.
     * @param description The description to be set in the descriptionField.
     * @param exerciseType The exercise type to be selected.
     * @param difficulty The difficulty to be set in the difficultyRating.
     * @param muscles The muscles to be set in the selectedMuscles list.
     */
    public void showPreview(String name, String category, String description, ExerciseType exerciseType, int difficulty, List<String> muscles) {
        nameLabel.setText(name);
        categoryLabel.setText(category.isEmpty() ? "/" : category);
        descriptionTextFlow.getChildren().clear();
        descriptionTextFlow.getChildren().add(new Text(description));
        difficultyRating.setRating(difficulty);
        typeLabel.setText(exerciseType.getRadioButtonLabel());
        new MusclesGridPane(muscleGridPane, muscles, true, null);
        disableInteraction();
    }

}
