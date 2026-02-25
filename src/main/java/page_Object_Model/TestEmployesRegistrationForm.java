package page_Object_Model;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import page_Object_Model.EmployesRegistrationForm;
import page_Object_Model.DataFromeExcel;

import org.openqa.selenium.WebDriver;

public class TestEmployesRegistrationForm {
	WebDriver driver;
	EmployesRegistrationForm  employee;
	//String excelUrl = "C:\\Excel\\employeedetail.xlsx";
	//String pageUrl ="http://127.0.0.1:5500/HTML%20Tutorial/College/Registraion_Page/index.html";
	
	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://127.0.0.1:5500/HTML%20Tutorial/College/Registraion_Page/index.html");
		driver.manage().window().maximize();
		employee = new EmployesRegistrationForm(driver);
		DataFromeExcel.loadExcel("C:\\Excel\\employeedetail.xlsx", "Sheet1");		
		
	}
	
	@Test
	void employeeRegisterTest() throws InterruptedException {
		int rows  = DataFromeExcel.getRowCount();
		for(int i = 1; i<=rows; i++) {
			employee.setFirstName(DataFromeExcel.getCellData(i, 0));
			employee.setLastName(DataFromeExcel.getCellData(i, 1));
			employee.setEmail(DataFromeExcel.getCellData(i, 2));
			employee.setPassword(DataFromeExcel.getCellData(i, 3));
			employee.setConfirmPassword(DataFromeExcel.getCellData(i, 4));
			employee.setMobile(DataFromeExcel.getCellData(i, 5));
			//employee.setDOB(DataFromeExcel.getCellData(i, 6));
			employee.selectGender(DataFromeExcel.getCellData(i, 7));
			employee.setAddress(DataFromeExcel.getCellData(i, 8));
			employee.setCity(DataFromeExcel.getCellData(i, 9));
			employee.setState(DataFromeExcel.getCellData(i, 10));
			employee.setPincode(DataFromeExcel.getCellData(i, 11));
			employee.selectDepartment(DataFromeExcel.getCellData(i, 12));
			employee.setQualification(DataFromeExcel.getCellData(i, 13));
			employee.setExpreince(DataFromeExcel.getCellData(i, 14));
			employee.clickRegister();
			Thread.sleep(2000);
			driver.get("http://127.0.0.1:5500/HTML%20Tutorial/College/Registraion_Page/index.html");
			
		}
	}
	
	@AfterClass
	void tearDown() {
		driver.quit();
	}
	

}
