package testNGlistners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporterManager implements ITestListener{
   // classes of extent reports and pupose
	
	public ExtentSparkReporter sparkRepoter;// UI of repots
	public ExtentReports extent; // populate common inof on the repots
	public ExtentTest test; // craete and store test case entries in the report and updates status of the test report 
	
	public void onStart(ITestContext context) {
		
		sparkRepoter = new ExtentSparkReporter(System.getProperty("user.dir")+ "/reports/myReport.html"); //specifi the path of generate reports
		sparkRepoter.config().setDocumentTitle("Automation Report");// title of report
		sparkRepoter.config().setReportName("Functional testing"); //name of the remport
		sparkRepoter.config().setTheme(Theme.DARK);
		
		
		extent = new ExtentReports();
		extent.attachReporter(sparkRepoter);
		// comon detail accoding to your choice
		extent.setSystemInfo("Computer name", "localhost");
		extent.setSystemInfo("tester name", "Deepak");
		extent.setSystemInfo("Os", "window 11");
		extent.setSystemInfo("Browser Name", "chrome");
	
	
	}
	
	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getName());// create a new entery in the report
		test.log(Status.PASS, "Test case PASSED is: "+result.getName()); // update status p/f/s
	
	}
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getName());// create a new entery in the report
		test.log(Status.FAIL, "Test case FAILED is: "+result.getName()); // update status p/f/s
		test.log(Status.FAIL,"Test Case Failed cause is: "+result.getThrowable());
	
	}
	
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getName());// create a new entery in the report
		test.log(Status.SKIP, "Test case SPIKKED is: "+result.getName()); // update status p/f/s
	}
	
	public void onFinish(ITestContext context) {
		extent.flush();
	}
	
	
}
