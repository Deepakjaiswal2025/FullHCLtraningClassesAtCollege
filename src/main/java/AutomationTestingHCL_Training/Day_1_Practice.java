package AutomationTestingHCL_Training;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Day_1_Practice {

	public static void main(String[] args) throws InterruptedException {
		// lunch Browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://github.com");
		Thread.sleep(2000);
		driver.manage().window().fullscreen();
	
		
		System.out.println("Title of this page : "+ driver.getTitle());
		System.out.println("current URL of this page : "+ driver.getCurrentUrl());
		System.out.println("class of this page : "+ driver.getClass());
		
		
		Thread.sleep(2000);
		WebElement sign = driver.findElement(By.xpath("//a[@class='HeaderMenu-link HeaderMenu-link--sign-up HeaderMenu-button flex-shrink-0 d-flex d-lg-inline-flex no-underline border color-border-default rounded px-2 py-1']"));
		sign.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.navigate().to("https://github.com/session");
		Thread.sleep(2000);
		WebElement username = driver.findElement(By.xpath("//input[@id='login_field']"));
		Thread.sleep(1000);
		WebElement pssd = driver.findElement(By.xpath("//input[@id='password']"));
		username.sendKeys("deepakjaiswal9586@gmail.com");
		pssd.sendKeys("deepakjaiswal@2002");
		Thread.sleep(1000);
		
		WebElement signbtn = driver.findElement(By.xpath("//input[@name='commit']"));
		signbtn.click();
		
		Thread.sleep(5000);
		WebElement findRepositry = driver.findElement(By.xpath("//input[@id='dashboard-repos-filter-left']"));
		findRepositry.sendKeys("HCL_Training_Selenium_Automation_Testing_1");
		findRepositry.click();
		 driver.navigate().to("https://github.com/Deepakjaiswal2025/HCL_Trainig_Selenium_AutomatioTesting_1");
		 Thread.sleep(1000);
		 
		 WebElement src = driver.findElement(By.xpath("//aside[@aria-label='Account']//li[2]//div[1]//div[1]//a[1]"));
		 src.click();
		 Thread.sleep(2000);
		 
		 WebElement pckg = driver.findElement(By.xpath("//td[@class='react-directory-row-name-cell-large-screen']//a[@title='AutomationTestingHCL_Training'][normalize-space()='AutomationTestingHCL_Training']"));
		 pckg.click();
		 Thread.sleep(2000);
		 WebElement day1 = driver.findElement(By.xpath("//td[@class='react-directory-row-name-cell-large-screen']//a[@title='Day_1.java'][normalize-space()='Day_1.java']"));
		 day1.click();
		
		 Thread.sleep(5000);
		 driver.quit();
		
		
	}

}
