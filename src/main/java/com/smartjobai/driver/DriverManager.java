package com.smartjobai.driver;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

/**
 * DriverManager is responsible for managing WebDriver instances.
 *
 * ThreadLocal ensures that every execution thread gets its own
 * independent WebDriver instance.
 *
 * This is essential for parallel Selenium execution.
 */
public final class DriverManager {

    private static final Logger logger =
            LogManager.getLogger(DriverManager.class);

    /*
     * ThreadLocal stores a separate WebDriver reference
     * for every Java thread.
     *
     * static  : Shared ThreadLocal container at class level.
     * final   : Reference cannot be reassigned.
     * private : Accessible only inside this class.
     */
    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();

    /**
     * Private constructor prevents object creation.
     */
    private DriverManager() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Stores the WebDriver instance for the current thread.
     *
     * @param driver WebDriver instance created by DriverFactory.
     */
    public static void setDriver(WebDriver driver) {

        long threadId = Thread.currentThread().getId();

        if (driver == null) {
            logger.error(
                    "Cannot register WebDriver. Received null. Thread ID: {}",
                    threadId
            );

            throw new IllegalArgumentException(
                    "WebDriver cannot be null."
            );
        }

        if (DRIVER.get() != null) {
            logger.error(
                    "WebDriver is already initialized for Thread ID: {}",
                    threadId
            );

            throw new IllegalStateException(
                    "WebDriver is already initialized for this thread."
            );
        }

        DRIVER.set(driver);

        logger.info(
                "WebDriver successfully registered. Browser Driver: {}, Thread ID: {}",
                driver.getClass().getSimpleName(),
                threadId
        );

        System.out.println(
                "WebDriver registered successfully for Thread ID: "
                + threadId
        );
    }

    /**
     * Returns the WebDriver instance belonging to the current thread.
     *
     * @return Current thread's WebDriver.
     */
    public static WebDriver getDriver() {

        long threadId = Thread.currentThread().getId();

        WebDriver driver = DRIVER.get();

        if (driver == null) {

            logger.error(
                    "WebDriver is not initialized for Thread ID: {}",
                    threadId
            );

            throw new IllegalStateException(
                    "WebDriver is not initialized for this thread."
            );
        }

        logger.debug(
                "Retrieved WebDriver for Thread ID: {}",
                threadId
        );

        return driver;
    }

    /**
     * Checks whether the current thread has a WebDriver instance.
     *
     * @return true if initialized, otherwise false.
     */
    public static boolean isDriverInitialized() {

        boolean initialized = DRIVER.get() != null;

        logger.debug(
                "WebDriver initialization status: {} | Thread ID: {}",
                initialized,
                Thread.currentThread().getId()
        );

        return initialized;
    }

    /**
     * Removes the WebDriver reference from the current thread.
     *
     * ThreadLocal.remove() is important when using thread pools
     * because Java threads can be reused for other executions.
     */
    public static void unloadDriver() {

        long threadId = Thread.currentThread().getId();

        WebDriver driver = DRIVER.get();

        if (driver != null) {

            logger.info(
                    "Removing WebDriver reference. Browser Driver: {}, Thread ID: {}",
                    driver.getClass().getSimpleName(),
                    threadId
            );

            System.out.println(
                    "Removing WebDriver for Thread ID: " + threadId
            );

        } else {

            logger.debug(
                    "No WebDriver reference found to remove. Thread ID: {}",
                    threadId
            );
        }

        // Always remove the ThreadLocal reference.
        DRIVER.remove();

        logger.debug(
                "ThreadLocal WebDriver cleanup completed. Thread ID: {}",
                threadId
        );
    }
}