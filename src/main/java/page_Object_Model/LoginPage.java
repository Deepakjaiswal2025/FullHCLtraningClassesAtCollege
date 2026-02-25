package page_Object_Model;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
     WebDriver driver;
     LoginPage(WebDriver driver){
    	this.driver= driver;
     }
     By uname = By.id("username");
     By pass = By.id("password");
     By login = By.id("loginBtn");
     
    
     
     public void username() {
    	// driver.findElement(uname).clear();
    	 driver.findElement(uname).sendKeys("admin");
     }
     public void password() {
    	// driver.findElement(pass).clear();
    	 driver.findElement(pass).sendKeys("admin@123");
     }
     public void loginBtn() {
    	 //driver.findElement(login).clear();
    	 driver.findElement(login).click();
     }
     
	
}
