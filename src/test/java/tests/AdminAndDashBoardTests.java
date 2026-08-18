package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.AdminPage;
import Pages.DashboardPage;
import Pages.LoginPage;
import Utils.DriverManager;
import Utils.JsonDataReader;
import Utils.RetryAnalyzer;

import java.util.Arrays;
import java.util.List;

public class AdminAndDashBoardTests extends BaseTest {

    @BeforeMethod
    public void loginBeforeTest() {
        logger.info("Pre-condition: Logging in for Admin and Dashboard tests");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(JsonDataReader.getData("validUser", "username"), JsonDataReader.getData("validUser", "password"));
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.NORMAL)
    @Description("Test Case #9: Verify Admin > Add User page")
    public void testVerifyAddUserPage() {
        logger.info("Executing Test Case #9: Verify Add User Page Elements");
        AdminPage adminPage = new AdminPage(DriverManager.getDriver());
        adminPage.navigateToAddUser();
        Assert.assertTrue(adminPage.isAddUserFormComplete());
        logger.info("Add User form elements verified successfully.");
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.NORMAL)
    @Description("Test Case #11: Verify sidebar menu UI")
    public void testVerifySidebarMenu() {
        logger.info("Executing Test Case #11: Verify Sidebar Menu UI");
        DashboardPage dashboardPage = new DashboardPage(DriverManager.getDriver());
        List<String> actualMenu = dashboardPage.getSidebarMenuItemsText();

        List<String> expectedItems = Arrays.asList(
                "Admin", "PIM", "Leave", "Time", "Recruitment",
                "My Info", "Performance", "Dashboard", "Directory"
        );

        for (String expectedItem : expectedItems) {
            Assert.assertTrue(actualMenu.contains(expectedItem), "Missing sidebar item: " + expectedItem);
        }
        logger.info("Sidebar menu items verified successfully.");
    }
}