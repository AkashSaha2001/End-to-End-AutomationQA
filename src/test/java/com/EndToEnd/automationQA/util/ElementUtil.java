package com.EndToEnd.automationQA.util;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class ElementUtil {
    private WebDriver driver;
    private WaitUtil waitUtil;

    public ElementUtil(WebDriver driver) {
        this.driver = driver;
        this.waitUtil = new WaitUtil(driver, 10);
    }

    public void click(By locator) {
        waitUtil.waitForElementClickable(locator).click();
        LogUtil.info("Clicked: " + locator);
    }

    public void type(By locator, String text) {
        WebElement el = waitUtil.waitForElementVisible(locator);
        el.clear();
        el.sendKeys(text);
        LogUtil.info("Typed '" + text + "' into: " + locator);
    }

    public String getText(By locator) {
        return waitUtil.waitForElementVisible(locator).getText();
    }

    public boolean isDisplayed(By locator) {
        try { return driver.findElement(locator).isDisplayed(); }
        catch (NoSuchElementException e) { return false; }
    }

    public void selectByVisibleText(By locator, String text) {
        new Select(waitUtil.waitForElementVisible(locator)).selectByVisibleText(text);
    }

    public void selectByIndex(By locator, int index) {
        new Select(waitUtil.waitForElementVisible(locator)).selectByIndex(index);
    }
}
