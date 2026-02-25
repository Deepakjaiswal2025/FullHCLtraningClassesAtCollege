package extentioSprakReporting.test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import  extentioSprakReporting.pages.GooglePage;
import  extentioSprakReporting.reports.ExtentReportsManager;

public class LoginPageTest {
	

	   static  WebDriver driver;
	   static ExtentReports extent;
	   static ExtentTest test;
	   static GooglePage googlePage;

	    @BeforeClass
	    public void setup() {
	        extent = ExtentReportsManager.getReport();
	        test = extent.createTest("Google Page Test");

	        driver = new ChromeDriver();
	        googlePage = new GooglePage(driver);
	        test.info("Browser launched");
	    }

	    @Test
	    public void openGoogleTest() {
	        test.info("Opening Google website");
	        googlePage.openGoogle();

	        String title = googlePage.getTitle();
	        test.info("Page title is: " + title);

	        Assert.assertTrue(title.contains("Google"));
	        test.pass("Title validation passed");
	    }

	    @AfterClass
	    public void tearDown() {
	        driver.quit();
	        test.info("Browser closed");
	        extent.flush();
	    }
	

}
