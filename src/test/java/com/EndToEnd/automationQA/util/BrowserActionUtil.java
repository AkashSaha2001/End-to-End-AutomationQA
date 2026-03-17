package com.EndToEnd.automationQA.util;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;

public class BrowserActionUtil {
    private WebDriver driver;

    public BrowserActionUtil(WebDriver driver) { this.driver = driver; }

    public void switchToNewTab() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
    }

    public void closeCurrentTab() { driver.close(); }

    public void acceptAlert() { driver.switchTo().alert().accept(); }
    public void dismissAlert() { driver.switchTo().alert().dismiss(); }
    public String getAlertText() { return driver.switchTo().alert().getText(); }

    public void switchToIframe(WebElement iframe) { driver.switchTo().frame(iframe); }
    public void switchToDefaultContent()          { driver.switchTo().defaultContent(); }

    public void navigateBack()    { driver.navigate().back(); }
    public void navigateForward() { driver.navigate().forward(); }
    public void refreshPage()     { driver.navigate().refresh(); }

    public void openNewTab(String url) {
        ((JavascriptExecutor) driver).executeScript("window.open('" + url + "', '_blank');");
    }
}
