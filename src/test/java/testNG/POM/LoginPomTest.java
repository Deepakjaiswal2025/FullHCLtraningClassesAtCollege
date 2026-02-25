package testNG.POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import page_Object_Model_using_TestNG.LoginPom;

public class LoginPomTest {
	WebDriver driver;
	LoginPom pom;
	@BeforeTest
	void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://id.heroku.com/login");
		pom = new LoginPom(driver);
		
	}
	
	@Test
	void testValidLoginPom() throws InterruptedException {
		
		pom.setEmail("hello@123");
		Thread.sleep(2000);
		pom.setPassword("admin123");
		Thread.sleep(2000);
		pom.clickLogin_Btn();
		
	}
	@AfterTest
	void tearDown() {
		driver.close();
		driver.quit();
	}
	

}
