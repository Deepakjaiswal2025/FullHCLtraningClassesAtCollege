package testingWithSelenium.Day_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocators {
	public static void main(String[] args) {
		
		// Lunch browser
	   WebDriver driver = new ChromeDriver();
	   driver.get("https://demo.nopcommerce.com/"); // open the browser
	   driver.manage().window().maximize(); // maximaize the browser window
	   System.out.println("title of page:"+driver.getTitle());
	   System.out.println("url of page:"+driver.getCurrentUrl());
	   
	  // tag id -> tag#id, tag is we can use without tag like #id.
	  // driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Sumsung");
	  // driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("sumsung");
	   
	   // tag class -> tag.classname
	   
	   driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("T-sirt");
	   
	   
	}

}
