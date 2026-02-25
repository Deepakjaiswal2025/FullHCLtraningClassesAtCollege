package page_Object_Model_using_TestNG.FileInformation;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestFileInfoFormDataExcel {
	// Driver
	  WebDriver driver;
	  // Page class
	  FileInfo fileInfo;
	  String excelPath = "C:\\Excel\\fileinfo.xlsx";
	  
	  @BeforeClass
	  public void setup() {
		  
		  System.out.println("Starting of seesion..");
		  // lunch Browser
		  driver = new ChromeDriver();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.manage().window().maximize();
		  driver.get("http://127.0.0.1:5500/pages/info.html");
		  
		  // Create object of page
		  fileInfo = new FileInfo(driver);

	      ExcelUtil.LoadExcel(excelPath, "Sheet1");
		  
		  
	    }
	  
	  @Test()
	  public void testValidFileInfo() throws InterruptedException {
		  for (int i = 1; i <= ExcelUtil.getRowCount(); i++) {

			    fileInfo.setId(ExcelUtil.getCellData(i, 0));
			    fileInfo.setFname(ExcelUtil.getCellData(i, 1));
			    fileInfo.setLname(ExcelUtil.getCellData(i, 2));
			    fileInfo.setEmail(ExcelUtil.getCellData(i, 3));
			    fileInfo.setPassword(ExcelUtil.getCellData(i, 4));
			    fileInfo.setDob(ExcelUtil.getCellData(i, 5));
			    fileInfo.selectGender(ExcelUtil.getCellData(i, 6));
			    fileInfo.selectCountry(ExcelUtil.getCellData(i, 7));
			    fileInfo.click_LoginBtn();
			    Thread.sleep(2000);
			    driver.navigate().refresh();
			}

	  }
	  
	  @AfterClass
	   public void tearDown() {
		  ExcelUtil.closeExcel();
		   driver.quit();
		   System.out.println("End of session.");
	   }
	  
	  
}
