package handelsAlerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



// Hnadle alert without using switchTo().alert by using explicit wait
public class HandelAlertUsingExpliciWait {

	public static void main(String[] args) throws InterruptedException {
	    
		WebDriver driver = new ChromeDriver(); 
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		
		
		
		//1) Normal alert with OK button
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@onclick='jsAlert()']"))).click();
		Thread.sleep(2000);
		//Alert myalert = driver.switchTo().alert();
		//System.out.println("Actual Alert message:"+ myalert.getText());
		//myalert.accept();
		
		Alert myalert = wait.until(ExpectedConditions.alertIsPresent());
		System.out.println("Actual Alert message:"+ myalert.getText());
		myalert.accept();

	}

}
