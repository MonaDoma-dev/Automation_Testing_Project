package tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Utils.ConfigReader;
import Utils.DriverManager;

import java.time.Duration;

public class BaseTest {

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp() {
        logger.info("Initializing test execution...");
        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("base.url");

        DriverManager.setDriver(browser);
        WebDriver driver = DriverManager.getDriver();
        logger.info("Browser launched: " + browser);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.get(url);
        logger.info("Navigated to URL: " + url);
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Closing browser...");
        DriverManager.quitDriver();
        logger.info("Test execution completed.");
    }
}