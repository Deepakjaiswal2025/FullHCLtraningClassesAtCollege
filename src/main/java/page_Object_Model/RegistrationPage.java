package page_Object_Model;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {
	

	
	    WebDriver driver;

	    // Locators
	    By firstName = By.id("name");
	    By middleName = By.id("middelName");
	    By lastName = By.id("lastName");
	    By email = By.id("email");
	    By password = By.id("password");
	    By mobile = By.id("number");

	    By male = By.xpath("//input[@value='Male']");
	    By course = By.id("course");
	    By branch = By.id("branch");
	    By semester = By.id("semester");
	    By job = By.id("job");
	    By technology = By.id("technology");
	    By loginBtn = By.id("loginBtn");

	    // Constructor
	    public RegistrationPage(WebDriver driver) {
	        this.driver = driver;   // ⭐ VERY IMPORTANT
	    }

	    // Actions
	    public void setFirstName(String fname) {
	        driver.findElement(firstName).sendKeys(fname);
	    }

	    public void setMiddleName(String mname) {
	        driver.findElement(middleName).sendKeys(mname);
	    }

	    public void setLastName(String lname) {
	        driver.findElement(lastName).sendKeys(lname);
	    }

	    public void setEmail(String emailId) {
	        driver.findElement(email).sendKeys(emailId);
	    }

	    public void setPassword(String pwd) {
	        driver.findElement(password).sendKeys(pwd);
	    }

	    public void setMobile(String mob) {
	        driver.findElement(mobile).sendKeys(mob);
	    }

	    public void selectGender() {
	        driver.findElement(male).click();
	    }

	    public void setCourse(String courseName) {
	        driver.findElement(course).sendKeys(courseName);
	    }

	    public void setBranch(String branchName) {
	        driver.findElement(branch).sendKeys(branchName);
	    }

	    public void setSemester(String sem) {
	        driver.findElement(semester).sendKeys(sem);
	    }

	    public void setJob(String jobRole) {
	        driver.findElement(job).sendKeys(jobRole);
	    }

	    public void setTechnology(String tech) {
	        driver.findElement(technology).sendKeys(tech);
	    }

	    public void clickLogin() {
	        driver.findElement(loginBtn).click();
	    }
	


}
