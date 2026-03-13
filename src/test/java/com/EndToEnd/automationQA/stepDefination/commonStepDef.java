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

public class commonStepDef {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        DriverUtil.initDriver("chrome");
        driver = DriverUtil.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ScreenshotUtil.captureScreenshotAsBytes();
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
        DriverUtil.quitDriver();
    }

    // ─── Login Step Definitions ───────────────────────────────────────────────

    @Given("I am on the OrangeHRM login page")
    public void iAmOnTheLoginPage() {
        String url = DriverUtil.getURL("base.url");
        driver.get(url);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(DriverUtil.getLocator("login.username.input"))));
        System.out.println("Navigated to: " + url);
    }

    @When("I enter username {string}")
    public void iEnterUsername(String username) {
        WebElement usernameField = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(DriverUtil.getLocator("login.username.input"))));
        usernameField.clear();
        usernameField.sendKeys(username);
        System.out.println("Entered username: " + username);
    }

    @And("I enter password {string}")
    public void iEnterPassword(String password) {
        WebElement passwordField = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(DriverUtil.getLocator("login.password.input"))));
        passwordField.clear();
        passwordField.sendKeys(password);
        System.out.println("Entered password: ****");
    }

    @And("I click the login button")
    public void iClickTheLoginButton() {
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(DriverUtil.getLocator("login.submit.button"))));
        loginBtn.click();
        System.out.println("Clicked Login button");
    }

    @Then("I should be redirected to the dashboard")
    public void iShouldBeRedirectedToDashboard() {
        wait.until(ExpectedConditions.urlContains("dashboard"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("dashboard"),
                "Expected dashboard URL but got: " + currentUrl);
        System.out.println("Successfully logged in. Current URL: " + currentUrl);
    }

    @Then("I should see an error message {string}")
    public void iShouldSeeAnErrorMessage(String expectedMessage) {
        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(DriverUtil.getLocator("login.error.message"))));
        String actualMessage = errorMsg.getText();
        Assert.assertEquals(actualMessage, expectedMessage,
                "Error message mismatch!");
        System.out.println("Error message verified: " + actualMessage);
    }
}
