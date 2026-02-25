package page_Object_Model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class EmployesRegistrationForm {
	WebDriver driver;
	 EmployesRegistrationForm(WebDriver driver){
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
	WebElement qualification;
	@FindBy(id="experience")
	WebElement expreince;
	
	@FindBy(id="registerBtn")
	WebElement register_btn;
	
	  // ===== Actions / Methods =====

    public void setFirstName(String firstname) {
    	fn.clear();
        fn.sendKeys(firstname);
    }

    public void setLastName(String lastname) {
    	ln.clear();
        ln.sendKeys(lastname);
    }

    public void setEmail(String emailId) {
    	email.clear();
        email.sendKeys(emailId);
    }

    public void setPassword(String password) {
    	pwd.clear();
        pwd.sendKeys(password);
    }

    public void setConfirmPassword(String confirmPassword) {
    	cpwd.clear();
        cpwd.sendKeys(confirmPassword);
    }

    public void setMobile(String mobile) {
    	mbn.clear();
        mbn.sendKeys(mobile);
    }

    public void setDOB(String date) {
        dob.clear();
        dob.sendKeys(date);
    }

    public void selectGender(String value) {
    	gender.clear();
        new Select(gender).selectByVisibleText(value);
    }

    public void setAddress(String address) {
    	add.clear();
        add.sendKeys(address);
    }

    public void setState(String st) {
    	state.clear();
        state.sendKeys(st);
    }

    public void setCity(String ct) {
    	city.clear();
        city.sendKeys(ct);
    }

    public void setPincode(String pin) {
    	pincod.clear();
        pincod.sendKeys(pin);
    }

    public void selectDepartment(String dept) {
    	dprt.clear();
        new Select(dprt).selectByVisibleText(dept);
    }

    public void setQualification(String qual) {
    	qualification.clear();
    	qualification.sendKeys(qual);
    }
    public void setExpreince(String exp) {
    	expreince.clear();
    	expreince.sendKeys(exp);
    }
    

    public void clickRegister() {
    	register_btn.clear();
        register_btn.click();
    }


}
