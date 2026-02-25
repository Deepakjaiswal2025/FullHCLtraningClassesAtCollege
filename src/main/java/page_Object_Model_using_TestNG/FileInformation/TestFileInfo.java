package page_Object_Model_using_TestNG.FileInformation;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestFileInfo {
	// Driver
  WebDriver driver;
  // Page class
  FileInfo fileInfo;
  
  @BeforeTest
  public void setup() {
	  
	  System.out.println("Starting of seesion..");
	  // lunch Browser
	  driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.manage().window().maximize();
	  driver.get("http://127.0.0.1:5500/pages/info.html");
	  
	  // Create object of page
	  fileInfo = new FileInfo(driver);
	  
	  
	  
    }
  
   @Test()
   public void testValidFileInfo() throws InterruptedException {
	   fileInfo.setId("101");
	   fileInfo.setFname("Ram");
	   fileInfo.setLname("Jaiswal");
	   fileInfo.setEmail("ram@123");
	   fileInfo.setPassword("ram123");
	   fileInfo.setDob("01-01-1900");
	   fileInfo.selectGender("Male");
	   fileInfo.selectCountry("India");
	   Thread.sleep(2000);
	   fileInfo.click_LoginBtn();
	 
	   
   }
   @AfterTest()
   public void tearDown() {
	   driver.quit();
	   System.out.println("End of session.");
   }
  
}
