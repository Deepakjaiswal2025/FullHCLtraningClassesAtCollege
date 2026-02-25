package extentioSprakReporting.reports;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
public class ExtentReportsManager {

	    private static ExtentReports extent;

	    public static ExtentReports getReport() {
	        if (extent == null) {
	            ExtentSparkReporter reporter =
	                    new ExtentSparkReporter("target/ExtentReport.html");

	            reporter.config().setReportName("Automation Test Report");
	            reporter.config().setDocumentTitle("Selenium Execution Report");

	            extent = new ExtentReports();
	            extent.attachReporter(reporter);
	            extent.setSystemInfo("Tester", "Deepak");
	            extent.setSystemInfo("Framework", "POM + Page Factory");
	        }
	        return extent;
	    }
	
	
}
