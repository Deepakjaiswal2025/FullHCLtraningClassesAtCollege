package page_Object_Model_using_TestNG.FileInformation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class FileInfo {
	WebDriver driver;
	
	public FileInfo(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
		@FindBy(xpath="//input[@id='id']")
		WebElement id;
		@FindBy(xpath="//input[@id='fname']")
		WebElement fname;
		@FindBy(xpath="//input[@id='lname']")
		WebElement lname;
		@FindBy(xpath="//input[@id='email']")
		WebElement email;
		@FindBy(xpath="//input[@id='password']")
		WebElement pswd;
		@FindBy(xpath="//input[@id='dob']")
		WebElement dob;
		@FindBy(xpath="//input[@id='gender-male']")
		WebElement gender_male;
		@FindBy(xpath="//input[@id='gender-female']")
		WebElement gender_female;
		@FindBy(xpath="//input[@id='gender-other']")
		WebElement gender_oth;
		
		@FindBy(xpath="//input[@value='India']")
		WebElement countryIndia;
		@FindBy(xpath="//input[@id='country-other']")
		WebElement countryOther;
		
		@FindBy(xpath="//input[@id='loginBtn']")
		WebElement loginbtn;
		
			
			public void setId(String id1) {
				id.clear();
				id.sendKeys(id1);
			}
			public void setFname(String fn) {
				fname.clear();
				fname.sendKeys(fn);
			}
			public void setLname(String ln) {
				lname.clear();
				lname.sendKeys(ln);
			}
			public void setPassword(String ps) {
				pswd.clear();
				pswd.sendKeys(ps);
			}
			public void setEmail(String email1) {
				email.clear();
				email.sendKeys(email1);
			}
			
			public void setDob(String dob1) {
				dob.clear();
				dob.sendKeys(dob1);
			}
			public void selectGender(String gender1) {
			    if (gender1.equalsIgnoreCase("male")) {
			    	gender_male.click();
			    } else if (gender1.equalsIgnoreCase("female")) {
			        gender_female.click();
			    } else if (gender1.equalsIgnoreCase("other")) {
			    	gender_oth.click();
			    }
			}
			public void selectCountry(String country) {
			    if (country.equalsIgnoreCase("india")) {
			        countryIndia.click();
			    } else if (country.equalsIgnoreCase("other")) {
			        countryOther.click();
			    }
			}
			
			public void click_LoginBtn() {
				loginbtn.click();
			} 

}
