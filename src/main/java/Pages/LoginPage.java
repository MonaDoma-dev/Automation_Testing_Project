package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorMessage = By.cssSelector(".oxd-alert-content-text");
    private final By fieldValidationErrors = By.cssSelector(".oxd-input-field-error-message");
    private final By footerLink = By.xpath("//a[contains(text(),'OrangeHRM, Inc')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        sendKeys(usernameField, username);
        sendKeys(passwordField, password);
        click(loginButton);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isRequiredMessageDisplayed() {
        return isDisplayed(fieldValidationErrors);
    }

    public String getFooterText() {
        return getText(footerLink);
    }

    public void clickFooterLink() {
        click(footerLink);
    }
}