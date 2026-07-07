package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchPage extends BasePage {

    private final By searchBox = By.id("small-searchterms");
    private final By searchButton = By.cssSelector("input.search-box-button");
    private final By productItems = By.cssSelector(".product-item");
    private final By noResultMessage = By.xpath("//*[contains(normalize-space(.), 'No products were found that matched your criteria')]");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public void search(String keyword) {
        type(searchBox, keyword);
        click(searchButton);
        wait.until(ExpectedConditions.urlContains("/search"));
    }

    public void searchUsingEnter(String keyword) {
        type(searchBox, keyword);
        visible(searchBox).sendKeys(Keys.ENTER);
        wait.until(ExpectedConditions.urlContains("/search"));
    }

    public boolean isProductListDisplayed() {
        return isVisible(productItems);
    }

    public boolean isNoResultsDisplayed() {
        return isVisible(noResultMessage);
    }
}
