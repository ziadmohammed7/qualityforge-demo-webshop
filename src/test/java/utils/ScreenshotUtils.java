package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    public static String takeScreenshot(WebDriver driver, String testName) {
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            return "";
        }

        String safeTestName = testName.replaceAll("[^A-Za-z0-9._-]", "_");
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        Path screenshotDirectory = Path.of("target", "screenshots");
        Path destination = screenshotDirectory.resolve(safeTestName + "-" + timeStamp + ".png");

        try {
            Files.createDirectories(screenshotDirectory);
            File source = screenshotDriver.getScreenshotAs(OutputType.FILE);
            Files.copy(source.toPath(), destination);
            return destination.toString();
        } catch (IOException | RuntimeException exception) {
            return "";
        }
    }
}
