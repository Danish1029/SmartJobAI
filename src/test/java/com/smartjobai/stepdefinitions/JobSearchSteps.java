package com.smartjobai.stepdefinitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import com.smartjobai.config.ConfigReader;
import com.smartjobai.driver.DriverFactory;
import com.smartjobai.driver.DriverManager;
import com.smartjobai.pages.JobSearchPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

/**
 * JobSearchSteps contains the Java implementations
 * corresponding to the Gherkin steps in job_search.feature.
 *
 * It connects:
 * Feature File -> Step Definitions -> Page Object -> Selenium WebDriver
 */
public class JobSearchSteps {

    private static final Logger logger =
            LogManager.getLogger(JobSearchSteps.class);

    // Page Object reference.
    private JobSearchPage jobSearchPage;

    /**
     * GIVEN: The browser is launched.
     *
     * The browser is initialized by the Cucumber @Before Hook.
     * This method verifies that the current thread has an active
     * WebDriver reference.
     */
    @Given("the browser is launched")
    public void theBrowserIsLaunched() {

        System.out.println("STEP 1: Verifying browser initialization...");

        logger.info("Verifying browser initialization.");

        Assert.assertTrue(
                DriverManager.isDriverInitialized(),
                "WebDriver is not initialized. Check the Cucumber Hooks."
        );

        // Initialize the Page Object using the current WebDriver.
        jobSearchPage = new JobSearchPage(DriverFactory.getDriver());

        System.out.println("Browser is initialized successfully.");

        logger.info("Browser initialization verified successfully.");
    }

    /**
     * WHEN: I open the configured start page.
     *
     * Reads the application URL from config.properties
     * and navigates to that URL using the Page Object.
     */
    @When("I open the configured start page")
    public void iOpenTheConfiguredStartPage() {

        System.out.println("STEP 2: Opening configured start page...");

        logger.info("Opening configured start page.");

        // Read the URL from config.properties.
        String applicationUrl = ConfigReader.get("url");

        System.out.println("Application URL: " + applicationUrl);

        logger.info("Navigating to URL: {}", applicationUrl);

        // Navigate through the Page Object.
        jobSearchPage.open(applicationUrl);

        System.out.println("Configured start page opened successfully.");

        logger.info("Configured start page opened successfully.");
    }

    /**
     * THEN: The page title should not be empty.
     *
     * Retrieves the browser page title and validates it
     * using TestNG assertions.
     */
    @Then("the page title should not be empty")
    public void thePageTitleShouldNotBeEmpty() {

        System.out.println("STEP 3: Validating page title...");

        logger.info("Validating page title.");

        String pageTitle = jobSearchPage.getPageTitle();

        System.out.println("Page Title: " + pageTitle);

        logger.info("Retrieved page title: {}", pageTitle);

        // TestNG assertion.
        Assert.assertNotNull(
                pageTitle,
                "Page title should not be null."
        );

        Assert.assertFalse(
                pageTitle.isBlank(),
                "Page title should not be empty."
        );

        System.out.println("Page title validation passed.");

        logger.info("Page title validation passed.");
    }
}