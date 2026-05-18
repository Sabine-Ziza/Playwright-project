package productBrowsing;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class ProductTest extends BaseTest {


    @Test
    public void getProductTest(){
        LoginPage loginPage = new LoginPage(page);
        ProductPage productPage = new ProductPage(page);
        loginPage.loginMethod("standard_user", "secret_sauce");
        Assert.assertTrue(productPage.isProductDisplayed(),"product page is not displayed");
    }
    @Test
    public void viewProductTest(){
        LoginPage loginPage = new LoginPage(page);
        ProductPage productPage = new ProductPage(page);
        loginPage.loginMethod("standard_user", "secret_sauce");
        productPage.productMethod();
        Assert.assertTrue(productPage.isProductDisplayed(),
                "Product details page is not displayed");


    }
    @Test
    public void sortOptionTest(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.loginMethod("standard_user", "secret_sauce");

        ProductPage productPage = new ProductPage(page);
        productPage.productMethod();


    }



}
