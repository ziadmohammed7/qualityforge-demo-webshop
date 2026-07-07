package tests;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLoginTest() {
        requireCredentials();
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        home.openLoginPage();
        login.login(ConfigReader.getValidEmail(), ConfigReader.getValidPassword());

        Assert.assertTrue(home.isUserLoggedIn(), "User should be logged in with valid credentials.");
    }

    @Test(priority = 2)
    public void invalidPasswordTest() {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        String email = ConfigReader.hasValidCredentials()
                ? ConfigReader.getValidEmail()
                : "unknown.user@example.com";

        home.openLoginPage();
        login.login(email, "WrongPassword123!");

        Assert.assertTrue(login.isErrorDisplayed(), "Login error should appear for invalid credentials.");
        Assert.assertTrue(login.getErrorMessage().contains("Login was unsuccessful"),
                "Expected unsuccessful login message was not found.");
    }

    @Test(priority = 3)
    public void emptyEmailTest() {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        home.openLoginPage();
        login.login("", "AnyPassword123!");

        Assert.assertTrue(login.isErrorDisplayed(), "Validation should appear when email is empty.");
    }

    @Test(priority = 4)
    public void emptyPasswordTest() {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        home.openLoginPage();
        login.login("qa.user@example.com", "");

        Assert.assertTrue(login.isErrorDisplayed(), "Validation should appear when password is empty.");
    }

    @Test(priority = 5)
    public void rememberMeCheckboxTest() {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        home.openLoginPage();
        login.setRememberMe(true);

        Assert.assertTrue(login.isRememberMeSelected(), "Remember Me should be selected.");
    }

    @Test(priority = 6)
    public void logoutTest() {
        requireCredentials();
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        home.openLoginPage();
        login.login(ConfigReader.getValidEmail(), ConfigReader.getValidPassword());
        Assert.assertTrue(home.isUserLoggedIn(), "User should be logged in before logout.");

        home.logoutIfLoggedIn();
        Assert.assertFalse(home.isUserLoggedIn(), "User should be logged out.");
    }

    private void requireCredentials() {
        if (!ConfigReader.hasValidCredentials()) {
            throw new SkipException(
                    "Set DEMO_WEBSHOP_EMAIL and DEMO_WEBSHOP_PASSWORD, or local config.properties values, to run this credential-dependent test.");
        }
    }
}
