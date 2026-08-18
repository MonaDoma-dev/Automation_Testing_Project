package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.LoginPage;
import Pages.PIMPage;
import Utils.DriverManager;
import Utils.JsonDataReader;
import Utils.RetryAnalyzer;

public class PIMTests extends BaseTest {

    @BeforeMethod
    public void loginBeforeTest() {
        logger.info("Pre-condition: Logging in for PIM tests");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(JsonDataReader.getData("validUser", "username"), JsonDataReader.getData("validUser", "password"));
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.NORMAL)
    @Description("Test Case #4: Search employee by name")
    public void testSearchEmployee() {
        logger.info("Executing Test Case #4: Search Employee");
        PIMPage pimPage = new PIMPage(DriverManager.getDriver());

        pimPage.navigateToEmployeeList();

        String searchKeyword = JsonDataReader.getData("employee", "firstName");
        pimPage.searchEmployee(searchKeyword);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(pimPage.isEmployeeInTable(searchKeyword), "Search failed: Employee not found in table!");
        logger.info("Search employee verified successfully.");
    }
    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.NORMAL)
    @Description("Test Case #5: Search for a non-existing employee")
    public void testSearchNonExistingEmployee() {
        logger.info("Executing Test Case #5: Search Non-existing Employee");
        PIMPage pimPage = new PIMPage(DriverManager.getDriver());
        pimPage.navigateToEmployeeList();
        pimPage.searchEmployee("NonExistingUser999");
        Assert.assertTrue(pimPage.isNoRecordsFoundDisplayed());
        logger.info("'No Records Found' message displayed as expected.");
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.NORMAL)
    @Description("Test Case #6: Open Add Employee page")
    public void testOpenAddEmployeePage() {
        logger.info("Executing Test Case #6: Open Add Employee Page");
        PIMPage pimPage = new PIMPage(DriverManager.getDriver());
        pimPage.navigateToAddEmployee();
        Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("/pim/addEmployee"));
        Assert.assertTrue(pimPage.isAddEmployeeFormDisplayed());
        logger.info("Add Employee page UI verified.");
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.NORMAL)
    @Description("Test Case #7: Add employee with empty required field")
    public void testAddEmployeeEmptyFirstName() {
        logger.info("Executing Test Case #7: Add Employee with Empty First Name");
        PIMPage pimPage = new PIMPage(DriverManager.getDriver());
        pimPage.navigateToAddEmployee();
        pimPage.addEmployee("", "Doe");
        Assert.assertTrue(pimPage.isRequiredErrorDisplayed());
        logger.info("Validation error 'Required' verified under First Name.");
    }



    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test Case #8: End-to-end add new employee successfully")
    public void testAddEmployeeE2E() {
        logger.info("Executing Test Case #8: End-to-End Add Employee");
        PIMPage pimPage = new PIMPage(DriverManager.getDriver());
        pimPage.navigateToAddEmployee();

        String fName = JsonDataReader.getData("employee", "firstName");
        String lName = JsonDataReader.getData("employee", "lastName");

        pimPage.addEmployee(fName, lName);

        org.openqa.selenium.support.ui.WebDriverWait customWait =
                new org.openqa.selenium.support.ui.WebDriverWait(DriverManager.getDriver(), java.time.Duration.ofSeconds(10));

        boolean isUrlCorrect = customWait.until(
                org.openqa.selenium.support.ui.ExpectedConditions.urlContains("/pim/viewPersonalDetails")
        );

        Assert.assertTrue(isUrlCorrect, "URL does not contain /pim/viewPersonalDetails");

        pimPage.navigateToEmployeeList();
        pimPage.searchEmployee(fName);
        Assert.assertTrue(pimPage.isEmployeeInTable(fName));
        logger.info("E2E Employee creation and search verified successfully.");
    }
}