package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private final By genderMaleRadio = By.id("gender-male");
    private final By firstNameField = By.id("FirstName");
    private final By lastNameField = By.id("LastName");
    private final By emailField = By.id("Email");
    private final By passwordField = By.id("Password");
    private final By confirmPasswordField = By.id("ConfirmPassword");
    private final By registerButton = By.id("register-button");
    private final By successMessage = By.cssSelector("div.result");
    private final By errorSummary = By.cssSelector(".message-error, div.validation-summary-errors");
    private final By fieldErrors = By.cssSelector("span.field-validation-error");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void register(String firstName, String lastName, String email, String password, String confirmPassword) {
        click(genderMaleRadio);
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(emailField, email);
        type(passwordField, password);
        type(confirmPasswordField, confirmPassword);
        click(registerButton);
    }

    public void submitEmptyForm() {
        click(registerButton);
    }

    public boolean isRegistrationSuccessMessageDisplayed() {
        return isVisible(successMessage);
    }

    public boolean areFieldErrorsDisplayed() {
        return isVisible(fieldErrors);
    }

    public boolean isErrorDisplayed() {
        return isVisible(errorSummary) || isVisible(fieldErrors);
    }

    public String getErrorMessage() {
        if (isVisible(errorSummary)) {
            return text(errorSummary);
        }
        if (isVisible(fieldErrors)) {
            return text(fieldErrors);
        }
        return "";
    }
}
