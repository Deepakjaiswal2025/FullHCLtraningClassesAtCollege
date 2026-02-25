package page_Object_Model;
import java.time.Duration;

import org.testng.annotations.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
public class LoginTest {
	WebDriver driver;
	@BeforeClass
	void setup()  {
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    
	    System.out.println(driver.getTitle());
	    System.out.println(driver.getCurrentUrl());
	}
	@Test
	void testLogin() throws InterruptedException {
		LoginOrangeHRMpage lp = new LoginOrangeHRMpage(driver);
		lp.setUserName("0191CS221068");
		Thread.sleep(2000);
		lp.setPassword("10042002");
		lp.clickLogin();
	}
	
	@AfterClass
	void tearDown() {
		driver.quit();
	}
	
// public static void main(String[] args) {
//	WebDriver driver = new ChromeDriver();
//	driver.manage().window().maximize();
//	//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//    driver.get("https://onlinefeestechnocrats.in/LoginStudent.aspx?type=F");
//    System.out.println(driver.getTitle());
//    System.out.println(driver.getCurrentUrl());
//	LoginOrangeHRMpage lp = new LoginOrangeHRMpage(driver);
//	lp.setUserName("0191CS221068");
//	lp.setPassword("10042002");
//	lp.clickLogin();
//	driver.quit();
//}
//	
}
