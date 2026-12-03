package com.smartjobai.hooks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.smartjobai.driver.BrowserContext;
import com.smartjobai.driver.DriverFactory;
import com.smartjobai.driver.DriverManager;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Hooks manages browser setup and cleanup around every Cucumber scenario.
 *
 * @Before:
 *      Initializes the browser before scenario execution.
 *
 * @After:
 *      Captures screenshots for failed scenarios and closes the browser.
 */
public class Hooks {

    private static final Logger logger = LogManager.getLogger(Hooks.class);

    /**
     * Runs before every Cucumber scenario.
     *
     * @param scenario Current Cucumber scenario.
     */
    @Before(order = 0)
    public void setUp(Scenario scenario) {

        System.out.println("\n========== SCENARIO STARTED ==========");
        System.out.println("Scenario: " + scenario.getName());

        logger.info("Starting scenario: {}", scenario.getName());

        try {

            // Read the browser name from config.properties.
        	String browser = BrowserContext.getBrowser();

            System.out.println("Configured Browser: " + browser);
            logger.info("Initializing browser: {}", browser);

            // Create and initialize the WebDriver for the current thread.
            DriverFactory.initDriver(browser);

            System.out.println("Browser initialized successfully.");
            logger.info("Browser initialized successfully for scenario: {}",
                    scenario.getName());

        } catch (RuntimeException e) {

            System.out.println("Browser initialization failed: " + e.getMessage());

            logger.error("Browser initialization failed for scenario: {}",
                    scenario.getName(), e);

            // Do not swallow initialization errors.
            // Cucumber must know that the scenario cannot execute.
            throw e;
        }
    }

    /**
     * Runs after every Cucumber scenario.
     *
     * Captures a screenshot if the scenario fails, then closes the browser.
     *
     * @param scenario Current Cucumber scenario.
     */
    @After(order = 0)
    public void tearDown(Scenario scenario) {

        System.out.println("\n========== SCENARIO FINISHED ==========");
        System.out.println("Scenario: " + scenario.getName());
        System.out.println("Scenario Status: " + scenario.getStatus());

        logger.info("Scenario '{}' finished with status: {}",
                scenario.getName(), scenario.getStatus());

        try {

            // Capture screenshots only when the scenario has failed.
            if (scenario.isFailed()) {

                System.out.println("Scenario failed. Capturing screenshot...");

                logger.error("Scenario failed: {}", scenario.getName());

                captureScreenshot(scenario);

            } else {

                System.out.println("Scenario passed. Screenshot not required.");

                logger.info("Scenario passed: {}", scenario.getName());
            }

        } catch (RuntimeException e) {

            // Screenshot errors should not hide the original scenario failure.
            System.out.println("Screenshot processing failed: " + e.getMessage());

            logger.error("Screenshot processing failed for scenario: {}",
                    scenario.getName(), e);

        } finally {

            // Browser cleanup must happen regardless of scenario outcome.
            try {

                if (DriverManager.isDriverInitialized()) {

                    System.out.println("Closing browser...");

                    logger.info("Closing browser for scenario: {}",
                            scenario.getName());

                    DriverFactory.quitDriver();

                    System.out.println("Browser closed successfully.");

                    logger.info("Browser closed successfully.");

                } else {

                    System.out.println("No active browser session found.");

                    logger.warn("No active browser session found during cleanup.");
                }

            } catch (RuntimeException e) {

                System.out.println("Browser cleanup failed: " + e.getMessage());

                logger.error("Browser cleanup failed for scenario: {}",
                        scenario.getName(), e);

            } finally {

                System.out.println("========== SCENARIO CLEANUP COMPLETED ==========\n");
            }
        }
    }

    /**
     * Captures a screenshot, attaches it to the Cucumber scenario,
     * and saves a copy under target/screenshots.
     *
     * @param scenario Current failed Cucumber scenario.
     */
    private void captureScreenshot(Scenario scenario) {

        // Avoid attempting a screenshot when browser initialization failed.
        if (!DriverManager.isDriverInitialized()) {

            logger.warn("Cannot capture screenshot because WebDriver is unavailable.");

            System.out.println("Screenshot skipped: WebDriver is not initialized.");

            return;
        }

        WebDriver driver = DriverFactory.getDriver();

        try {

            // Generate a unique screenshot name.
            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));

            String scenarioName = sanitizeFileName(scenario.getName());

            String screenshotName = scenarioName + "_" + timestamp;

            // Capture screenshot as bytes.
            // This allows the same screenshot to be attached and saved.
            byte[] screenshotBytes = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

            // Attach screenshot directly to the Cucumber report.
            scenario.attach(
                    screenshotBytes,
                    "image/png",
                    screenshotName
            );

            System.out.println("Screenshot attached to Cucumber report.");

            logger.info("Screenshot attached to Cucumber report: {}",
                    screenshotName);

            // Save screenshot inside the Maven target directory.
            try {

                Path screenshotDirectory = Paths.get(
                        System.getProperty("user.dir"),
                        "target",
                        "screenshots"
                );

                // Create the directory if it does not already exist.
                Files.createDirectories(screenshotDirectory);

                Path screenshotPath = screenshotDirectory.resolve(
                        screenshotName + ".png"
                );

                // Write screenshot bytes to the file.
                Files.write(screenshotPath, screenshotBytes);

                System.out.println("Screenshot saved at: " + screenshotPath);

                logger.info("Screenshot saved at: {}", screenshotPath);

            } catch (IOException e) {

                // A disk-saving failure should not prevent report attachment.
                System.out.println("Unable to save screenshot file: " + e.getMessage());

                logger.error("Unable to save screenshot file.", e);
            }

        } catch (RuntimeException e) {

            System.out.println("Unable to capture or attach screenshot: "
                    + e.getMessage());

            logger.error("Unable to capture or attach screenshot.", e);
        }
    }

    /**
     * Converts a scenario name into a safe filename.
     *
     * Removes characters that may be invalid in file paths.
     *
     * @param name Original scenario name.
     * @return Sanitized filename.
     */
    private String sanitizeFileName(String name) {

        return name.replaceAll("[^a-zA-Z0-9-_]", "_");
    }
}