package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.ActionUtil;

public class LoginPage {
	WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By username = By.xpath("//input[@name='username']");
    By password = By.xpath("//input[@name='password']");
    By loginBtn = By.xpath("//input[@value='Log In']");

    // ✅ UPDATED LOGOUT LOCATOR
    By logout = By.xpath("//a[normalize-space()='Log Out']");

    public void login(String user, String pass) {

        // ✅ Ensure correct page
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        ActionUtil.type(driver, "Step 16", username, user);
        ActionUtil.type(driver, "Step 17", password, pass);
        ActionUtil.click(driver, "Step 18", loginBtn);
    }

    public void logout() {
        ActionUtil.click(driver, "Step 15", logout);
    }
}