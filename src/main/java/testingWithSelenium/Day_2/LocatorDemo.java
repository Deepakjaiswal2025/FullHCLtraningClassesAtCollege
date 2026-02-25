package testingWithSelenium.Day_2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.Collection;
//import java.util.Set;
import java.util.Set;


/*
Locators
--------
id 
name 
LinkText
partialLinkText
Tag name & Class name
---> These two locators are used for locate and find group of elemenst of webPage.
Whenever we finds gruop of elements of webpages then we should use
List<WebElemenet> links = driver.findElements(By.className("") or WebElement links = By.tagName()); not use driver.findElement(By.className("")); 
-----------------------           -----------------

*/

public class LocatorDemo {
    public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		//driver.navigate().to("https://demo.opencart.com/");
		
		
	    WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    System.out.println("actual title of page: "+driver.getTitle());
	    System.out.println("Actual url of this page: "+driver.getCurrentUrl());

	    
	    // name
	    
	    driver.findElement(By.name("q")).sendKeys("Macbook");
	    // id
	    
	    
	    // linkText().clic();
	    
	    // partialLinkText();
	    
	    
	    
	}
}
