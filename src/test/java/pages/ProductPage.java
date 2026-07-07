package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {

    private final By firstProductAddToCartButton = By.cssSelector(".product-item input.product-box-add-to-cart-button");
    private final By barNotification = By.id("bar-notification");
    private final By notificationCloseButton = By.cssSelector("#bar-notification .close");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void openBooksCategory(String baseUrl) {
        driver.get(baseUrl.replaceAll("/+$", "") + "/books");
    }

    public void addFirstListedProductToCart() {
        click(firstProductAddToCartButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(barNotification));
    }

    public boolean isAddToCartNotificationDisplayed() {
        return isVisible(barNotification);
    }

    public void closeNotificationIfVisible() {
        if (isPresent(notificationCloseButton)) {
            click(notificationCloseButton);
        }
    }
}
