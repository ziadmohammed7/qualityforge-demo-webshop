package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.lang.reflect.Method;

public class ExtentListener implements ITestListener, ISuiteListener {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST_THREAD = new ThreadLocal<>();

    @Override
    public void onStart(ISuite suite) {
        extent = ExtentManager.getExtent();
    }

    @Override
    public void onFinish(ISuite suite) {
        if (extent != null) {
            extent.flush();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName())
                .assignCategory(result.getTestClass().getName())
                .assignAuthor("QA Engineer");
        TEST_THREAD.set(test);
        test.info("Test started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        currentTest().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = currentTest();
        test.fail(result.getThrowable());

        WebDriver driver = resolveDriver(result);
        String screenshotPath = ScreenshotUtils.takeScreenshot(driver, result.getMethod().getMethodName());
        if (!screenshotPath.isBlank()) {
            test.addScreenCaptureFromPath(screenshotPath);
            test.info("Screenshot: " + screenshotPath);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = currentTest();
        if (result.getThrowable() != null) {
            test.skip(result.getThrowable());
        } else {
            test.skip("Test skipped");
        }
    }

    private ExtentTest currentTest() {
        ExtentTest test = TEST_THREAD.get();
        if (test == null) {
            test = extent.createTest("Untracked Test");
            TEST_THREAD.set(test);
        }
        return test;
    }

    private WebDriver resolveDriver(ITestResult result) {
        Object instance = result.getInstance();
        if (instance == null) {
            return null;
        }

        try {
            Method getDriver = instance.getClass().getMethod("getDriver");
            Object driver = getDriver.invoke(instance);
            if (driver instanceof WebDriver webDriver) {
                return webDriver;
            }
        } catch (ReflectiveOperationException ignored) {
            // Tests without a WebDriver do not need screenshots.
        }
        return null;
    }
}
