package testNGlistners;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

// How to attach listerns class in our class M1-> to intrigate suite xml file
/// method 2 see below

//@Listeners(testNGlistners.MyListener.class)
public class OrangeHRM {
	WebDriver driver;
	
	@BeforeClass
	void setup() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    Thread.sleep(3000);
	}
	
	@Test(priority = 1)
	void testLogo() {
		boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	    Assert.assertEquals(status, true);
	
	}
	
	@Test(priority = 2)
	void testAppUrl() {
		Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/" );
	}
	
	@Test(priority = 3, dependsOnMethods = {"testAppUrl"})
	void testHomePageTitle() {
		Assert.assertEquals(driver.getTitle(), "OrangeHRM" );
	}
	
	@AfterClass
	void tearDown() {
		driver.quit();
	}
	
	
	

}
