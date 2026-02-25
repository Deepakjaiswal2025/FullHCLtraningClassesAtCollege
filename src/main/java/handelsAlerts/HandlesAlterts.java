package handelsAlerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlesAlterts {

	 public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver(); 
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		/*//1) Normal alert with OK button
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@onclick='jsAlert()']"))).click();
		Thread.sleep(2000);
		Alert myalert = driver.switchTo().alert();
		System.out.println("Actual Alert message:"+ myalert.getText());
		myalert.accept();
		*/
		
		// 2) Confirmation Alert - OK & cancel
		/*wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@onclick='jsConfirm()']"))).click();
		Thread.sleep(2000);
		Alert myalert = driver.switchTo().alert();
		//System.out.println("Actual Alert message:"+ myalert.getText());
		//myalert.accept();// close alert using OK button
		myalert.dismiss();// close alert using cancel button
		*/
		
	 //	3)promt alert - input box
		
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Thread.sleep(3000);
		Alert myalert = driver.switchTo().alert();
		myalert.sendKeys("Only One BOSS here..... ");
		myalert.accept();
		
	}
}


// Assignment 
//mypage.rediff.com/login/dologin