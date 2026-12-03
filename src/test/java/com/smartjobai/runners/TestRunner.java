package com.smartjobai.runners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.smartjobai.config.ConfigReader;
import com.smartjobai.driver.BrowserContext;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestRunner integrates Cucumber with TestNG.
 *
 * It also configures browser selection for every TestNG
 * scenario execution.
 */
@CucumberOptions(

    features = "src/test/resources/features",

    glue = {
        "com.smartjobai.hooks",
        "com.smartjobai.stepdefinitions"
    },

    plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json"
    },

    tags = "@smoke",

    monochrome = true

)
public class TestRunner extends AbstractTestNGCucumberTests {

    private static final Logger logger =
            LogManager.getLogger(TestRunner.class);

    /**
     * Executes before every Cucumber scenario.
     *
     * Reads the browser parameter from testng.xml.
     *
     * If no browser parameter is supplied, it uses
     * the browser configured in config.properties.
     */
    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void configureBrowser(
            @Optional("") String browser) {

        String selectedBrowser;

        if (browser == null || browser.isBlank()) {

            selectedBrowser = ConfigReader.get("browser");

        } else {

            selectedBrowser = browser;
        }

        BrowserContext.setBrowser(selectedBrowser);

        System.out.println(
                "TestNG selected browser: "
                        + BrowserContext.getBrowser()
        );

        logger.info(
                "Browser configured for scenario execution: {}",
                BrowserContext.getBrowser()
        );
    }

    /**
     * Supplies Cucumber scenarios to TestNG.
     *
     * Parallel execution is enabled.
     */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {

        return super.scenarios();
    }

    /**
     * Executes after every Cucumber scenario.
     *
     * Removes browser configuration from the current thread.
     */
    @AfterMethod(alwaysRun = true)
    public void clearBrowserContext() {

        BrowserContext.removeBrowser();
    }
}