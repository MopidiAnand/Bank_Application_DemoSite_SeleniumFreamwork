package base;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import utils.DriverFactory;
import utils.ExtentReportUtil;

public class BaseTest {
	public WebDriver driver;

    // ✅ START REPORT
    @BeforeSuite
    public void setupReport() {
        ExtentReportUtil.initReport();
    }

    // ✅ LAUNCH BROWSER (ONE TIME)
    @BeforeClass
    public void setup() {
        driver = DriverFactory.initDriver();
    }

    // ✅ CREATE TEST ENTRY FOR EACH @Test METHOD
    @BeforeMethod
    public void createTest(Method method) {
        ExtentReportUtil.createTest(method.getName());
    }

    // ✅ CLOSE BROWSER
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ✅ FLUSH REPORT
    @AfterSuite
    public void endReport() {
        ExtentReportUtil.flush();
    }
}