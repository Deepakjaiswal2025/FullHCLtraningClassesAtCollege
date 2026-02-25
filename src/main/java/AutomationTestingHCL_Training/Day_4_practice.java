package AutomationTestingHCL_Training;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Day_4_practice {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://demoqa.com/automation-practice-form");
		
		System.out.println("Titel of this page: "+ driver.getTitle());
		System.out.println("Url of this page: "+ driver.getCurrentUrl());
		
		driver.navigate().to("https://demoqa.com/alerts");
		driver.findElement(By.xpath("//button[@id='alertButton']")).click();
		
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		System.out.println("alert text :"+alert.getText());
		alert.accept();
		
		
		
		
		
		
		driver.close();
	}

}
