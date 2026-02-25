package page_Object_Model;
import java.time.Duration;
import org.testng.Assert;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
public class Logintest2 {
      WebDriver driver;
      
      @BeforeClass
      void setup() {
    	  driver = new ChromeDriver();
    	  driver.manage().window().maximize();
    	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    	  System.out.println(driver.getTitle());
    	  
      }
      
      
      @Test
      void testLogin() {
    	  LoginPage2 lp = new LoginPage2(driver);
    	  lp.setUserName("admin");
    	  lp.setPassword("admin123");
    	  lp.clickLogin();
      }
     
      // Assertion
     // Assert.assertEquals(driver.getTitle(), "OrangeHRM");

      
      @AfterClass
      void tearDown() {
    	  driver.quit();
      }
      
     // http://127.0.0.1:5500/HTML%20Tutorial/Register_page/index.html
}
