package ulb;

import ulb.models.ModelConstants;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import java.io.IOException;
import java.io.File;

/**
 * This class is responsible for logging messages to a log file.
 */
public class AppLogger {
    private static final File LOG_DIR = new File(ModelConstants.LOGS_DIRECTORY);
    private static final Logger LOGGER = Logger.getLogger(AppLogger.class.getName());

    /**
     * Private constructor to prevent instantiation.
     */
    private AppLogger() {
    }
    /**
     * Starts the logger by creating the log directory and adding a file handler to the logger.
     */
    public static void start() {
        try {
            createLogDirectory();
            DateFormat dateFormat = new SimpleDateFormat(GlobalConstants.DATE_FORMAT);
            Date date = new Date();
            String path = String.format(ModelConstants.LOG_FILENAME_STRING_FORMAT, LOG_DIR.getPath(), dateFormat.format(date));
            FileHandler fileHandler = new FileHandler(path, true);
            SimpleFormatter formatter = new SimpleFormatter();
            fileHandler.setFormatter(formatter);
            LOGGER.addHandler(fileHandler);
        } catch (Exception e) {
            // Failed to start app logger...
            System.exit(1);
        }
    }

    /**
     * Creates the log directory if it does not exist.
     *
     * @throws IOException if the log directory cannot be created
     */
    private static void createLogDirectory() throws IOException {
        if (!LOG_DIR.exists() && !LOG_DIR.mkdir()) {
            throw new IOException(ModelConstants.FAILED_TO_CREATE_LOG_DIRECTORY_EXCEPTION_MESSAGE);
            }

    }

    /**
     * Logs an info message.
     *
     * @param message the message to log
     */
    public static void info(String message) {
        LOGGER.log(Level.INFO, message);
    }

    /**
     * Logs a warning message.
     *
     * @param context the context in which the warning occurred
     * @param exception the exception that caused the warning
     */
    public static void warning(String context, Exception exception) {
        String message = makeLogMessage(context, exception);
        LOGGER.log(Level.WARNING, message);
    }

    /**
     * Logs a severe message.
     *
     * @param context the context in which the severe message occurred
     * @param exception the exception that caused the severe message
     */
    public static void severe(String context, Exception exception) {
        String message = makeLogMessage(context, exception);
        LOGGER.log(Level.SEVERE, message);
    }

    /**
     * Creates a log message from a context and an exception.
     *
     * @param context the context in which the message occurred
     * @param exception the exception that caused the message
     * @return the log message
     */
    private static String makeLogMessage(String context, Exception exception) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        exception.printStackTrace(pw);
        String stackTrace = sw.toString();
        return context + "\n" + exception.getMessage() + "\n" + stackTrace;
    }
}
