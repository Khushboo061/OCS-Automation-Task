package logUtility;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import lombok.Setter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log {

    // Log4j logger
    private static final Logger log = LogManager.getLogger(Log.class);

    // ExtentTest object (set this from your test class)
    @Setter
    private static ExtentTest extentTest;

    public static void info(String message) {
        log.info(message);  // ✅ prints to console/file
        if (extentTest != null) {
            extentTest.log(Status.INFO, message); // ✅ logs to ExtentReports
        }
    }

    // Warning log
    public static void warn(String message) {
        log.warn(message);
        if (extentTest != null) {
            extentTest.log(Status.WARNING, message);
        }
    }

    // Error log
    public static void error(String message) {
        log.error(message);
        if (extentTest != null) {
            extentTest.log(Status.FAIL, message);
        }
    }

    // Error with Throwable
    public static void error(String message, Throwable t) {
        log.error(message, t);
        if (extentTest != null) {
            extentTest.log(Status.FAIL, message + " | Exception: " + t.getMessage());
        }
    }

    // Fatal log
    public static void fatal(String message) {
        log.fatal(message);
        if (extentTest != null) {
            extentTest.log(Status.FAIL, "FATAL: " + message);
        }
    }

    // Fatal with Throwable
    public static void fatal(String message, Throwable t) {
        log.fatal(message, t);
        if (extentTest != null) {
            extentTest.log(Status.FAIL, "FATAL: " + message + " | Exception: " + t.getMessage());
        }
    }

    // Debug log
    public static void debug(String message) {
        log.debug(message);
        if (extentTest != null) {
            extentTest.log(Status.INFO, message);
        }
    }
}
