package authentication;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.LogoutPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LogoutTest extends BaseTest {

    @Test
    public void Logout(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.loginMethod("standard_user", "secret_sauce");

        LogoutPage logoutPage = new LogoutPage(page);
        logoutPage.logoutMethod();
        assertThat(page).hasURL("https://www.saucedemo.com/");
    }
}
