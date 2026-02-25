package AutomationTestingHCL_Training;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day_8 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("http://127.0.0.1:3000/HTML Tutorial/College/action.html?serverWindowId=a84af098-a68e-4a35-8347-e236bb8ebccb");
		driver.manage().window().maximize();
		System.out.println("Title of this page: "+ driver.getTitle());
		System.out.println("URL of this page: "+ driver.getCurrentUrl());
		System.out.println("Source of this page: "+ driver.getPageSource());
		Thread.sleep(2000);
		WebElement we = driver.findElement(By.id("b1"));
		WebElement we1 = driver.findElement(By.id("b2"));
		Actions a = new Actions(driver);
	
		a.click(we);
		a.moveToElement(we1);
		Thread.sleep(2000);
		a.click(we1);
		a.perform();
	}

}
