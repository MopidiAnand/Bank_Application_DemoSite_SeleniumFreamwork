package tests;


import org.testng.annotations.BeforeClass;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.AccountPage;
import pages.LoginPage;
import pages.RegisterPage;
import utils.LoggerUtil;


public class ParaBankTest extends BaseTest {
	String username;
    String password;

    RegisterPage register;
    LoginPage login;
    AccountPage account;

    @BeforeClass
    public void initPages() {

        username = "user" + System.currentTimeMillis();
        password = "Password123";

        register = new RegisterPage(driver);
        login = new LoginPage(driver);
        account = new AccountPage(driver);
    }

    // ✅ 1. REGISTER
    @Test(priority = 1)
    public void registerTest() {

        driver.get("https://parabank.parasoft.com/parabank/register.htm");

        LoggerUtil.log("Step 1", "Opened Registration Page", true);

        register.registerUser(username, password);

        LoggerUtil.log("Step 14", "Registration Successful", true);

        // ✅ VERY IMPORTANT (YOU MISSED THIS)
        login.logout();

    }

    // ✅ 2. LOGIN
    @Test(priority = 2, dependsOnMethods = "registerTest")
    public void loginTest() {

        driver.get("https://parabank.parasoft.com");

        login.login(username, password);

        LoggerUtil.log("Step 19", "Login Successful", true);
    }

    // ✅ 3. OPEN ACCOUNT
    @Test(priority = 3, dependsOnMethods = "loginTest")
    public void openAccountTest() {

        account.openNewAccount();
    }

    // ✅ 4. ACCOUNT OVERVIEW
    @Test(priority = 4, dependsOnMethods = "openAccountTest")
    public void accountOverviewTest() {

        account.accountOverview();
    }

    // ✅ 5. TRANSFER FUNDS
    @Test(priority = 5, dependsOnMethods = "accountOverviewTest")
    public void transferFundsTest() {

        account.transferFunds();
    }

    // ✅ 6. BILL PAY
    @Test(priority = 6, dependsOnMethods = "transferFundsTest")
    public void billPayTest() {

        account.billPay();
    }

    // ✅ 7. FIND TRANSACTION
    @Test(priority = 7, dependsOnMethods = "billPayTest")
    public void findTransactionTest() {

        account.findTransaction();
    }

    // ✅ 8. UPDATE CONTACT
    @Test(priority = 8, dependsOnMethods = "findTransactionTest")
    public void updateContactTest() {

        account.updateContact();
    }

    // ✅ 9. REQUEST LOAN
    @Test(priority = 9, dependsOnMethods = "updateContactTest")
    public void requestLoanTest() {

        account.requestLoan();
    }

    // ✅ 10. LOGOUT
    @Test(priority = 10, dependsOnMethods = "requestLoanTest")
    public void logoutTest() {

        login.logout();

        System.out.println("\n===== ALL TESTS PASSED ✅ =====");
    }
}

	