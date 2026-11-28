package ulb.models.repositories.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import ulb.models.forms.common.Form;
import ulb.models.ModelConstants;
import ulb.models.exceptions.database.forms.FormNotFoundException;
import ulb.models.exceptions.database.forms.FormReadException;
import ulb.models.exceptions.database.forms.FormSaveException;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * A repository for forms that reads and writes forms to and from json files.
 */
public abstract class JsonFormRepository {

    protected final JsonUtilities jsonUtilities = new JsonUtilities();
    protected final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Finds a form by its id.
     *
     * @param id The id of the form.
     * @param directory The directory containing the form.
     * @param type The type of the form.
     * @return The form with the given id.
     * @throws FormNotFoundException If the form is not found.
     */
    public <T extends Form> T findFormById(String id, File directory, Class<T> type) throws FormNotFoundException {
        try {
            List<File> files = jsonUtilities.listJsonFilesInDir(directory);
            for (File file : files) {
                if (file.getName().equals(id + ModelConstants.JSON_EXTENSION)) {
                    return objectMapper.readValue(file, type);
                }
            }
        } catch (Exception e) {
            throw new FormNotFoundException(String.format(ModelConstants.FORM_READ_EXCEPTION_MESSAGE_FORMAT, id), e);
        }
        throw new FormNotFoundException(String.format(ModelConstants.FORM_NOT_FOUND_EXCEPTION_MESSAGE_FORMAT, id));
    }

    /**
     * Saves a form.
     *
     * @param form The form to save.
     * @param directory The directory to save the form to.
     * @throws FormSaveException If the form could not be saved.
     */
    public void saveForm(Form form, File directory) throws FormSaveException {
        if (form == null) {
            throw new FormSaveException(ModelConstants.NULL_FORM_EXCEPTION_MESSAGE);
        }
        try {
            File file = new File(String.format(ModelConstants.FORMS_JSON_FORMAT, directory.getPath(), form.getId()));
            objectMapper.writeValue(file, form);
        } catch (Exception e) {
            throw new FormSaveException(String.format(ModelConstants.FORM_SAVE_EXCEPTION_MESSAGE_FORMAT, form.getName()), e);
        }
    }

    /**
     * Reads all forms from the json files in the directory.
     *
     * @param directory The directory containing the forms.
     * @param type The type of the forms.
     * @return A list of forms.
     * @throws FormReadException If an error occurs while reading the forms.
     */
    public <T extends Form> List<T> readAllForms(File directory, Class<T> type) throws FormReadException {
        try {
            List<File> files = jsonUtilities.listJsonFilesInDir(directory);
            List<T> forms = new ArrayList<>();
            for (File file : files) {
                forms.add(objectMapper.readValue(file, type));
            }
            return List.copyOf(forms);
        } catch (Exception e) {
            throw new FormReadException(String.format(ModelConstants.READ_ALL_FORMS_EXCEPTION_MESSAGE_FORMAT, directory.getPath()), e);
        }
    }
}
