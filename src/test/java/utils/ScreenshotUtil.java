package utils;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtil {
	public static void capture(WebDriver driver, String step) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("screenshots/" + step + ".png");
            FileHandler.copy(src, dest);
        } catch (Exception e) {
            System.out.println("Screenshot failed");
        }
    }
}


