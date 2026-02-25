package AutomationTestingHCL_Training;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Day_3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		driver.get("https://technocratsgroup.edu.in/");
		
		System.out.println("Titel of this page :"+ driver.getTitle());
		System.out.println("Url of this page :"+ driver.getCurrentUrl());
		
		driver.navigate().to("https://technocratsgroup.edu.in/home-online.php");
		Thread.sleep(3000);
		
		
	    WebElement acd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='col-sm-12 col-md-10']//div[2]//div[1]//div[2]//div[1]//ul[1]//li[3]//a[1]")));
		acd.click();
		
	    
//	    WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter user name']")));
//		WebElement password =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter password']")));
//		username.sendKeys("0191CS221068");
//		password.sendKeys("10042002");
//		WebElement login = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Login']")));
		
		WebElement username = driver.findElement(By.xpath("//input[@placeholder='Enter user name']"));
		WebElement password = driver.findElement(By.xpath("//input[@placeholder='Enter password']"));
		
		username.sendKeys("0191CS221068");
		password.sendKeys("10042002");
		Thread.sleep(2000);
		WebElement login = driver.findElement(By.id("id attribute is not available for this element"));
		login.click();
		
		Thread.sleep(3000);
		driver.quit();
		
		
		
	}

}
