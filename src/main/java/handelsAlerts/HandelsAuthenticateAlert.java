package handelsAlerts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
  We can't perform Inspect on it]
  we can't perform switchingTo on it
  we cant alert
  
  ------Not hot to hnadle this type of popup..
  stpe1: Find Actual Url
  stpe2: http://username:password@____paste here url after http:// ________
  exmaple like:
  https://the-internet.herokuapp.com/basic_auth
  https://admin:admin@the-internet.herokuapp.com/basic_auth 
  now past it on browser...
*/
public class HandelsAuthenticateAlert {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		//driver.get("https://the-internet.herokuapp.com/basic_auth");
		
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
	}

}	
