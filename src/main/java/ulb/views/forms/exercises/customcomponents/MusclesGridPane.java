package ulb.views.forms.exercises.customcomponents;

import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import ulb.views.ViewConstants;
import ulb.views.forms.exercises.listeners.ExerciseFormListener;

import java.util.ArrayList;
import java.util.List;

public class MusclesGridPane {

    private final GridPane muscleGridPane;
    private final boolean isPreview;
    private final ExerciseFormListener exerciseFormListener;
    private List<String> selectedMuscles;
    private final List<Button> muscleButtons = new ArrayList<>();

    /**
     * Creates a new MusclesGridPane.
     * If isPreview is false, exerciseFormListener cannot be null.
     *
     * @param muscleGridPane       The GridPane to which the muscle buttons will be added.
     * @param muscles              The list of muscles to be displayed.
     * @param isPreview            Whether the grid pane is in preview mode.
     * @param exerciseFormListener The listener for handling muscle button clicks.
     */
    public MusclesGridPane(GridPane muscleGridPane, List<String> muscles, boolean isPreview, ExerciseFormListener exerciseFormListener) {
        if (!isPreview && exerciseFormListener == null) {
            throw new IllegalArgumentException("ExerciseFormListener cannot be null when isPreview is false.");
        }
        this.muscleGridPane = muscleGridPane;
        this.isPreview = isPreview;
        this.exerciseFormListener = exerciseFormListener;
        this.muscleGridPane.getChildren().clear();
        addMuscleButtons(muscles);
    }

    /**
     * Sets the style classes of a button.
     *
     * @param button The button whose style classes are to be set.
     */
    private static void setButtonStyleClasses(Button button) {
        button.getStyleClass().clear();
        button.getStyleClass().add(ViewConstants.SMALL_FONT_SIZE_STYLE_CLASS);
        button.getStyleClass().add(ViewConstants.MUSCLE_BUTTON_STYLE_CLASS);
        button.getStyleClass().add(ViewConstants.UNSELECTED_MUSCLE_BUTTON_STYLE_CLASS);
    }

    /**
     * Sets the selected muscles.
     *
     * @param selectedMuscles The list of selected muscles.
     */
    public void setSelectedMuscles(List<String> selectedMuscles) {
        this.selectedMuscles = selectedMuscles;
        muscleButtons.forEach(this::toggleHighlightButton);
    }

    /**
     * Adds muscle buttons to the grid pane.
     *
     * @param muscles The list of muscles to be added.
     */
    private void addMuscleButtons(List<String> muscles) {
        int totalMuscles = muscles.size();
        int maxMuscleRows = (int) Math.ceil((double) totalMuscles / ViewConstants.MAX_MUSCLES_COLS);

        for (int rowIndex = 0; rowIndex < maxMuscleRows; rowIndex++) {
            for (int colIndex = 0; colIndex < ViewConstants.MAX_MUSCLES_COLS; colIndex++) {
                int muscleIndex = rowIndex * ViewConstants.MAX_MUSCLES_COLS + colIndex;
                if (muscleIndex < totalMuscles) {
                    addButtonToGridPane(colIndex, rowIndex, muscles);
                } else {
                    break;
                }
            }
        }
    }

    /**
     * Adds a muscle button to the grid pane.
     *
     * @param colIndex The column index of the button.
     * @param rowIndex The row index of the button.
     * @param muscles The list of muscles.
     */
    private void addButtonToGridPane(int colIndex, int rowIndex, List<String> muscles) {
        Button button = createButton(muscles.get(rowIndex * ViewConstants.MAX_MUSCLES_COLS + colIndex));
        button.setMaxWidth(Double.MAX_VALUE);
        button.setMaxHeight(Double.MAX_VALUE);
        GridPane.setFillWidth(button, true);
        GridPane.setFillHeight(button, true);
        setButtonStyleClasses(button);
        muscleGridPane.add(button, colIndex, rowIndex);
        muscleButtons.add(button);
    }

    /**
     * Handles the action of clicking a muscle button.
     * This method calls the listener's handleMuscleButtonClick method and toggles the button's highlight.
     *
     * @param button The button that was clicked.
     */
    private void handleMuscleButtonClickEvent(Button button) {
        exerciseFormListener.handleMuscleButtonClick(button.getText());
        toggleHighlightButton(button);
    }

    /**
     * Creates a muscle button.
     *
     * @param muscle The muscle name to be displayed on the button.
     * @return The muscle button.
     */
    private Button createButton(String muscle) {
        Button button = new Button(muscle);
        if (!isPreview) {
            button.setOnMouseClicked(event -> handleMuscleButtonClickEvent(button));
        }
        return button;
    }
    /**
     * Toggles the highlight of a button.
     * If the button's text is in the selectedMuscles list, the button is highlighted. Otherwise, the highlight is removed.
     *
     * @param button The button to be toggled.
     */
    private void toggleHighlightButton(Button button) {
        setButtonStyleClasses(button);
        if (selectedMuscles.contains(button.getText())) {
            button.getStyleClass().add(ViewConstants.SELECTED_MUSCLE_BUTTON_STYLE_CLASS);
        }
    }
}
