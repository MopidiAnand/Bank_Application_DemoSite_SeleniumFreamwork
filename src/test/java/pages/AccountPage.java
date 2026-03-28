package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.ActionUtil;

public class AccountPage {
	 WebDriver driver;

	    public AccountPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Locators
	    By openAccount = By.linkText("Open New Account");
	    By accountType = By.id("type");
	    By openBtn = By.xpath("//input[@value='Open New Account']");
	    By accountsOverview = By.linkText("Accounts Overview");
	    By accountTable = By.xpath("//table[@id='accountTable']//a");

	    By transferFunds = By.linkText("Transfer Funds");
	    By amount = By.id("amount");
	    By transferBtn = By.xpath("//input[@value='Transfer']");

	    By billPay = By.linkText("Bill Pay");
	    By sendPayment = By.xpath("//input[@value='Send Payment']");

	    By findTransactions = By.linkText("Find Transactions");
	    By findBtn = By.id("findById");

	    By updateContact = By.linkText("Update Contact Info");

	    By requestLoan = By.linkText("Request Loan");
	    By loanAmount = By.id("amount");
	    By downPayment = By.id("downPayment");
	    By loanBtn = By.xpath("//input[@value='Apply Now']");

	    // Actions

	    public void openNewAccount() {
	        ActionUtil.click(driver, "Step 20", openAccount);
	        ActionUtil.selectByIndex(driver, "Step 21", accountType, 1);
	        ActionUtil.click(driver, "Step 22", openBtn);
	    }

	    public void accountOverview() {
	        ActionUtil.click(driver, "Step 23", accountsOverview);
	        ActionUtil.click(driver, "Step 24", accountTable);
	    }

	    public void transferFunds() {
	        ActionUtil.click(driver, "Step 28", transferFunds);
	        ActionUtil.type(driver, "Step 29", amount, "100");
	        ActionUtil.click(driver, "Step 31", transferBtn);
	    }

	    public void billPay() {
	        ActionUtil.click(driver, "Step 32", billPay);
	        ActionUtil.type(driver, "Step 33", By.name("payee.name"), "Test User");
	        ActionUtil.type(driver, "Step 34", By.name("payee.address.street"), "Street");
	        ActionUtil.type(driver, "Step 35", By.name("payee.address.city"), "City");
	        ActionUtil.type(driver, "Step 36", By.name("payee.address.state"), "State");
	        ActionUtil.type(driver, "Step 37", By.name("payee.address.zipCode"), "12345");
	        ActionUtil.type(driver, "Step 38", By.name("payee.phoneNumber"), "9999999999");
	        ActionUtil.type(driver, "Step 39", By.name("payee.accountNumber"), "123456");
	        ActionUtil.type(driver, "Step 40", By.name("verifyAccount"), "123456");
	        ActionUtil.type(driver, "Step 41", By.name("amount"), "50");
	        ActionUtil.click(driver, "Step 42", sendPayment);
	    }

	    public void findTransaction() {
	        ActionUtil.click(driver, "Step 43", findTransactions);
	        ActionUtil.type(driver, "Step 45", By.id("transactionId"), "1");
	        ActionUtil.click(driver, "Step 46", findBtn);
	    }

	    public void updateContact() {
	        ActionUtil.click(driver, "Step 47", updateContact);
	    }

	    public void requestLoan() {
	        ActionUtil.click(driver, "Step 48", requestLoan);
	        ActionUtil.type(driver, "Step 49", loanAmount, "500");
	        ActionUtil.type(driver, "Step 50", downPayment, "100");
	        ActionUtil.selectByIndex(driver, "Step 51", By.id("fromAccountId"), 0);
	        ActionUtil.click(driver, "Step 52", loanBtn);
	    }
	}

