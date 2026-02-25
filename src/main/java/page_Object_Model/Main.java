package page_Object_Model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1:5500/HTML%20Tutorial/College/login.html");
		LoginPage lp = new LoginPage(driver);
		lp.username();
		lp.password();
		lp.loginBtn();
		driver.close();
		

	}

}
