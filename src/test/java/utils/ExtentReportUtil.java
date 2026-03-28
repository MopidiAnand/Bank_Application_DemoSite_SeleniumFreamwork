package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportUtil {
	static ExtentReports extent;

    // ✅ ThreadLocal for parallel safe
    static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static void initReport() {
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/report.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
     // ✅ BASIC INFO
        extent.setSystemInfo("Tester", "Anand");
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("OS", System.getProperty("os.name"));

        // ✅ PROJECT DETAILS (NEW)
        extent.setSystemInfo("Project Name", "ParaBank Automation");
        extent.setSystemInfo("Sprint", "Sprint 1");
        extent.setSystemInfo("Module", "Banking - End to End Flow");
        extent.setSystemInfo("Build Version", "v1.0.0");

        // ✅ EXECUTION DETAILS
        extent.setSystemInfo("Execution Type", "Automation");
        extent.setSystemInfo("Framework", "Selenium + TestNG");
        extent.setSystemInfo("Execution Time", java.time.LocalDateTime.now().toString());
   
    }

    // ✅ THIS METHOD YOU MISSED OR WRONG
    public static void createTest(String testName) {
        ExtentTest extentTest = extent.createTest(testName);
        test.set(extentTest);
    }

    public static void logPass(String msg) {
        test.get().pass(msg);
    }

    public static void logFail(String msg) {
        test.get().fail(msg);
    }

    public static void flush() {
        extent.flush();
    }
}