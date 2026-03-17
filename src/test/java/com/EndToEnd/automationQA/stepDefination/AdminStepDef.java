package com.EndToEnd.automationQA.stepDefination;

import com.EndToEnd.automationQA.util.DriverUtil;
import com.EndToEnd.automationQA.util.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import com.EndToEnd.automationQA.util.WaitUtil;

import java.time.Duration;

public class AdminStepDef {

    private WebDriver driver;
    private WebDriverWait wait;
    private WaitUtil waitutil;


    @Before
    public void setup(){
        DriverUtil.initDriver("chrome");
        driver=DriverUtil.getDriver();
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        waitutil=new WaitUtil(driver,10);
    }


    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ScreenshotUtil.captureScreenshotAsBytes();
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
    }

    @And("user should validate the page name is {string}")
    public void userShouldValidateThePageNameIs(String pagename) {
        String acctualvalue=waitutil.waitForElementVisible(By.xpath("DashBoardHeader")).getText();
        Assert.assertEquals(acctualvalue,pagename);

    }

    @And("user goes to the Admin section")
    public void userGoesToTheAdminSection() {
        driver.findElement(By.xpath("AdminButton")).click();
    }
}
