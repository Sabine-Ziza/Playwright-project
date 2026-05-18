package checkout;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;


public class CheckoutTest extends BaseTest {
    @Test
    public void testCheckoutPage(){
        CheckoutPage checkoutPage = new CheckoutPage(page);

        LoginPage loginPage = new LoginPage(page);
        loginPage.loginMethod("standard_user", "secret_sauce");

        CartPage cartPage = new CartPage(page);
        cartPage.openCart();
        cartPage.clickShoppingIcon();
        checkoutPage.checkoutMethod("Mutesi", "kelly", "12345");
        Assert.assertEquals(page.url(), "https://www.saucedemo.com/checkout-complete.html");
        String msg = checkoutPage.getOrderMessage();
        Assert.assertTrue(msg.contains("Thank you for your order!"));
        System.out.println(page.url());

    }
}
