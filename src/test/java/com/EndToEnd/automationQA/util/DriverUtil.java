package com.EndToEnd.automationQA.util;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class DriverUtil {

    private static WebDriver driver;
    private static Properties urlProperties = new Properties();
    private static Properties locatorProperties = new Properties();

    public static WebDriver getDriver() {
        if (driver == null) {
            initDriver("chrome");
        }
        return driver;
    }

    public static void initDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                options.addArguments("--disable-notifications");
                driver = new ChromeDriver(options);
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public static String getURL(String key) {
        if (urlProperties.isEmpty()) {
            loadProperties(urlProperties, "src/test/resources/config/CommonURL.properties");
        }
        return urlProperties.getProperty(key);
    }

    public static String getLocator(String key) {
        if (locatorProperties.isEmpty()) {
            loadProperties(locatorProperties, "src/test/resources/locator/CommonLocators.properties");
        }
        return locatorProperties.getProperty(key);
    }

    private static void loadProperties(Properties props, String filePath) {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties file: " + filePath, e);
        }
    }
}
