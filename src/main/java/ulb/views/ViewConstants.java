package ulb.views;

import javafx.stage.Screen;

public class ViewConstants {

    /****************************************************************************************
     Application constants
     ****************************************************************************************/
    public static final String APP_NAME = "VitalFit";
    public static final double MIN_SCREEN_RATIO = 0.8;
    public static final double MIN_SCREEN_HEIGHT = Screen.getPrimary().getVisualBounds().getHeight() * MIN_SCREEN_RATIO;
    public static final double MIN_SCREEN_WIDTH = Screen.getPrimary().getVisualBounds().getWidth() * MIN_SCREEN_RATIO;


    /****************************************************************************************
     Formats
     ****************************************************************************************/
    public static final String TIMER_TEXT_FORMAT = "%d:%02d";


    /****************************************************************************************
     AlertBox constants
     ****************************************************************************************/
    public static final String ALERT_BOX_HEADER_CAUSE_TEXT_FORMAT = ", causée par : %s";


    /****************************************************************************************
     Style
     ****************************************************************************************/
    public static final String STYLESHEET = "/main.css";
    public static final String LIST_BUTTON_STYLE_CLASS = "list-button";
    public static final String EXERCISE_VARIANT_BUTTON_STYLE_CLASS = "exercise-variant-button";
    public static final String MUSCLE_BUTTON_STYLE_CLASS = "muscle-choice-button";
    public static final String SELECTED_MUSCLE_BUTTON_STYLE_CLASS = "muscle-choice-button-selected";
    public static final String UNSELECTED_MUSCLE_BUTTON_STYLE_CLASS = "muscle-choice-button-unselected";
    public static final String EXERCISE_BUTTON_STYLE_CLASS = "exercise-item-in-program-form";
    public static final String NORMAL_FONT_SIZE_STYLE_CLASS = "normal-font-size";
    public static final String SMALL_FONT_SIZE_STYLE_CLASS = "small-font-size";


    /****************************************************************************************
     ExerciseFormViewController constants
     ****************************************************************************************/
    public static final int MAX_MUSCLES_COLS = 4;


    /****************************************************************************************
     ExerciseFormViewController constants
     ****************************************************************************************/
    public static final double SUBMIT_BUTTON_BOTTOM_TOP_CONSTRAINTS = 10d;
    public static final double SUBMIT_BUTTON_MAX_WIDTH = 300d;
    public static final float EXERCISES_LIST_SCENE_WIDTH_RATIO = 0.4f;
    public static final float PAUSE_BUTTON_SCENE_WIDTH_RATIO = 0.08f;
    public static final String BORDER_STYLE_TRANSPARENT = "-fx-border-color:transparent";
    public static final String BORDER_STYLE_ERROR = "-fx-border-color: red";



    /****************************************************************************************
     FormViewController constants
     ****************************************************************************************/
    public static final int DEFAULT_VBOX_VGAP = 5;
    public static final String SELECTED_EXERCISE_TEXT_FORMAT = "Sélection : %s";
    public static final String SAVE_BUTTON_TEXT = "Enregistrer";


    /****************************************************************************************
     TrainingViewController constants
     ****************************************************************************************/
    public static final String LAST_EXERCISE_BUTTON_TEXT = "Terminer";
    public static final String NEXT_EXERCISE_BUTTON_TEXT = "Exercice suivant";
    public static final String SKIP_EXERCISE_BUTTON_TEXT = "Passer";
    public static final String SINGULAR_REPETITIONS_TEXT = "répétition";
    public static final String PLURAL_REPETITIONS_TEXT = "répétitions";
    public static final String SINGULAR_MEASUREMENT_UNIT = "mètre";
    public static final String PLURAL_MEASUREMENT_UNIT = "mètres";
    public static final String SINGULAR_TIME_MEASUREMENT_UNIT = "seconde";
    public static final String PLURAL_TIME_MEASUREMENT_UNIT = "secondes";
    public static final String SINGULAR_SERIES_TEXT = "série";
    public static final String PLURAL_SERIES_TEXT = "séries";
    public static final String INSTRUCTIONS_TEXT_FORMAT = "Faites %d %s de %d %s";
    public static final String DIGIT_SPACE_STRING_FORMAT = "%d %s";
    public static final String NEXT_EXERCISE_LABEL_FORMAT = "À venir : %s";

    /****************************************************************************************
     * Image paths
     ****************************************************************************************/
    public static final String CHEVRON_DOWN_BLACK_PNG = "/img/chevrons/chevron_down_black.png";
    public static final String CHEVRON_RIGHT_BLACK_PNG = "/img/chevrons/chevron_right_black.png";
    public static final String CHEVRON_DOWN_WHITE_PNG = "/img/chevrons/chevron_down_white.png";
    public static final String CHEVRON_RIGHT_WHITE_PNG = "/img/chevrons/chevron_right_white.png";

    private ViewConstants() {
        throw new IllegalStateException("Utility class");
    }
}
