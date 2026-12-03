package com.smartjobai.driver;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * BrowserContext maintains browser configuration separately
 * for every TestNG execution thread.
 *
 * This is important when Chrome, Firefox and Edge execute
 * simultaneously inside the same JVM.
 */
public final class BrowserContext {

    private static final Logger logger =
            LogManager.getLogger(BrowserContext.class);

    /*
     * Each thread maintains its own browser name.
     *
     * Example:
     * Thread 1 -> chrome
     * Thread 2 -> firefox
     * Thread 3 -> edge
     */
    private static final ThreadLocal<String> BROWSER =
            new ThreadLocal<>();

    // Prevent object creation.
    private BrowserContext() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Stores browser configuration for the current thread.
     *
     * @param browser Selected browser.
     */
    public static void setBrowser(String browser) {

        if (browser == null || browser.isBlank()) {

            throw new IllegalArgumentException(
                    "Browser name cannot be null or empty."
            );
        }

        String selectedBrowser = browser.trim().toLowerCase();

        if (!selectedBrowser.equals("chrome")
                && !selectedBrowser.equals("firefox")
                && !selectedBrowser.equals("edge")) {

            throw new IllegalArgumentException(
                    "Unsupported browser: " + selectedBrowser
            );
        }

        BROWSER.set(selectedBrowser);

        System.out.println(
                "Browser Context Set: " + selectedBrowser
                        + " | Thread ID: "
                        + Thread.currentThread().getId()
        );

        logger.info(
                "Browser context initialized: {} for Thread: {}",
                selectedBrowser,
                Thread.currentThread().getId()
        );
    }

    /**
     * Retrieves the browser configured for the current thread.
     *
     * @return Browser name.
     */
    public static String getBrowser() {

        String browser = BROWSER.get();

        if (browser == null) {

            throw new IllegalStateException(
                    "Browser context is not initialized for Thread: "
                            + Thread.currentThread().getId()
            );
        }

        return browser;
    }

    /**
     * Removes browser configuration from the current thread.
     */
    public static void removeBrowser() {

        String browser = BROWSER.get();

        if (browser != null) {

            System.out.println(
                    "Removing Browser Context: " + browser
                            + " | Thread ID: "
                            + Thread.currentThread().getId()
            );

            logger.info(
                    "Removing browser context: {} for Thread: {}",
                    browser,
                    Thread.currentThread().getId()
            );
        }

        BROWSER.remove();
    }
}