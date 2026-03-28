package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class ActionUtil {
	 public static void click(WebDriver driver, String step, By locator) {
	        try {
	            WaitUtil.waitForClickable(driver, locator).click();
	            LoggerUtil.log(step, "Clicked element", true);
	        } catch (Exception e) {
	            LoggerUtil.log(step, "Unable to click", false);
	            ScreenshotUtil.capture(driver, step);
	            throw e;
	        }
	    }

	    public static void type(WebDriver driver, String step, By locator, String value) {
	        try {
	            WebElement el = WaitUtil.waitForElement(driver, locator);
	            el.clear();
	            el.sendKeys(value);
	            LoggerUtil.log(step, "Entered: " + value, true);
	        } catch (Exception e) {
	            LoggerUtil.log(step, "Typing failed", false);
	            ScreenshotUtil.capture(driver, step);
	            throw e;
	        }
	    }

	    // ✅ ADD THIS METHOD
	    public static void selectByIndex(WebDriver driver, String step, By locator, int index) {
	        try {
	            WebElement element = WaitUtil.waitForElement(driver, locator);
	            Select select = new Select(element);
	            select.selectByIndex(index);

	            LoggerUtil.log(step, "Selected dropdown index " + index, true);

	        } catch (Exception e) {
	            LoggerUtil.log(step, "Dropdown selection failed", false);
	            ScreenshotUtil.capture(driver, step);
	            throw e;
	        }
	    }
	}
