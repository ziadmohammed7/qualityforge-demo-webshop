package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SearchPage;

public class SearchTest extends BaseTest {

    @Test(priority = 1)
    public void searchWithValidKeyword() {
        SearchPage search = new SearchPage(driver);

        search.search("computer");

        Assert.assertTrue(search.isProductListDisplayed(), "Product list should be displayed for a valid keyword.");
    }

    @Test(priority = 2)
    public void searchWithInvalidKeyword() {
        SearchPage search = new SearchPage(driver);

        search.search("xyz123-not-found");

        Assert.assertTrue(search.isNoResultsDisplayed(), "No-result message should be displayed.");
    }

    @Test(priority = 3)
    public void searchUsingEnterButton() {
        SearchPage search = new SearchPage(driver);

        search.searchUsingEnter("book");

        Assert.assertTrue(search.isProductListDisplayed(), "Products should be displayed when searching with ENTER.");
    }
}
