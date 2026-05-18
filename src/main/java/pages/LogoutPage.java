package pages;

import com.microsoft.playwright.Page;

public class LogoutPage {
    private Page Browserpage;

    public LogoutPage(Page page){
        this.Browserpage = page;
    }
    private String menuButton = "#react-burger-menu-btn";
    private String logoutLink = "#logout_sidebar_link";


    public void clickMenuButton(){
        Browserpage.click(menuButton);
    }
    public void clickLogoutLink(){
        Browserpage.click(logoutLink);
    }
    public void logoutMethod(){
        clickMenuButton();
        clickLogoutLink();

    }
}
