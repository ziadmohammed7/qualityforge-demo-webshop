package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By cartRows = By.cssSelector(".cart tbody tr.cart-item-row");
    private final By firstProductName = By.cssSelector(".cart tbody tr.cart-item-row .product-name");
    private final By firstQuantityInput = By.cssSelector(".cart tbody tr.cart-item-row input.qty-input");
    private final By firstRemoveCheckbox = By.cssSelector(".cart tbody tr.cart-item-row input[name='removefromcart']");
    private final By updateCartButton = By.cssSelector("input[name='updatecart']");
    private final By emptyCartMessage = By.cssSelector(".order-summary-content");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasCartItems() {
        return isVisible(cartRows);
    }

    public String getFirstProductName() {
        return text(firstProductName);
    }

    public void updateFirstProductQuantity(int quantity) {
        type(firstQuantityInput, String.valueOf(quantity));
        click(updateCartButton);
    }

    public String getFirstProductQuantity() {
        return visible(firstQuantityInput).getAttribute("value");
    }

    public void removeFirstProduct() {
        click(firstRemoveCheckbox);
        click(updateCartButton);
    }

    public boolean isCartEmpty() {
        return isVisible(emptyCartMessage)
                && text(emptyCartMessage).toLowerCase().contains("shopping cart is empty");
    }
}
