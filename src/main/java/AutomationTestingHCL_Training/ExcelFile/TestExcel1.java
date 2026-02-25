package AutomationTestingHCL_Training.ExcelFile;

import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class TestExcel1 {
	public static void main(String[] args) throws InvalidFormatException, IOException, InterruptedException {
		// lunch driver.
		WebDriver driver = new ChromeDriver();
		// maximize browser
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1:5500/HTML%20Tutorial/College/login.html");
		Thread.sleep(1000);
		OPCPackage pkg  = OPCPackage.open("C:\\Excel\\excel.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(pkg);
		Sheet sheet = workbook.getSheetAt(0); // this is give header row 
		
		DataFormatter formatter = new DataFormatter();
		
		for(int i=1; i<=sheet.getLastRowNum();i++) {
			// It is used here beacuse in excel sheet so many username , password after each row first open login page 
			//then feel data of next row... esse mujhe driver.navigate().back(); ka used nhi krna pdega 
			driver.get("http://127.0.0.1:5500/HTML%20Tutorial/College/login.html"); 
			Row row = sheet.getRow(i);
			String username = formatter.formatCellValue(row.getCell(0));
			String password = formatter.formatCellValue(row.getCell(1));
			
			 //  Clear and enter username
			driver.findElement(By.id("username")).clear();
			driver.findElement(By.id("username")).sendKeys(username);
			Thread.sleep(1000);
			
			// clear and enter username
			
		
			driver.findElement(By.id("password")).clear();
			driver.findElement(By.id("password")).sendKeys(password);
			driver.findElement(By.id("loginBtn")).click();
			Thread.sleep(2000);
			
//			// 🔁 VERY IMPORTANT: go back for next row
//	         driver.navigate().back();
//	         Thread.sleep(1000);
			

			
		}
		System.out.println("actual title of this page:"+driver.getTitle());
		System.out.println("url of this page: "+driver.getCurrentUrl());
		
		workbook.close();
		pkg.close();
		driver.quit();
		
		
		
		
		
		
		
	}

}
