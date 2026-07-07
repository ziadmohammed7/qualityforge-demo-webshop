package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    private static final String PASSWORD = "QfTest123!";

    @Test(priority = 1)
    public void validRegistrationTest() {
        HomePage home = new HomePage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        home.openRegisterPage();
        registerPage.register("Quality", "Engineer", uniqueEmail(), PASSWORD, PASSWORD);

        Assert.assertTrue(registerPage.isRegistrationSuccessMessageDisplayed(),
                "Registration success message should be displayed.");
    }

    @Test(priority = 2)
    public void registrationWithExistingEmailShowsError() {
        HomePage home = new HomePage(driver);
        RegisterPage registerPage = new RegisterPage(driver);
        String email = uniqueEmail();

        home.openRegisterPage();
        registerPage.register("Quality", "Engineer", email, PASSWORD, PASSWORD);
        Assert.assertTrue(registerPage.isRegistrationSuccessMessageDisplayed(),
                "First registration should create the duplicate-test user.");

        home.logoutIfLoggedIn();
        home.openRegisterPage();
        registerPage.register("Quality", "Engineer", email, PASSWORD, PASSWORD);

        Assert.assertTrue(registerPage.isErrorDisplayed(), "Duplicate email error should be displayed.");
        Assert.assertTrue(registerPage.getErrorMessage().contains("The specified email already exists"),
                "Expected duplicate email message was not found.");
    }

    @Test(priority = 3)
    public void registrationWithEmptyFieldsShowsError() {
        HomePage home = new HomePage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        home.openRegisterPage();
        registerPage.submitEmptyForm();

        Assert.assertTrue(registerPage.areFieldErrorsDisplayed(),
                "Field validation messages should be displayed for an empty registration form.");
    }

    private String uniqueEmail() {
        return "qualityforge+" + System.currentTimeMillis() + "@example.com";
    }
}
