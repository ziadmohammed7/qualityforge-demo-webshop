package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchPage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class VisualEvidenceTest extends BaseTest {

    private static final Path SCREENSHOT_DIRECTORY = Path.of("docs", "screenshots");

    @Test(groups = "visual")
    public void capturePublicDemoWebShopScreenshots() {
        capture("live-homepage.png");

        HomePage home = new HomePage(driver);
        home.openLoginPage();
        capture("login-page.png");

        navigateHome();
        SearchPage search = new SearchPage(driver);
        search.search("book");
        capture("search-results.png");

        navigateHome();
        home.openShoppingCart();
        capture("empty-cart-page.png");

        Assert.assertTrue(Files.exists(SCREENSHOT_DIRECTORY.resolve("live-homepage.png")),
                "Homepage visual evidence should be saved.");
    }

    private void capture(String fileName) {
        try {
            Files.createDirectories(SCREENSHOT_DIRECTORY);
            WebElement body = driver.findElement(By.tagName("body"));
            File source = body.getScreenshotAs(OutputType.FILE);
            Files.copy(source.toPath(), SCREENSHOT_DIRECTORY.resolve(fileName),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to save visual evidence screenshot: " + fileName, exception);
        }
    }
}
