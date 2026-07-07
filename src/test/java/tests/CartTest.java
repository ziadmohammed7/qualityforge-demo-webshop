package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

public class CartTest extends BaseTest {

    @Test(priority = 1)
    public void addBookToCartFromListing() {
        ProductPage productPage = new ProductPage(driver);
        HomePage home = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        productPage.openBooksCategory(baseUrl);
        productPage.addFirstListedProductToCart();
        Assert.assertTrue(productPage.isAddToCartNotificationDisplayed(),
                "Add-to-cart notification should be displayed.");

        productPage.closeNotificationIfVisible();
        home.openShoppingCart();

        Assert.assertTrue(cartPage.hasCartItems(), "Cart should contain the added product.");
        Assert.assertFalse(cartPage.getFirstProductName().isBlank(), "Cart product name should not be blank.");
    }

    @Test(priority = 2)
    public void updateProductQuantityInCart() {
        ProductPage productPage = new ProductPage(driver);
        HomePage home = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        productPage.openBooksCategory(baseUrl);
        productPage.addFirstListedProductToCart();
        productPage.closeNotificationIfVisible();
        home.openShoppingCart();
        cartPage.updateFirstProductQuantity(2);

        Assert.assertEquals(cartPage.getFirstProductQuantity(), "2", "Cart quantity should be updated.");
    }

    @Test(priority = 3)
    public void removeProductFromCart() {
        ProductPage productPage = new ProductPage(driver);
        HomePage home = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        productPage.openBooksCategory(baseUrl);
        productPage.addFirstListedProductToCart();
        productPage.closeNotificationIfVisible();
        home.openShoppingCart();
        cartPage.removeFirstProduct();

        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty after removing the product.");
    }
}
