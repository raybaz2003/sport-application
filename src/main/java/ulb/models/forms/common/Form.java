package ulb.models.forms.common;

import com.fasterxml.jackson.annotation.JsonIgnore;
import ulb.GlobalConstants;
import ulb.models.ModelConstants;
import ulb.models.exceptions.invalidfields.InvalidDescriptionException;
import ulb.models.exceptions.invalidfields.InvalidNameException;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

/**
 * The Form class represents a generic form with a name, description, and difficulty level.
 * It provides methods to validate the name and description.
 * This class is abstract and is intended to be subclassed by specific types of forms.
 */
public abstract class Form {
    //The id of the form
    protected String id;
    // The name of the form
    protected String name;
    // The description of the form
    protected String description;
    // The difficulty level of the form
    protected int difficulty;

    /**
     * Default constructor for Form.
     */
    protected Form() {

    }

    /**
     * Constructor for Form.
     * Initializes the name and description of the form.
     *
     * @param name        the name of the form.
     * @param description the description of the form.
     * @param difficulty  the difficulty level of the form.
     */
    @JsonIgnore
    protected Form(String name, String description, int difficulty) {
        setId();
        setName(name);
        setDescription(description);
        setDifficulty(difficulty);
    }

    /**
     * returns the id of the form
     *
     * @return the id of the form
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the id of the form.
     * The id is set to the current date and time in the format "yyyy-MM-dd_HH-mm-ss".
     */
    public void setId() {
        DateFormat dateFormat = new SimpleDateFormat(GlobalConstants.DATE_FORMAT);
        Date date = new Date();
        id = dateFormat.format(date);
    }

    /**
     * Sets the id of the form to a given id.
     */
    public void setExistingID(String id) {
        this.id = id;
    }

    /**
     * Returns the name of the form.
     *
     * @return the name of the form.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the form.
     *
     * @param name the new name of the form.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the description of the form.
     *
     * @return the description of the form.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the form.
     *
     * @param description the new description of the form.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the difficulty level of the form.
     *
     * @return the difficulty level of the form.
     */
    public int getDifficulty() {
        return difficulty;
    }

    /**
     * Sets the difficulty level of the form.
     *
     * @param difficulty the new difficulty level of the form.
     */
    public void setDifficulty(int difficulty) {
        // clamp the difficulty level to the range [1, 5]
        this.difficulty = Math.clamp(difficulty, 1, 5);
    }

    /**
     * Validates the name of the form.
     *
     * @param validationResult the result of the validation.
     */
    @JsonIgnore
    private void isNameValid(ValidationResult validationResult) {
        if (getName() == null || getName().isEmpty()) {
            validationResult.addException(new InvalidNameException(ModelConstants.EMPTY_NAME_EXCEPTION_DEFAULT_MESSAGE));
        } else if (!getName().matches(GlobalConstants.VALID_NAME_REGEX)) {
            validationResult.addException(new InvalidNameException(ModelConstants.INVALID_CHARACTER_EXCEPTION_DEFAULT_MESSAGE));
        }
    }

    /**
     * Validates the description of the form.
     *
     * @param validationResult the result of the validation.
     */
    @JsonIgnore
    private void isDescriptionValid(ValidationResult validationResult) {
        if (getDescription() == null || getDescription().isEmpty()) {
            validationResult.addException(new InvalidDescriptionException());
        }
    }

    /**
     * Validates the form.
     *
     * @return the result of the validation.
     */
    protected ValidationResult validate() {
        ValidationResult result = new ValidationResult(getId());
        isNameValid(result);
        isDescriptionValid(result);
        return result;
    }

    /**
     * Checks if this Form is equal to another object.
     * The two objects are equal if they are both Forms, and their names, descriptions, and difficulty levels are equal.
     *
     * @param o the object to be compared with this Form.
     * @return true if the two objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Form otherForm = (Form) o;
        return ((this.getDifficulty() == otherForm.getDifficulty()) &&
                (Objects.equals(this.getName(), otherForm.getName())) &&
                (Objects.equals(this.getDescription(), otherForm.getDescription())));
    }
}