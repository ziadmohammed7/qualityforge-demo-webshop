package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class ExtentManager {

    private static ExtentReports extent;

    private ExtentManager() {
    }

    public static synchronized ExtentReports getExtent() {
        if (extent == null) {
            extent = createInstance();
        }
        return extent;
    }

    private static ExtentReports createInstance() {
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        Path reportDirectory = Path.of("target", "extent-reports");
        Path reportPath = reportDirectory.resolve("extent-report-" + timeStamp + ".html");

        try {
            Files.createDirectories(reportDirectory);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to create ExtentReports directory", exception);
        }

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath.toString());
        spark.config().setDocumentTitle("QualityForge Demo Web Shop Report");
        spark.config().setReportName("UI Automation Regression");
        spark.config().setTheme(Theme.STANDARD);
        spark.config().setTimeStampFormat("MMM dd, yyyy hh:mm:ss a");
        attachCustomCssIfExists(spark);

        ExtentReports extentReports = new ExtentReports();
        extentReports.attachReporter(spark);
        extentReports.setSystemInfo("Project", "QualityForge Demo Web Shop");
        extentReports.setSystemInfo("Tester", "QA Engineer");
        extentReports.setSystemInfo("Browser", ConfigReader.get("browser", "chrome"));
        extentReports.setSystemInfo("Headless", ConfigReader.get("headless", "false"));
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        extentReports.setSystemInfo("Report Path", reportPath.toString());
        return extentReports;
    }

    private static void attachCustomCssIfExists(ExtentSparkReporter spark) {
        Path cssPath = Path.of("src", "test", "resources", "extent-custom.css");
        if (Files.exists(cssPath)) {
            try {
                spark.config().setCss(Files.readString(cssPath));
            } catch (IOException ignored) {
                // Default Extent styling is acceptable if custom CSS cannot be read.
            }
        }
    }
}
