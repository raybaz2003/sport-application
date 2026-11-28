package ulb.views.utils;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ulb.AppLogger;
import ulb.views.ViewConstants;

import java.util.Objects;

/**
 * The WindowStarter class is responsible for setting up the primary stage of the JavaFX application.
 * It loads the FXML file, sets up the scene, and displays the stage.
 */
public class WindowStarter {

    private double sceneWidth = ViewConstants.MIN_SCREEN_WIDTH;
    private double sceneHeight = ViewConstants.MIN_SCREEN_HEIGHT;

    /**
     * Sets up the primary stage of the JavaFX application.
     * Loads the FXML file, sets up the scene, and displays the stage.
     *
     * @param stage the primary stage of the JavaFX application
     * @param root  the root node of the FXML file
     */
    public void setupWindow(Stage stage, Parent root) {
        Scene scene = new Scene(root, sceneWidth, sceneHeight);
        scene.widthProperty().addListener((observable, oldValue, newValue) -> sceneWidth = newValue.doubleValue());
        scene.heightProperty().addListener((observable, oldValue, newValue) -> sceneHeight = newValue.doubleValue());

        String css = Objects.requireNonNull(this.getClass().getResource(ViewConstants.STYLESHEET)).toExternalForm();
        scene.getStylesheets().add(css);

        setupStage(stage, scene);
    }

    /**
     * Sets up the dimensions and properties of the primary stage.
     *
     * @param stage the primary stage of the JavaFX application
     * @param scene the scene to be displayed on the primary stage
     */
    public void setupStage(Stage stage, Scene scene) {
        stage.setMinHeight(ViewConstants.MIN_SCREEN_HEIGHT);
        stage.setMinWidth(ViewConstants.MIN_SCREEN_WIDTH);
        stage.setMaxHeight(ViewConstants.MIN_SCREEN_HEIGHT / ViewConstants.MIN_SCREEN_RATIO);
        stage.setMaxWidth(ViewConstants.MIN_SCREEN_WIDTH / ViewConstants.MIN_SCREEN_RATIO);

        stage.setOnCloseRequest(event -> closeApp(scene));
        stage.setFullScreenExitHint("");
        stage.setTitle(ViewConstants.APP_NAME);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Clears the stylesheets of the scene when the application is closed.
     *
     * @param scene the scene of the application
     */
    private void closeApp(Scene scene) {
        scene.getStylesheets().clear();
        AppLogger.info("App closed");
    }
}