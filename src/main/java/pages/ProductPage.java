package pages;

import com.microsoft.playwright.Page;

import javax.swing.text.html.Option;

public class ProductPage {
    private Page page;
    public ProductPage(Page page){
        this.page = page;
    }
    private String productName=".inventory_details_name large_size";
    private String getProductItem ="#inventory_container";
    private String sortIcon = ".product_sort_container";

    public boolean isProductDisplayed(){
        return page.locator(getProductItem).first().isVisible();
    }
    public void viewProduct(){
        page.locator(productName).click();
    }
    public void clickSortIcon(){
        page.locator(sortIcon).click();
    }

    public void sortAToZ(){
        page.locator(sortIcon).selectOption("az");
    }

    public void sortZToA(){
        page.locator(sortIcon).selectOption("za");
    }

    public void sortLowToHigh(){
        page.locator(sortIcon).selectOption("lohi");
    }

    public void sortHighToLow(){
        page.locator(sortIcon).selectOption("hilo");
    }
    public void productMethod(){
        isProductDisplayed();
        viewProduct();
        clickSortIcon();
        sortAToZ();
        sortHighToLow();
        sortLowToHigh();
        sortZToA();
    }

}
