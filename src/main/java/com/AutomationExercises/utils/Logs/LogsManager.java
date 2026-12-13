package com.AutomationExercises.utils.Logs;

import com.AutomationExercises.utils.Report.AllureConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;

public class LogsManager {
    public static final String LOGS_PATH = AllureConstants.USER_DIR + "/test-outputs/Logs";
    private static Logger logger = LogManager.getLogger();

    public static void info(String message) {
        logger.info(message);
    }

    public static void error(String message) {
        logger.error(message);
    }

    public static void debug(String message) {
        logger.debug(message);
    }

    public static void warn(String message) {
        logger.warn(message);
    }

    public static void fatal(String message) {
        logger.fatal(message);
    }

    public static void trace(String message) {
        logger.trace(message);
    }
}
