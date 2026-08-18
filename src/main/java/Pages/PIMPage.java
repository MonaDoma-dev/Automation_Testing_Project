package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage extends BasePage {

    private final By pimMenu = By.xpath("//span[text()='PIM']");
    private final By employeeListSubMenu = By.xpath("//a[text()='Employee List']");
    private final By addEmployeeSubMenu = By.xpath("//a[text()='Add Employee']");

    private final By employeeNameSearchInput = By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div//input");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By tableResult = By.cssSelector(".oxd-table-card");
    private final By noRecordsFoundText = By.xpath("//span[text()='No Records Found']");

    private final By firstNameInput = By.name("firstName");
    private final By lastNameInput = By.name("lastName");
    private final By saveButton = By.cssSelector("button[type='submit']");
    private final By requiredError = By.cssSelector(".oxd-input-field-error-message");

    public PIMPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToPIM() {
        click(pimMenu);
    }

    public void navigateToEmployeeList() {
        navigateToPIM();
        click(employeeListSubMenu);
    }

    public void navigateToAddEmployee() {
        navigateToPIM();
        click(addEmployeeSubMenu);
    }

    public void searchEmployee(String name) {
        sendKeys(employeeNameSearchInput, name);
        click(searchButton);
    }

    public boolean isEmployeeInTable(String employeeName) {

        String tableText = driver.findElement(By.cssSelector(".oxd-table-card")).getText().toLowerCase();
        return tableText.contains(employeeName.toLowerCase());
    }

    public boolean isNoRecordsFoundDisplayed() {
        return isDisplayed(noRecordsFoundText);
    }

    public boolean isAddEmployeeFormDisplayed() {
        return isDisplayed(firstNameInput) && isDisplayed(lastNameInput);
    }

    public void addEmployee(String firstName, String lastName) {
        if (!firstName.isEmpty()) sendKeys(firstNameInput, firstName);
        if (!lastName.isEmpty()) sendKeys(lastNameInput, lastName);
        click(saveButton);
    }

    public boolean isRequiredErrorDisplayed() {
        return isDisplayed(requiredError);
    }
}