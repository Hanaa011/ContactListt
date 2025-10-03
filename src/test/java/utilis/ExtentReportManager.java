package utilis;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager {
    private static ExtentReports extentReports;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public static void initializeReport() {
        if (extentReports == null) {
            String timeStamp = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date());
            String reportPath = "test-output/ExtentReport-" + timeStamp + ".html";

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setDocumentTitle("Contact List Test Report");
            sparkReporter.config().setReportName("Automation Test Results");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);

            // System Information
            extentReports.setSystemInfo("Browser", ConfigReader.getProperty("browser", "chrome"));
            extentReports.setSystemInfo("Environment", ConfigReader.getProperty("environment", "test"));
            extentReports.setSystemInfo("Tester", System.getProperty("user.name", "Unknown"));
            extentReports.setSystemInfo("OS", System.getProperty("os.name"));
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        }
    }

    public static void createTest(String testName) {
        initializeReport();
        ExtentTest test = extentReports.createTest(testName);
        extentTest.set(test);
    }

    public static ExtentTest getTest() {
        return extentTest.get();
    }

    public static void log(Status status, String message) {
        if (getTest() != null) {
            getTest().log(status, message);
        }
    }

    public static void pass(String message) {
        log(Status.PASS, message);
    }

    public static void fail(String message) {
        log(Status.FAIL, message);
    }

    public static void info(String message) {
        log(Status.INFO, message);
    }

    public static void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
}