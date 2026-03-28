package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.ActionUtil;

public class RegisterPage {
	WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By firstName = By.name("customer.firstName");
    By lastName = By.name("customer.lastName");
    By street = By.name("customer.address.street");
    By city = By.name("customer.address.city");
    By state = By.name("customer.address.state");
    By zip = By.name("customer.address.zipCode");
    By phone = By.name("customer.phoneNumber");
    By ssn = By.name("customer.ssn");
    By username = By.name("customer.username");
    By password = By.name("customer.password");
    By confirmPassword = By.name("repeatedPassword");
    By registerBtn = By.xpath("//input[@value='Register']");

    // Actions
    public void registerUser(String user, String pass) {

        ActionUtil.type(driver, "Step 2", firstName, "John");
        ActionUtil.type(driver, "Step 3", lastName, "Doe");
        ActionUtil.type(driver, "Step 4", street, "Street");
        ActionUtil.type(driver, "Step 5", city, "City");
        ActionUtil.type(driver, "Step 6", state, "State");
        ActionUtil.type(driver, "Step 7", zip, "12345");
        ActionUtil.type(driver, "Step 8", phone, "9999999999");
        ActionUtil.type(driver, "Step 9", ssn, "123456");
        ActionUtil.type(driver, "Step 10", username, user);
        ActionUtil.type(driver, "Step 11", password, pass);
        ActionUtil.type(driver, "Step 12", confirmPassword, pass);

        ActionUtil.click(driver, "Step 13", registerBtn);
    }
}


