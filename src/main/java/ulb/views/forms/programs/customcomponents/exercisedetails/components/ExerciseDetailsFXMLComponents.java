package ulb.views.forms.programs.customcomponents.exercisedetails.components;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public record ExerciseDetailsFXMLComponents(
        AnchorPane exerciseDetailsAnchorPane,
        TextField specificParameterTextField,
        TextField pauseTextField,
        TextField seriesTextField,
        Button registerDetailsButton,
        Label exerciseTypeLabel,
        Label pauseLabel,
        Label seriesLabel,
        Label selectedExerciseLabel) {

    public AnchorPane getExerciseDetailsAnchorPane() {
        return exerciseDetailsAnchorPane;
    }

    public TextField getSpecificParameterTextField() {
        return specificParameterTextField;
    }

    public TextField getPauseTextField() {
        return pauseTextField;
    }

    public TextField getSeriesTextField() {
        return seriesTextField;
    }

    public Button getRegisterDetailsButton() {
        return registerDetailsButton;
    }

    public Label getExerciseTypeLabel() {
        return exerciseTypeLabel;
    }

    public Label getPauseLabel() {
        return pauseLabel;
    }

    public Label getSeriesLabel() {
        return seriesLabel;
    }

    public Label getSelectedExerciseLabel() {
        return selectedExerciseLabel;
    }

}
