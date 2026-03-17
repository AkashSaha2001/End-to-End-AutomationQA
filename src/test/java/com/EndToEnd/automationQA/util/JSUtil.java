package com.EndToEnd.automationQA.util;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JSUtil {
    private JavascriptExecutor js;

    public JSUtil(WebDriver driver) {
        this.js = (JavascriptExecutor) driver;
    }

    public void clickElement(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }

    public void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    public void highlightElement(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid red'", element);
    }

    public String getPageTitle() {
        return (String) js.executeScript("return document.title;");
    }

    public void setValue(WebElement element, String value) {
        js.executeScript("arguments[0].value=arguments[1];", element, value);
    }
}
