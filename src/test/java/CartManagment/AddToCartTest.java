package CartManagment;

import base.BaseTest;
import com.microsoft.playwright.Locator;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.assertTrue;

public class AddToCartTest extends BaseTest {

    @Test
    public void AddToCartTest(){
        LoginPage loginPage = new LoginPage(page);
        CartPage cartPage = new CartPage(page);
        loginPage.loginMethod("standard_user", "secret_sauce");
        cartPage.openCart();
        cartPage.clickShoppingIcon();
        cartPage.checkCartList("Sauce Labs Backpack");
        Locator removeCartButton = cartPage.setRemoveCart();
        assertTrue(removeCartButton.isVisible());
        cartPage.clickContinueShopping();

    }
    @Test
    public void continueShoppingTest(){
        LoginPage loginPage = new LoginPage(page);
        CartPage cartPage = new CartPage(page);
        loginPage.loginMethod("standard_user", "secret_sauce");
        cartPage.openCart();
        cartPage.clickShoppingIcon();
        cartPage.clickContinueShopping();
        assertThat(page).hasURL("https://www.saucedemo.com/inventory.html");
    }
}
