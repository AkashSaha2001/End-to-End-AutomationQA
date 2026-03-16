package com.EndToEnd.automationQA.stepDefination;

import com.EndToEnd.automationQA.util.DriverUtil;
import com.EndToEnd.automationQA.util.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
public class AdminStepDef {


    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        DriverUtil.initDriver("chrome");
        driver = DriverUtil.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ScreenshotUtil.captureScreenshotAsBytes();
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
//        DriverUtil.quitDriver();
    }

//    ------------------- Admin Panel Step Definitions------------------------------




}
