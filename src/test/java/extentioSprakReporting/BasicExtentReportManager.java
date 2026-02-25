package extentioSprakReporting;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
public class BasicExtentReportManager {
	
	ExtentSparkReporter  reporter;
	ExtentReports reports;
	ExtentTest test;
	
	@BeforeTest
	public void startReport() {
		reporter = new ExtentSparkReporter("target/htmlSpark.html");
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		
		// add environment details
		reports.setSystemInfo("Machin", "testPc1");
		reports.setSystemInfo("OS", "Window 11");
		reports.setSystemInfo("Brwoser", "chrome");
		reports.setSystemInfo("Team", "QA");
		reports.setSystemInfo("Tester", "Deepak");
		reports.setSystemInfo("Ram/ROM", "8GB/512GB");
		
		
		// Configuration to change look and feel 
		
		reporter.config().setDocumentTitle("Extent Reports Demo");
		reporter.config().setReportName("Automations Test Reposrt");
		reporter.config().setTheme(Theme.DARK);
		reporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
       
		
	}
	@Test
	 public void lunchBrowser() 
	 {	 // create test
		 test = reports.createTest("Lunch browser and open url");
		 Assert.assertTrue(true); // test passed

	 }
	
	@Test
	 public void verifyTitle() 
	 {	 // create test
		 test = reports.createTest("Verify title of url");
		 Assert.assertTrue(false); // test failde forcefully
		 
		 

	 }
	
	@Test
	 public void verifyLogo() 
	 {	 // create test
		 test = reports.createTest("Verify logo of url");
		 Assert.assertTrue(true); // test true forcefully
		 

	 }
	
	@Test
	 public void verifyEmail() 
	 {	 // create test
		 test = reports.createTest("Verifyemail");
		throw new SkipException("Skipping thisb test case with exceptions....");
		 

	 }
	@Test
	 public void veriUserName() 
	 {	 // create test
		 test = reports.createTest("Verify username");
		 Assert.assertTrue(true); // test pass 

	 }
	@AfterMethod
	public void getTestResult(ITestResult result) {
		
		if(result.getStatus()== ITestResult.FAILURE) {
			test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() +"Fail", ExtentColor.RED));
			test.fail(result.getThrowable());
		}
		else if(result.getStatus()== ITestResult.SUCCESS) {
			test.log(Status.PASS, MarkupHelper.createLabel(result.getName() +"Pass", ExtentColor.GREEN));
		}
		 
		else if(result.getStatus()== ITestResult.SKIP) {
			test.log(Status.SKIP, MarkupHelper.createLabel(result.getName() +"Fail", ExtentColor.YELLOW));
		}
		
	}
	
	// mandatory method for generate report
	/*
	 * Writes test information from the started reporters to their output view
	 * 
	 * ExtentSparkReporter: flush output to HTML file ExtentKlovReporter: inserts or
	 * updates info in MongoDB
	 */
	@AfterTest
	public void tearDown() {
		reports.flush();
	}

}
