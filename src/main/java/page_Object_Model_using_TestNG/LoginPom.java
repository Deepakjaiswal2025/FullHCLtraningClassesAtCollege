package page_Object_Model_using_TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPom {
	WebDriver driver;
	public LoginPom(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

@FindBy(id="email")
WebElement email;
@FindBy(id="password")
WebElement pwd;
@FindBy(xpath = "//button[@name='commit']")
WebElement loginBtn;

public void setEmail(String email1) {
	email.sendKeys(email1);
}
public void setPassword(String pwd1) {
	pwd.sendKeys(pwd1);
}

public void clickLogin_Btn() {
	loginBtn.click();
}


}
