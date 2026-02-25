package page_Object_Model_using_TestNG.DataFromeCsvFile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	protected WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	


	   @FindBy(id = "username")
	    WebElement user;

	    @FindBy(id = "password")
	    WebElement pwd;

	    @FindBy(id = "loginBtn")
	    WebElement loginBtn;
	
	public void login(String name, String password) {
		
		
		user.clear();
		user.sendKeys(name);
		pwd.clear();
		pwd.sendKeys(password);
		loginBtn.click();
	}
	
	
	
}
