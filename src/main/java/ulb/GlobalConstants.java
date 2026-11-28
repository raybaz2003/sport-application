package ulb;

/**
 * The GlobalConstants class contains all the constants used in the application.
 */
public final class GlobalConstants {


    /****************************************************************************************
     Time Format
     ****************************************************************************************/
    public static final String DATE_FORMAT = "yyyy-MM-dd_HH-mm-ss";


    /****************************************************************************************
     Regular expressions
     ****************************************************************************************/
    public static final String VALID_NAME_REGEX = "^[\\p{L}\\-. \\d]+$";
    public static final String VALID_NUMERIC_REGEX = "^(0|[1-9]\\d*)$";
    public static final String VALID_POSITIVE_NON_ZERO_NUMERIC_REGEX = "^[1-9]\\d*$";

    private GlobalConstants() {
        throw new IllegalStateException("Utility class");
    }
}
