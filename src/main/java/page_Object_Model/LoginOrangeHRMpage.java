package page_Object_Model;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
public class LoginOrangeHRMpage {
	
	WebDriver driver;
	// Construtor
	LoginOrangeHRMpage(WebDriver driver){
		this.driver = driver;
	}
	// Locators
	
	  By txt_username_loc= By.xpath("//input[@placeholder='Username']"); By
	  txt_password_loc = By.xpath("//input[@placeholder='Password']"); By
	  btn_login_loc= By.xpath("//button[normalize-space()='Login']");
	 
	
//						
//	By txt_username_loc= By.xpath("//input[@id='Login1_UserName']");
//	By	txt_password_loc =By.xpath("//input[@id='Login1_Password']");
//	By btn_login_loc =  By.xpath("//input[@id='Login1_LoginButton']");

	
	// Action Methods
	
	public void setUserName(String user) {
		driver.findElement(txt_username_loc).sendKeys(user);
	}
	
	public void setPassword(String pass) {
		driver.findElement(txt_password_loc).sendKeys(pass);
	}
	
	public void clickLogin() {
		driver.findElement(btn_login_loc).clear();
	}

}
