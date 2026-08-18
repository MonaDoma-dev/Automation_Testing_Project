package Utils;

import io.qameta.allure.Attachment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Attachment(value = "{0} Screenshot", type = "image/png")
    public byte[] saveScreenshot(String attachmentName, WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("==========================================");
        logger.info("STARTED TEST: " + result.getMethod().getMethodName());
        logger.info("==========================================");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("PASSED TEST: " + result.getMethod().getMethodName());

        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            saveScreenshot("PASSED - " + result.getMethod().getMethodName(), driver);
            logger.info("Success screenshot attached to Allure report.");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("FAILED TEST: " + result.getMethod().getMethodName());
        logger.error("ERROR CAUSE: ", result.getThrowable());

        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            saveScreenshot("FAILED - " + result.getMethod().getMethodName(), driver);
            logger.info("Failure screenshot attached to Allure report.");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("SKIPPED TEST (Retrying...): " + result.getMethod().getMethodName());
    }

    @Override
    public void onStart(ITestContext context) {
        logger.info("Starting Suite Execution: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("Finished Suite Execution: " + context.getName());
    }
}