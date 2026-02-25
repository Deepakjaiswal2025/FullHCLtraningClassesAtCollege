package page_Object_Model;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2 { // using PageFactory Approach
	WebDriver driver; 
	
	// constructor
	LoginPage2(WebDriver driver){
		this.driver = driver;
	    PageFactory.initElements(driver, this); // MANADATORY
	 
	}
	
	// Locators
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement txt_username;
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement txt_password;
	
	@FindBy(xpath ="//button[normalize-space()='Login']")
	WebElement btn_login;
	
	// Actions
	
	public void setUserName(String user) {
		txt_username.sendKeys(user);
	}
	public void setPassword(String pwd) {
		txt_username.sendKeys(pwd);
	}
	public void clickLogin() {
		btn_login.click();
	}
	

}
