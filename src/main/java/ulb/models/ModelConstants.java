package ulb.models;

public class ModelConstants {

    /****************************************************************************************
     Default exception messages
     ****************************************************************************************/
    public static final String INVALID_DESCRIPTION_EXCEPTION_DEFAULT_MESSAGE = "Description invalide";
    public static final String INVALID_EXERCISE_SELECTION_EXCEPTION_DEFAULT_MESSAGE = "Aucun exercice";
    public static final String INVALID_EXERCISE_TYPE_EXCEPTION_DEFAULT_MESSAGE = "Type d'exercice invalide";
    public static final String INVALID_MUSCLE_SELECTION_EXCEPTION_DEFAULT_MESSAGE = "Aucun muscle";
    public static final String EMPTY_NAME_EXCEPTION_DEFAULT_MESSAGE = "Nom invalide";
    public static final String INVALID_CHARACTER_EXCEPTION_DEFAULT_MESSAGE = "Nom invalide";
    public static final String NULL_ROOT_EXCEPTION_DEFAULT_MESSAGE = "La nouvelle racine est nulle.";
    public static final String NULL_STAGE_EXCEPTION_DEFAULT_MESSAGE = "La nouvelle scène est nulle.";
    public static final String READ_DIRECTORY_EXCEPTION_MESSAGE_FORMAT = "Erreur lors de la lecture du dossier %s.";
    public static final String INVALID_FILE_EXCEPTION_MESSAGE_FORMAT = "Le fichier \"%s\" n'existe pas ou est un dossier.";
    public static final String INVALID_DIRECTORY_EXCEPTION_MESSAGE_FORMAT = "Le dossier \"%s\" n'existe pas ou est un fichier.";
    public static final String FAILED_TO_CREATE_LOG_DIRECTORY_EXCEPTION_MESSAGE = "Impossible de créer le répertoire de logs";
    public static final String FORM_READ_EXCEPTION_MESSAGE_FORMAT = "Le formulaire %s n'a pas pu être lu";
    public static final String FORM_NOT_FOUND_EXCEPTION_MESSAGE_FORMAT = "Le formulaire %s n'a pas été trouvé";
    public static final String FORM_SAVE_EXCEPTION_MESSAGE_FORMAT = "Impossible de sauvegarder le formulaire %s";
    public static final String READ_ALL_FORMS_EXCEPTION_MESSAGE_FORMAT = "Erreur lors de la lecture des fichiers dans le dossier %s";
    public static final String UNEXPECTED_ERROR_DEFAULT_MESSAGE = "Erreur inattendue";
    public static final String ERROR_LOADING_EXERCISE_FORM_DEFAULT_MESSAGE = "Erreur lors du chargement du formulaire d'exercice";
    public static final String ERROR_LOADING_PROGRAM_FORM_DEFAULT_MESSAGE = "Erreur lors du chargement du formulaire de programme";
    public static final String ERROR_LOADING_FORM_DEFAULT_MESSAGE = "Erreur lors du chargement du formulaire : ";
    public static final String ERROR_ADDING_MUSCLE_DEFAULT_MESSAGE = "Impossible d'ajouter le muscle";
    public static final String MUSCLES_WRITE_EXCEPTION_MESSAGE_FORMAT = "Erreur lors de l'écriture des muscles";
    public static final String NULL_MUSCLES_EXCEPTION_MESSAGE = "La liste des muscles est null";
    public static final String MUSCLES_READ_EXCEPTION_MESSAGE = "Erreur lors de la lecture des muscles";
    public static final String CATEGORY_WRITE_EXCEPTION_MESSAGE_FORMAT = "Erreur lors de l'écriture de la nouvelle catégorie : %s";
    public static final String CATEGORY_READ_EXCEPTION_MESSAGE_FORMAT = "La catégorie %s n'a pas pu être lue";
    public static final String CATEGORY_NOT_FOUND_EXCEPTION_MESSAGE = "La catégorie %s n'a pas été trouvée";
    public static final String CATEGORY_READ_EXCEPTION_MESSAGE = "Erreur lors de la lecture des catégories";
    public static final String NULL_FORM_EXCEPTION_MESSAGE = "Le formulaire est null";
    public static final String NON_EXISTENT_CATEGORY_EXCEPTION_MESSAGE = "La catégorie n'existe pas.";
    public static final String ERROR_LOADING_FXML_DEFAULT_MESSAGE = "Erreur lors du chargement du fichier FXML";
    public static final String DATABASE_ACCESS_EXCEPTION_DEFAULT_MESSAGE = "Erreur lors de l'accès à la base de données";
    public static final String NULL_CATEGORY_EXCEPTION_DEFAULT_MESSAGE = "La catégorie est null";


    /****************************************************************************************
     Default file paths
     ****************************************************************************************/
    public static final String DEFAULT_USER_RESOURCES_ROOT_PATH = "data/default User/";
    public static final String MUSCLES_JSON = "muscles.json";
    public static final String FORMS_JSON_FORMAT = "%s/%s.json";
    public static final String JSON_EXTENSION = ".json";
    public static final String FILE_PATH_TEXT_FORMAT = "%s%s/%s%s";
    public static final String LOG_FILENAME_STRING_FORMAT = "%s/log-%s.log";
    public static final String LOGS_DIRECTORY = "logs";


    /****************************************************************************************
     Default exercise data
     ****************************************************************************************/
    public static final String PAUSE_EXERCISE_NAME = "PAUSE";
    public static final String PAUSE_EXERCISE_DESCRIPTION = "Prenez une pause";
    public static final String PAUSE_ID = "0";


    private ModelConstants() {
        throw new IllegalStateException("Utility class");
    }
}
