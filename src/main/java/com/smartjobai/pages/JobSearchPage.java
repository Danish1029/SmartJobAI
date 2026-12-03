package com.smartjobai.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JobSearchPage extends BasePage {
    // Generic starter locators only. Add inspected, site-specific locators in source adapters.
    private final By searchBox = By.cssSelector("input[type='text']");
    private final By searchButton = By.cssSelector("button[type='submit']");

    public JobSearchPage(WebDriver driver) { super(driver); }
    public void open(String url) { driver.get(url); }
    public boolean isSearchBoxVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).isDisplayed();
    }
    public void search(String keyword) {
        WebElement box = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        box.clear(); box.sendKeys(keyword);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }
    public String getPageTitle() { return driver.getTitle(); }
}
