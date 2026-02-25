package testNGlistners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {
	
	public void onStart(ITestContext context) { // always first execute even setup
		    System.out.println("test execution is   starting.....");
	     }
	
	 public void onTestStart(ITestResult result) {// before startting any test method this method tigger or run first and every time jitna test method chlega 
		 System.out.println("test started.....");
		  }
	 
	 public void onTestFailure(ITestResult result) {
		 System.out.println("test failed.....");
		  }
	 
	 public void onTestSkipped(ITestResult result) {
		 System.out.println("test Skipped.....");
		  }
	 
	 public void onTestSuccess(ITestResult result) {
		    System.out.println("test passed.....");
		  }
	 
	 public void onFinish(ITestContext context) {
		    System.out.println("test executions is completed.....");
		  }
}
