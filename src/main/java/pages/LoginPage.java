package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private Page Browserpage;

     public LoginPage(Page page){
         this.Browserpage = page;
     }
     private String usernameInput= "#user-name";
     private String PasswordInput = "#password";
     private String loginButton = "#login-button";
     private String errorMessage = "h3[data-test='error']";

     public void enterUsername(String username){
         Browserpage.fill(usernameInput,username);

     }
     public void enterPassword(String password){
         Browserpage.fill(PasswordInput, password);
     }
     public void clickLogin(){
         Browserpage.click(loginButton);
     }
     public void loginMethod(String username, String password){
         enterUsername(username);
         enterPassword(password);
         clickLogin();
     }
     public String getErrorMessage(){
         return Browserpage.textContent(errorMessage);
     }

}
