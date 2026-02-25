package AutomationTestingHCL_Training;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Day_4_AlertExample {

//	public static void main(String[] args) throws InterruptedException {
//		
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://in.search.yahoo.com/yhs/search?hspart=sz&hsimp=yhs-002&p=demo.automationtesting.in%2Falert.html&type=type80160-2184732695&param1=315194306");
//		
//		System.out.println("Title :"+ driver.getTitle());
//		driver.navigate().to("https://demo.automationtesting.in/Alerts.html");
//		driver.navigate().to("https://demo.automationtesting.in/Alerts.html");
//		driver.findElement(By.id("id attribute is not available for this element")).click();
////		driver.findElement(By.id(null));
////		driver.findElement(By.id(null));
////		driver.findElement(By.id(""));
//		//Thread.sleep(3000);
//		Alert alert = driver.switchTo().alert();
//		
//		Thread.sleep(3000);
//		driver.quit();
	
	  public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Open alert demo page
	        driver.get("https://demo.automationtesting.in/Alerts.html");

	        /* =========================
	           1️⃣ SIMPLE ALERT
	           ========================= */
	        driver.findElement(By.xpath("//button[@class='btn btn-danger']"))
	              .click();

	        Alert simpleAlert = wait.until(ExpectedConditions.alertIsPresent());
	        Thread.sleep(2000);
	        System.out.println("Simple Alert Text: " + simpleAlert.getText());
	        simpleAlert.accept(); // Click OK

	        /* =========================
	           2️⃣ CONFIRMATION ALERT
	           ========================= */
	        driver.findElement(By.linkText("Alert with OK & Cancel")).click();

	        driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();

	        Alert confirmAlert = wait.until(ExpectedConditions.alertIsPresent());
	        System.out.println("Confirmation Alert Text: " + confirmAlert.getText());
	        Thread.sleep(2000);
	         confirmAlert.dismiss(); // Click Cancel
	         confirmAlert.accept(); // Click OK (optional)

	        /* =========================
	           3️⃣ PROMPT ALERT
	           ========================= */
	        driver.findElement(By.linkText("Alert with Textbox")).click();

	        driver.findElement(By.xpath("//button[@class='btn btn-info']"))
	              .click();

	        Alert promptAlert = wait.until(ExpectedConditions.alertIsPresent());
	        System.out.println("Prompt Alert Text: " + promptAlert.getText());
	        promptAlert.sendKeys("Deepak boss");
	        promptAlert.accept(); // Click OK

	        // Close browser
	        driver.quit();
		
	}

}
