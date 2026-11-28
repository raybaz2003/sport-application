package ulb.models.forms.common;

/**
 * The NameLabel enum represents the different types of forms in the application.
 * Each enum value has an id and a name.
 */
public enum NameLabel {
    // Represents an exercise form
    EXERCISE("exercises", "Your exercises"),
    // Represents a program form
    PROGRAM("programs", "Your programs");

    // The id of the form, also used as the folder name
    private final String id;
    // The name of the form
    private final String name;

    /**
     * Constructor for NameLabel.
     *
     * @param id the id of the form.
     * @param name the name of the form.
     */
    NameLabel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Returns the id of the form.
     *
     * @return the id of the form.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the name of the form.
     *
     * @return the name of the form.
     */
    public String getName() {
        return name;
    }
}