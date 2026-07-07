package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By emailField = By.id("Email");
    private final By passwordField = By.id("Password");
    private final By loginButton = By.cssSelector("input.login-button");
    private final By errorSummary = By.cssSelector("div.validation-summary-errors");
    private final By fieldErrors = By.cssSelector("span.field-validation-error");
    private final By rememberMeCheckbox = By.id("RememberMe");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        type(emailField, email);
        type(passwordField, password);
        click(loginButton);
    }

    public void setRememberMe(boolean selected) {
        boolean currentlySelected = isRememberMeSelected();
        if (currentlySelected != selected) {
            click(rememberMeCheckbox);
        }
    }

    public boolean isRememberMeSelected() {
        return visible(rememberMeCheckbox).isSelected();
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
