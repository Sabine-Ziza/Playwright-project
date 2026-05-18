package authentication;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.loginMethod("standard_user", "secret_sauce");

        assertThat(page).hasURL("https://www.saucedemo.com/inventory.html");

    }
    @Test
    public void invalidLogin(){
        LoginPage loginPage= new LoginPage(page);
        loginPage.loginMethod("sabine", "123456");
        String ActualMessage = loginPage.getErrorMessage();
        Assert.assertTrue(ActualMessage.contains(
                "Epic sadface"));
    }

}
