package page_Object_Model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class EmployeeRegistrationForm {
	WebDriver driver;
	EmployeeRegistrationForm(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="firstName")
	WebElement fn;
	@FindBy(id="lastName")
	WebElement ln;
	@FindBy(id="email")
	WebElement email;
	@FindBy(id="password")
	WebElement pwd;
	@FindBy(id="confirmPassword")
	WebElement cpwd;
	@FindBy(id="mobile")
	WebElement mbn;
	@FindBy(id="dob")
	WebElement dob;
	@FindBy(id="gender")
	WebElement gender;
	@FindBy(id="address")
	WebElement add;
	@FindBy(id="state")
	WebElement state;
	@FindBy(id="city")
	WebElement city;
	@FindBy(id="pincode")
	WebElement pincod;
	@FindBy(id="department")
	WebElement dprt;
	@FindBy(id="qualification")
	WebElement qufication;
	
	@FindBy(id="registerBtn")
	WebElement register_btn;
	
	  // ===== Actions / Methods =====

    public void setFirstName(String firstname) {
        fn.sendKeys(firstname);
    }

    public void setLastName(String lastname) {
        ln.sendKeys(lastname);
    }

    public void setEmail(String emailId) {
        email.sendKeys(emailId);
    }

    public void setPassword(String password) {
        pwd.sendKeys(password);
    }

    public void setConfirmPassword(String confirmPassword) {
        cpwd.sendKeys(confirmPassword);
    }

    public void setMobile(String mobile) {
        mbn.sendKeys(mobile);
    }

    public void setDOB(String date) {
        dob.sendKeys(date);
    }

    public void selectGender(String value) {
        new Select(gender).selectByVisibleText(value);
    }

    public void setAddress(String address) {
        add.sendKeys(address);
    }

    public void setState(String st) {
        state.sendKeys(st);
    }

    public void setCity(String ct) {
        city.sendKeys(ct);
    }

    public void setPincode(String pin) {
        pincod.sendKeys(pin);
    }

    public void selectDepartment(String dept) {
        new Select(dprt).selectByVisibleText(dept);
    }

    public void setQualification(String qual) {
        qufication.sendKeys(qual);
    }

    public void clickRegister() {
        register_btn.click();
    }

	
	

}
