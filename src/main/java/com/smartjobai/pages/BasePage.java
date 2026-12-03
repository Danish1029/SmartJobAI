package com.smartjobai.pages;

// Java imports
import java.time.Duration;
import java.util.List;

// Selenium imports
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

// Log4j2 imports
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// Project imports
import com.smartjobai.config.ConfigReader;


/**
 * BasePage is the parent class for all Page Object classes.
 *
 * It contains reusable Selenium methods that can be
 * accessed by child page classes.
 *
 * Examples:
 * LinkedInPage
 * NaukriPage
 * InstahyrePage
 * CompanyCareerPage
 *
 * This class follows the Page Object Model design pattern.
 */
public abstract class BasePage {

    // WebDriver instance belonging to the current execution thread.
    protected final WebDriver driver;

    // Explicit wait object reused by all child page classes.
    protected final WebDriverWait wait;

    // Log4j2 logger for recording page-level activities.
    protected final Logger logger =
            LogManager.getLogger(getClass());


    /**
     * Constructor of BasePage.
     *
     * @param driver WebDriver instance passed from DriverManager.
     *
     * The constructor initializes WebDriver and WebDriverWait.
     */
    protected BasePage(WebDriver driver) {

        // Validate WebDriver before initializing the page object.
        if (driver == null) {

            throw new IllegalArgumentException(
                    "WebDriver cannot be null while initializing BasePage."
            );
        }

        this.driver = driver;

        // Read explicit wait timeout from configuration.
        int explicitWait = Integer.parseInt(
                ConfigReader.get("explicitWait")
        );

        // Initialize explicit wait.
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(explicitWait)
        );

        System.out.println(
                "BasePage initialized for Thread: "
                + Thread.currentThread().getId()
        );

        logger.info("BasePage initialized successfully.");
    }


    // =====================================================
    // 1. WAIT FOR ELEMENT VISIBILITY
    // =====================================================

    /**
     * Waits until an element becomes visible.
     *
     * @param locator Selenium locator.
     * @return Visible WebElement.
     */
    protected WebElement waitForVisibility(By locator) {

        System.out.println(
                "Waiting for element visibility: " + locator
        );

        logger.info("Waiting for element visibility: {}", locator);

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }


    /**
     * Waits until an existing WebElement becomes visible.
     *
     * @param element WebElement.
     * @return Visible WebElement.
     */
    protected WebElement waitForVisibility(WebElement element) {

        return wait.until(
                ExpectedConditions.visibilityOf(element)
        );
    }


    // =====================================================
    // 2. WAIT FOR ELEMENT CLICKABILITY
    // =====================================================

    /**
     * Waits until an element becomes clickable.
     *
     * @param locator Selenium locator.
     * @return Clickable WebElement.
     */
    protected WebElement waitForClickability(By locator) {

        System.out.println(
                "Waiting for element clickability: " + locator
        );

        logger.info("Waiting for element clickability: {}", locator);

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }


    // =====================================================
    // 3. CLICK ELEMENT
    // =====================================================

    /**
     * Waits for an element and clicks it.
     *
     * @param locator Selenium locator.
     */
    protected void clickElement(By locator) {

        System.out.println("Clicking element: " + locator);

        logger.info("Clicking element: {}", locator);

        waitForClickability(locator).click();
    }


    /** ========================================
     * Clicks an existing WebElement after waiting.
     *
     * @param element WebElement.
     */
/*    protected void clickElement(WebElement element) {

        System.out.println("Clicking WebElement.");

        waitForClickability(
                elementLocatorNotRequired()
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(element)
        ).click();
    } 
    ======================================*/
    
    /**
     * Clicks an existing WebElement after waiting until clickable.
     *
     * @param element WebElement to click.
     */
    protected void clickElement(WebElement element) {

        System.out.println("Clicking WebElement.");

        wait.until(
                ExpectedConditions.elementToBeClickable(element)
        ).click();
    }


    /*
     * Internal placeholder is not required for WebElement clicks.
     * The actual clickable wait is performed directly on the element.
     *
     * This method is intentionally not used.
     */
 
    
    /* ===========================
     * 
      private By elementLocatorNotRequired() {
     
        return By.tagName("body");
    }
================================== */


    // =====================================================
    // 4. ENTER TEXT
    // =====================================================

    /**
     * Clears an input field and enters the supplied text.
     *
     * @param locator Selenium locator.
     * @param text Text to enter.
     */
    protected void enterText(By locator, String text) {

        if (text == null) {

            throw new IllegalArgumentException(
                    "Text cannot be null."
            );
        }

        System.out.println(
                "Entering text into element: " + locator
        );

        WebElement element = waitForVisibility(locator);

        element.clear();

        element.sendKeys(text);

        logger.info("Text entered successfully into: {}", locator);
    }


    /**
     * Clears an existing WebElement and enters text.
     *
     * @param element WebElement.
     * @param text Text to enter.
     */
    protected void enterText(WebElement element, String text) {

        if (element == null || text == null) {

            throw new IllegalArgumentException(
                    "WebElement and text cannot be null."
            );
        }

        waitForVisibility(element);

        element.clear();

        element.sendKeys(text);
    }


    // =====================================================
    // 5. GET ELEMENT TEXT
    // =====================================================

    /**
     * Retrieves visible text from an element.
     *
     * @param locator Selenium locator.
     * @return Element text.
     */
    protected String getElementText(By locator) {

        String text = waitForVisibility(locator).getText();

        System.out.println("Retrieved Element Text: " + text);

        return text;
    }


    // =====================================================
    // 6. CHECK ELEMENT VISIBILITY
    // =====================================================

    /**
     * Checks whether an element is displayed.
     *
     * Returns false when the element is not found
     * within the configured explicit wait.
     *
     * @param locator Selenium locator.
     * @return true if displayed, otherwise false.
     */
    protected boolean isElementDisplayed(By locator) {

        try {

            return waitForVisibility(locator).isDisplayed();

        } catch (org.openqa.selenium.TimeoutException e) {

            System.out.println(
                    "Element was not displayed: " + locator
            );

            logger.warn("Element not displayed: {}", locator);

            return false;
        }
    }


    // =====================================================
    // 7. CHECK ELEMENT ENABLED
    // =====================================================

    /**
     * Checks whether an element is enabled.
     *
     * @param locator Selenium locator.
     * @return true if enabled, otherwise false.
     */
    protected boolean isElementEnabled(By locator) {

        return waitForVisibility(locator).isEnabled();
    }


    // =====================================================
    // 8. DROPDOWN HANDLING
    // =====================================================

    /**
     * Selects a dropdown option using visible text.
     *
     * @param locator Dropdown locator.
     * @param visibleText Option text.
     */
    protected void selectDropdownByVisibleText(
            By locator,
            String visibleText) {

        WebElement dropdown = waitForVisibility(locator);

        Select select = new Select(dropdown);

        select.selectByVisibleText(visibleText);

        System.out.println(
                "Selected dropdown value: " + visibleText
        );

        logger.info(
                "Dropdown value selected: {}",
                visibleText
        );
    }


    // =====================================================
    // 9. SCROLL TO ELEMENT
    // =====================================================

    /**
     * Scrolls the browser until the element becomes visible.
     *
     * @param locator Selenium locator.
     */
    protected void scrollToElement(By locator) {

        WebElement element = waitForVisibility(locator);

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element
        );

        System.out.println(
                "Scrolled to element: " + locator
        );
    }


    // =====================================================
    // 10. GET PAGE TITLE
    // =====================================================

    /**
     * Retrieves the current browser page title.
     *
     * @return Current page title.
     */
    protected String getPageTitle() {

        String title = driver.getTitle();

        System.out.println("Current Page Title: " + title);

        return title;
    }


    // =====================================================
    // 11. WAIT FOR PAGE TITLE
    // =====================================================

    /**
     * Waits until the page title contains expected text.
     *
     * @param expectedTitle Expected title text.
     * @return true when title condition is satisfied.
     */
    protected boolean waitForPageTitle(String expectedTitle) {

        return wait.until(
                ExpectedConditions.titleContains(expectedTitle)
        );
    }


    // =====================================================
    // 12. KEYBOARD ACTIONS
    // =====================================================

    /**
     * Presses ENTER on an element.
     *
     * @param locator Selenium locator.
     */
    protected void pressEnter(By locator) {

        WebElement element = waitForClickability(locator);

        element.sendKeys(Keys.ENTER);

        System.out.println("ENTER key pressed.");
    }


    /**
     * Performs keyboard actions using Selenium Actions class.
     *
     * @param locator Element locator.
     * @param key Keyboard key.
     */
    protected void pressKey(By locator, Keys key) {

        WebElement element = waitForVisibility(locator);

        Actions actions = new Actions(driver);

        actions.moveToElement(element)
               .sendKeys(key)
               .perform();

        System.out.println("Keyboard action performed: " + key);
    }


    // =====================================================
    // 13. GET ALL MATCHING ELEMENTS
    // =====================================================

    /**
     * Returns all elements matching the supplied locator.
     *
     * @param locator Selenium locator.
     * @return List of matching WebElements.
     */
    protected List<WebElement> getElements(By locator) {

        return driver.findElements(locator);
    }

}