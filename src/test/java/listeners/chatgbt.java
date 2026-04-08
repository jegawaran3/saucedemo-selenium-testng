package listeners;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(org.testng.ITestContext context) {

        // Create reports folder if not exists
        new File("reports").mkdirs();

        // Timestamp for unique report name
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String reportPath = "reports/ExtentReport_" + timestamp + ".html";

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setReportName("SauceDemo Test Report");
        spark.config().setDocumentTitle("Automation Results");

        extent = new ExtentReports();
        extent.attachReporter(spark);

        // System Info
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("Tester", "Your Name");
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test Passed ✅");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.get().fail(result.getThrowable());

        // Screenshot capture (optional utility method required)
        try {
            String path = ScreenshotUtil.capture(result.getMethod().getMethodName());
            test.get().addScreenCaptureFromPath(path);
        } catch (Exception e) {
            test.get().warning("Screenshot capture failed: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("Test Skipped ⚠️");
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
    }

    // ✅ Getter to use in test classes for logging
    public static ExtentTest getTest() {
        return test.get();
    }
}