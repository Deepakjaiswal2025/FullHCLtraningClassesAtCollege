package AutomationTestingHCL_Training;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day_2 {
   public static void main(String[] args) throws InterruptedException {
	  WebDriver driver = new ChromeDriver();
	  driver.get("https://in.search.yahoo.com/yhs/search?hspart=sz&hsimp=yhs-002&p=email&type=type80160-2184732695&param1=311990545");
	  
	  driver.manage().window().maximize();
	  WebElement gmail = driver.findElement(By.xpath("//a[@aria-label='Gmail']"));
	  gmail.click();
	  Thread.sleep(2000);
	  driver.navigate().to("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2Fu%2F0%2F%3Fhl%3Den&dsh=S1896663039%3A1767675664617573&emr=1&flowEntry=ServiceLogin&flowName=GlifWebSignIn&followup=https%3A%2F%2Fmail.google.com%2Fmail%2Fu%2F0%2F%3Fhl%3Den&hl=en&ifkv=Ac2yZaVwWCuc7EOVn-WpNptg8p3jZ5mxU6Og7A_ayuOEr81KiPmuW1Zb-Mln2OQnHzW1UoJXiwNzDQ&osid=1&service=mail");
	  
	  WebElement email = driver.findElement(By.xpath("//input[@id='identifierId']"));
	  WebElement next = driver.findElement(By.xpath("//button[@class='VfPpkd-LgbsSe VfPpkd-LgbsSe-OWXEXe-k8QpJ VfPpkd-LgbsSe-OWXEXe-dgl2Hf nCP5yc AjY5Oe DuMIQc LQeN7 BqKGqe Jskylb TrZEUc lw1w4b VfPpkd-ksKsZd-mWPk3d']//div[@class='VfPpkd-RLmnJb']"));
	  email.sendKeys("deepakjaiswal9770@gmail.com");
	  next.click();
	  Thread.sleep(2000);
	  
	  WebElement psd = driver.findElement(By.xpath("//input[@name='Passwd']"));
	  psd.sendKeys("deepakj@3210");
	  WebElement next2 = driver.findElement(By.xpath("//button[@class='VfPpkd-LgbsSe VfPpkd-LgbsSe-OWXEXe-k8QpJ VfPpkd-LgbsSe-OWXEXe-dgl2Hf nCP5yc AjY5Oe DuMIQc LQeN7 BqKGqe Jskylb TrZEUc lw1w4b VfPpkd-ksKsZd-mWPk3d']//div[@class='VfPpkd-RLmnJb']"));
	  next2.click();
	  Thread.sleep(1000);
	  WebElement conti = driver.findElement(By.xpath("//button[@class='VfPpkd-LgbsSe VfPpkd-LgbsSe-OWXEXe-k8QpJ VfPpkd-LgbsSe-OWXEXe-dgl2Hf nCP5yc AjY5Oe DuMIQc LQeN7 BqKGqe Jskylb TrZEUc lw1w4b VfPpkd-ksKsZd-mWPk3d']//div[@class='VfPpkd-RLmnJb']"));
	  Thread.sleep(5000);
	  driver.close();
	  
   }
}
