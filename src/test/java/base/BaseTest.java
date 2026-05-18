package base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
   protected Playwright playwright;
   protected Page page;
   protected Browser browser;

   @BeforeMethod
    public void setUp(){
     playwright = Playwright.create();
     browser = playwright.chromium().launch(
             new BrowserType.LaunchOptions().setHeadless(false));
     page = browser.newPage();
     page.navigate("https://www.saucedemo.com/");
       page.setDefaultTimeout(5000);
   }
   @AfterClass
    public void tearDown(){
       page.pause();
       browser.close();
       playwright.close();
   }

}
