package com.smartjobai.driver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Locale;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.smartjobai.config.ConfigReader;

/**
 * DriverFactory is responsible for creating WebDriver instances.
 *
 * Supported execution modes:
 * 1. LOCAL  - Executes browsers on the local machine.
 * 2. REMOTE - Executes browsers through Selenium Grid.
 *
 * Supported browsers:
 * 1. Chrome
 * 2. Firefox (LOCAL only unless a Firefox Grid node is configured)
 * 3. Edge
 *
 * ThreadLocal WebDriver management is handled by DriverManager.
 */
public final class DriverFactory {

    private static final Logger logger =
            LogManager.getLogger(DriverFactory.class);

    private static final String DEFAULT_GRID_URL =
            "http://localhost:4444";

    private DriverFactory() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Initializes a browser for the current execution thread.
     *
     * @param browser Browser name: chrome, firefox or edge.
     */
    public static void initDriver(String browser) {

        System.out.println("======================================");
        System.out.println("SMARTJOB AI - BROWSER INITIALIZATION");
        System.out.println("======================================");

        if (browser == null || browser.isBlank()) {
            throw new IllegalArgumentException(
                    "Browser name cannot be null or empty."
            );
        }

        if (DriverManager.isDriverInitialized()) {
            throw new IllegalStateException(
                    "Browser is already initialized for this thread."
            );
        }

        String browserName =
                browser.trim().toLowerCase(Locale.ROOT);

        String executionMode = "local";
        String initializationStage = "Reading configuration";

        WebDriver driver = null;
        boolean driverRegistered = false;

        try {

            // Read execution configuration.
            String configuredMode =
                    ConfigReader.get("executionMode");

            if (configuredMode != null && !configuredMode.isBlank()) {
                executionMode =
                        configuredMode.trim().toLowerCase(Locale.ROOT);
            }

            System.out.println("Selected Browser: " + browserName);
            System.out.println("Execution Mode: " + executionMode);

            logger.info(
                    "Starting browser initialization | Browser: {} | Mode: {} | Thread ID: {}",
                    browserName,
                    executionMode,
                    Thread.currentThread().getId()
            );

            boolean headless =
                    ConfigReader.getBoolean("headless");

            // Create browser based on execution mode.
            initializationStage = "Creating browser session";

            switch (executionMode) {

                case "local" -> {

                    logger.info(
                            "Creating local browser session: {}",
                            browserName
                    );

                    driver = createLocalDriver(
                            browserName,
                            headless
                    );
                }

                case "remote" -> {

                    logger.info(
                            "Creating remote browser session through Selenium Grid: {}",
                            browserName
                    );

                    driver = createRemoteDriver(
                            browserName,
                            headless
                    );
                }

                default -> throw new IllegalArgumentException(
                        "Unsupported execution mode: "
                                + executionMode
                                + ". Supported modes: local, remote."
                );
            }

            // Configure browser timeouts.
            initializationStage = "Configuring browser timeouts";

            driver.manage()
                    .timeouts()
                    .implicitlyWait(Duration.ZERO);

            driver.manage()
                    .timeouts()
                    .pageLoadTimeout(Duration.ofSeconds(60));

            driver.manage()
                    .timeouts()
                    .scriptTimeout(Duration.ofSeconds(30));

            // Register WebDriver in ThreadLocal.
            initializationStage = "Registering WebDriver in DriverManager";

            DriverManager.setDriver(driver);
            driverRegistered = true;

            // Capture session information.
            String sessionId = "Not available";

            if (driver instanceof RemoteWebDriver remoteDriver) {

                if (remoteDriver.getSessionId() != null) {
                    sessionId =
                            remoteDriver.getSessionId().toString();
                }
            }

            System.out.println("Browser Successfully Initialized");
            System.out.println("Browser: " + browserName);
            System.out.println("Execution Mode: " + executionMode);
            System.out.println("Session ID: " + sessionId);
            System.out.println(
                    "Thread ID: " + Thread.currentThread().getId()
            );

            logger.info(
                    "Browser initialized successfully | Browser: {} | Mode: {} | Session ID: {} | Thread ID: {}",
                    browserName,
                    executionMode,
                    sessionId,
                    Thread.currentThread().getId()
            );

        } catch (RuntimeException e) {

            System.out.println(
                    "Browser Initialization Failed: " + e.getMessage()
            );

            logger.error(
                    "Browser initialization failed | Browser: {} | Mode: {} | Stage: {} | Thread ID: {}",
                    browserName,
                    executionMode,
                    initializationStage,
                    Thread.currentThread().getId(),
                    e
            );

            // Clean up partially initialized browser sessions.
            if (driver != null) {

                try {

                    driver.quit();

                    logger.info(
                            "Browser session cleanup successful after initialization failure."
                    );

                } catch (RuntimeException cleanupException) {

                    logger.error(
                            "Failed to close browser after initialization failure.",
                            cleanupException
                    );
                }
            }

            // Remove ThreadLocal reference if registration occurred.
            if (driverRegistered) {

                DriverManager.unloadDriver();

                logger.info(
                        "ThreadLocal reference removed after initialization failure."
                );
            }

            throw e;
        }
    }

    /**
     * Creates a local browser instance.
     *
     * Selenium Manager automatically resolves browser drivers.
     */
    private static WebDriver createLocalDriver(
            String browserName,
            boolean headless) {

        return switch (browserName) {

            case "chrome" -> {

                System.out.println("Launching Local Chrome Browser");

                ChromeOptions options =
                        createChromeOptions(headless);

                yield new ChromeDriver(options);
            }

            case "firefox" -> {

                System.out.println("Launching Local Firefox Browser");

                FirefoxOptions options =
                        createFirefoxOptions(headless);

                yield new FirefoxDriver(options);
            }

            case "edge" -> {

                System.out.println(
                        "Launching Local Microsoft Edge Browser"
                );

                EdgeOptions options =
                        createEdgeOptions(headless);

                yield new EdgeDriver(options);
            }

            default -> throw new IllegalArgumentException(
                    "Unsupported local browser: " + browserName
                            + ". Supported browsers: Chrome, Firefox, Edge."
            );
        };
    }

    /**
     * Creates a remote browser instance through Selenium Grid.
     *
     * @param browserName Browser requested from Grid.
     * @param headless    Whether headless mode is enabled.
     */
    private static WebDriver createRemoteDriver(
            String browserName,
            boolean headless) {

        String gridUrl = ConfigReader.get("gridUrl");

        if (gridUrl == null || gridUrl.isBlank()) {
            gridUrl = DEFAULT_GRID_URL;
        }

        gridUrl = gridUrl.trim();

        URL remoteUrl = validateGridUrl(gridUrl);

        System.out.println(
                "Connecting to Selenium Grid: " + remoteUrl
        );

        logger.info(
                "Selenium Grid connection requested | URL: {} | Browser: {}",
                remoteUrl,
                browserName
        );

        return switch (browserName) {

            case "chrome" -> {

                System.out.println(
                        "Requesting Remote Chrome Session"
                );

                ChromeOptions options =
                        createChromeOptions(headless);

                yield new RemoteWebDriver(
                        remoteUrl,
                        options
                );
            }

            case "edge" -> {

                System.out.println(
                        "Requesting Remote Edge Session"
                );

                EdgeOptions options =
                        createEdgeOptions(headless);

                yield new RemoteWebDriver(
                        remoteUrl,
                        options
                );
            }

            default -> throw new IllegalArgumentException(
                    "Unsupported remote browser: " + browserName
                            + ". Docker Grid currently supports Chrome and Edge."
            );
        };
    }

    /**
     * Validates Selenium Grid URL before creating a remote session.
     *
     * @param gridUrl Selenium Grid URL.
     * @return Validated URL.
     */
    private static URL validateGridUrl(String gridUrl) {

        try {

            URI uri = URI.create(gridUrl);

            String scheme = uri.getScheme();

            if (scheme == null
                    || !(scheme.equalsIgnoreCase("http")
                    || scheme.equalsIgnoreCase("https"))) {

                throw new IllegalArgumentException(
                        "Selenium Grid URL must use HTTP or HTTPS."
                );
            }

            if (uri.getHost() == null || uri.getHost().isBlank()) {

                throw new IllegalArgumentException(
                        "Selenium Grid URL must contain a valid host."
                );
            }

            if (uri.getUserInfo() != null) {

                throw new IllegalArgumentException(
                        "Selenium Grid URL must not contain embedded credentials."
                );
            }

            if (uri.getPort() == 0 || uri.getPort() > 65535) {

                throw new IllegalArgumentException(
                        "Selenium Grid URL contains an invalid port."
                );
            }

            if (uri.getQuery() != null || uri.getFragment() != null) {

                throw new IllegalArgumentException(
                        "Selenium Grid URL must not contain a query or fragment."
                );
            }

            return uri.toURL();

        } catch (IllegalArgumentException | MalformedURLException e) {

            logger.error(
                    "Invalid Selenium Grid URL: {}",
                    gridUrl,
                    e
            );

            throw new IllegalArgumentException(
                    "Invalid Selenium Grid URL: " + gridUrl
                            + ". Check the URL scheme, host and port.",
                    e
            );
        }
    }

    /**
     * Creates Chrome browser options.
     */
    private static ChromeOptions createChromeOptions(
            boolean headless) {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");

        if (headless) {

            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");

            System.out.println("Chrome running in Headless Mode");
        }

        return options;
    }

    /**
     * Creates Firefox browser options.
     */
    private static FirefoxOptions createFirefoxOptions(
            boolean headless) {

        FirefoxOptions options = new FirefoxOptions();

        if (headless) {

            options.addArguments("-headless");

            System.out.println("Firefox running in Headless Mode");
        }

        return options;
    }

    /**
     * Creates Microsoft Edge browser options.
     */
    private static EdgeOptions createEdgeOptions(
            boolean headless) {

        EdgeOptions options = new EdgeOptions();

        options.addArguments("--start-maximized");

        if (headless) {

            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");

            System.out.println("Edge running in Headless Mode");
        }

        return options;
    }

    /**
     * Returns the WebDriver belonging to the current thread.
     *
     * @return Current WebDriver instance.
     */
    public static WebDriver getDriver() {

        return DriverManager.getDriver();
    }

    /**
     * Closes the current browser session.
     *
     * ThreadLocal reference is always removed.
     */
    public static void quitDriver() {

        if (!DriverManager.isDriverInitialized()) {

            System.out.println(
                    "No browser session found for current thread."
            );

            logger.debug(
                    "No browser session available for cleanup. Thread ID: {}",
                    Thread.currentThread().getId()
            );

            return;
        }

        WebDriver driver = DriverManager.getDriver();

        try {

            System.out.println(
                    "Closing Browser for Thread ID: "
                            + Thread.currentThread().getId()
            );

            logger.info(
                    "Closing browser session | Browser Driver: {} | Thread ID: {}",
                    driver.getClass().getSimpleName(),
                    Thread.currentThread().getId()
            );

            driver.quit();

            System.out.println("Browser Closed Successfully");

            logger.info("Browser session closed successfully.");

        } catch (RuntimeException e) {

            logger.error(
                    "Error while closing browser session.",
                    e
            );

            System.out.println(
                    "Browser Cleanup Error: " + e.getMessage()
            );

            throw e;

        } finally {

            DriverManager.unloadDriver();
        }
    }
}