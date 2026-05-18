package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage {
    private Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    private String addToCartButton = "#add-to-cart-sauce-labs-backpack";
    private String shoppingCartLink = ".shopping_cart_link";
    private String cart_list = "#inventory_item_name";
    private String removeCart = "#remove-sauce-labs-backpack";
    private String continueShopping = "#continue-shopping";

    public void openCart() {
        page.locator(addToCartButton).click();
    }

    public void clickShoppingIcon() {
        page.locator(shoppingCartLink).click();
    }

    public Locator setRemoveCart() {
       return page.locator(removeCart);

    }
    public void clickContinueShopping(){
        page.locator(continueShopping).click();
    }
    public void checkCartList(String item){
        page.locator(cart_list);
    }


}


