package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage extends BasePage {

    private final By adminMenu = By.xpath("//span[text()='Admin']");
    private final By addButton = By.xpath("//button[contains(.,'Add')]");

    private final By userRoleLabel = By.xpath("//label[text()='User Role']");
    private final By employeeNameLabel = By.xpath("//label[text()='Employee Name']");
    private final By usernameLabel = By.xpath("//label[text()='Username']");
    private final By passwordLabel = By.xpath("//label[text()='Password']");

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToAddUser() {
        click(adminMenu);
        click(addButton);
    }

    public boolean isAddUserFormComplete() {
        return isDisplayed(userRoleLabel) && isDisplayed(employeeNameLabel) &&
                isDisplayed(usernameLabel) && isDisplayed(passwordLabel);
    }
}