package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import utils.ConfigReader;
import utils.DriverFactory;

public class BaseTest {

    protected WebDriver driver;
    protected String baseUrl;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        baseUrl = ConfigReader.getBaseUrl();
        driver = DriverFactory.createDriver();
        navigateHome();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            if (driver != null) {
                new HomePage(driver).logoutIfLoggedIn();
            }
        } catch (RuntimeException ignored) {
            // Browser cleanup must continue even if the current page cannot log out.
        } finally {
            DriverFactory.quitDriver(driver);
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    protected void navigateHome() {
        driver.get(baseUrl);
    }
}
