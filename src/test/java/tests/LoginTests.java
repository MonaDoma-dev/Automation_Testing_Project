package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Pages.DashboardPage;
import Pages.LoginPage;
import Utils.DriverManager;
import Utils.JsonDataReader;
import Utils.RetryAnalyzer;

import java.util.ArrayList;

public class LoginTests extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][]{
                {JsonDataReader.getData("validUser", "username"), JsonDataReader.getData("validUser", "password")}
        };
    }

    @Test(dataProvider = "loginData", retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.BLOCKER)
    @Description("Test Case #1: Login with valid credentials")
    public void testValidLogin(String username, String password) {
        logger.info("Executing Test Case #1: Valid Login");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(username, password);

        DashboardPage dashboardPage = new DashboardPage(DriverManager.getDriver());
        Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("/dashboard/index"));
        Assert.assertTrue(dashboardPage.isHeaderDisplayed());
        logger.info("Valid Login verification successful.");
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test Case #2: Login with invalid credentials")
    public void testInvalidLogin() {
        logger.info("Executing Test Case #2: Invalid Login");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(JsonDataReader.getData("invalidUser", "username"), JsonDataReader.getData("invalidUser", "password"));

        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials");
        logger.info("Invalid Login error message verified successfully.");
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.NORMAL)
    @Description("Test Case #3: Login with empty fields")
    public void testEmptyLogin() {
        logger.info("Executing Test Case #3: Empty Fields Login");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login("", "");

        Assert.assertTrue(loginPage.isRequiredMessageDisplayed());
        logger.info("Validation errors for empty fields verified.");
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.MINOR)
    @Description("Test Case #10: Verify the OrangeHRM footer/branding link")
    public void testFooterLink() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        Assert.assertTrue(loginPage.getFooterText().contains("OrangeHRM, Inc"));
        loginPage.clickFooterLink();

        // wait brief moment for new tab
        try { Thread.sleep(2000); } catch (Exception ignored) {}

        ArrayList<String> tabs = new ArrayList<>(DriverManager.getDriver().getWindowHandles());
        if (tabs.size() > 1) {
            DriverManager.getDriver().switchTo().window(tabs.get(1));
        }
        Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("orangehrm.com"));
    }
}