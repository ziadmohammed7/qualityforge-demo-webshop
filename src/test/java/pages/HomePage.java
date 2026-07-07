package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By loginLink = By.className("ico-login");
    private final By logoutLink = By.className("ico-logout");
    private final By registerLink = By.className("ico-register");
    private final By shoppingCartLink = By.className("ico-cart");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openLoginPage() {
        click(loginLink);
    }

    public void openRegisterPage() {
        click(registerLink);
    }

    public void openShoppingCart() {
        click(shoppingCartLink);
    }

    public boolean isUserLoggedIn() {
        return isVisible(logoutLink);
    }

    public void logoutIfLoggedIn() {
        if (isPresent(logoutLink)) {
            click(logoutLink);
        }
    }
}
