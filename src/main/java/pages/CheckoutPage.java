package pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {
    private Page page;
    public CheckoutPage(Page page){
        this.page = page;
    }
    private String checkoutBtn = "#checkout";
    private String firstNameInput="#first-name";
    private String lastNameInput = "#last-name";
    private String zipcodeInput="#postal-code";
    private String continueBtn = "#continue";
    private String finishBtn ="#finish";
    private String orderMessage =".complete-header";

    public void clickChetoutBtn(){
        page.locator(checkoutBtn).click();
    }
    public void enterFirstName(String firstName){
        page.fill(firstNameInput, firstName);
    }
    public void enterLastName(String lastName){
        page.fill(lastNameInput, lastName);
    }
    public void enterZipCode(String zipcode){
        page.fill(zipcodeInput, zipcode);
    }

    public void clickContinueBtn(){
        page.locator(continueBtn).click();
    }
    public void clickFinishCheckoutBtn(){
        page.locator(finishBtn).click();


    }
    public String getOrderMessage() {
        return page.locator(orderMessage).textContent();
    }

    public void checkoutMethod(String firstName, String lastName, String zipcode){
        clickChetoutBtn();
        enterFirstName(firstName);
        enterLastName(lastName);
        enterZipCode(zipcode);
        clickContinueBtn();
        clickFinishCheckoutBtn();
        getOrderMessage();

    }


}
