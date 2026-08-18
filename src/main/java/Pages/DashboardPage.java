package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class DashboardPage extends BasePage {

    private final By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    private final By sidebarMenuItems = By.cssSelector(".oxd-main-menu-item");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isHeaderDisplayed() {
        return isDisplayed(dashboardHeader);
    }

    public List<String> getSidebarMenuItemsText() {
        List<WebElement> elements = driver.findElements(sidebarMenuItems);
        return elements.stream().map(WebElement::getText).collect(Collectors.toList());
    }
}