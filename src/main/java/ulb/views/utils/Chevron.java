package ulb.views.utils;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Pair;
import ulb.views.ViewConstants;

import java.net.URL;
import java.util.Objects;

/**
 * The Chevron class is responsible for creating a chevron icon for a button.
 * The icon is either a black or white chevron, depending on the given parameters.
 */
public class Chevron {

    private final Pair<String, String> blackChevrons = new Pair<>(ViewConstants.CHEVRON_DOWN_BLACK_PNG, ViewConstants.CHEVRON_RIGHT_BLACK_PNG);
    private final Pair<String, String> whiteChevrons = new Pair<>(ViewConstants.CHEVRON_DOWN_WHITE_PNG, ViewConstants.CHEVRON_RIGHT_WHITE_PNG);

    /**
     * Constructs a Chevron object with the given button, expanded state, and color.
     *
     * @param button   The button to which the chevron icon is to be added.
     * @param expanded The state of the chevron icon.
     * @param isBlack  The color of the chevron icon.
     */
    public Chevron(Button button, boolean expanded, boolean isBlack) {
        Pair<String, String> chevrons = isBlack ? blackChevrons : whiteChevrons;
        String imagePath = expanded ? chevrons.getKey() : chevrons.getValue();

        ImageView imageView = createImageView(imagePath);
        button.setGraphic(imageView);
    }

    /**
     * Creates an ImageView object with the given image path.
     *
     * @param imagePath The path to the image file.
     * @return The ImageView object with the given image.
     */
    private ImageView createImageView(String imagePath) {
        URL imageURL = getClass().getResource(imagePath);
        Image image = new Image(Objects.requireNonNull(imageURL).toExternalForm());
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(12);
        imageView.setFitWidth(12);
        return imageView;
    }
}
