package AutomationTestingHCL_Training;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Day_1 {
    public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://technocratsgroup.edu.in");
		
		  try { Thread.sleep(2000); }catch(InterruptedException e) {
		  System.out.println(e.getMessage()); }
		 
		
		// better used rathen Thread.sleep()
		// 3. Explicit Wait object
        WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        
        
		driver.manage().window().maximize();
		try {
			Thread.sleep(2000);
			}catch(InterruptedException e) {
				System.out.println(e.getMessage());
			}
		//  driver.navigate().forward(); //annecessary useless 
		
		driver.navigate().to("https://technocratsgroup.edu.in/home-online.php");
		Thread.sleep(5000);
		
		driver.navigate().to("//div[@class='col-sm-12 col-md-10']//div[2]//div[1]//div[2]//div[1]//ul[1]//li[3]//a[1]");
		Thread.sleep(2000);
		WebElement acde = driver.findElement(By.xpath("//div[@class='col-sm-12 col-md-10']//div[2]//div[1]//div[2]//div[1]//ul[1]//li[3]//a[1]"));
		acde.click();
		//driver.navigate().forward();
		
		WebElement UserName = driver.findElement(By.xpath("//input[@placeholder='Enter user name']"));
	    WebElement psd = driver.findElement(By.xpath("//input[@placeholder='Enter password']"));
	    
		 Thread.sleep(2000);
		    
		 UserName.sendKeys("0191CS221068");
	     psd.sendKeys("10042002");
		 Thread.sleep(3000);
		    
	     WebElement login = driver.findElement(By.xpath("//input[@name='ogin']"));
	     login.click();
		
		
		
		String title = driver.getTitle();
		System.out.println("Title :"+ title);
		System.out.println("Current Url: "+driver.getCurrentUrl());
		System.out.println("get page sourch: "+driver.getPageSource());
		System.out.println("window handles: "+driver.getWindowHandle());
		
		try {
		Thread.sleep(2000);
		}catch(InterruptedException e) {
			System.out.println(e.getMessage());
		}
		Thread.sleep(5000);
		
		
		driver.close();
		
	}
}
