package AutomationTestingHCL_Training.ExcelFile;


import java.io.IOException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextExcel {  // Using Excel sheet

	public static void main(String[] args) throws InvalidFormatException, IOException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		OPCPackage pkg = OPCPackage.open("C:\\Excel\\userpass.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(pkg);
		Sheet sheet = workbook.getSheetAt(0);
		
		for(int i = 1; i<=sheet.getLastRowNum();i++) {
			
			driver.get("http://127.0.0.1:5500/HTML%20Tutorial/College/login.html");
			Row row = sheet.getRow(i);
			String username = row.getCell(0).getStringCellValue();
			String password = row.getCell(1).getStringCellValue();
			driver.findElement(By.id("username")).clear();
			driver.findElement(By.id("username")).sendKeys(username);
			Thread.sleep(1000);

			driver.findElement(By.id("password")).clear();
			driver.findElement(By.id("password")).sendKeys(password);

			driver.findElement(By.id("loginBtn")).click();
		
			String un = "admin";
			
			if(un.equals(username)) {
				System.out.println("Login successfuly for username: "+username);
			}
			else {
				System.out.println("Failed Login fro username: "+username);
			}
	
		
			
		}
		
		pkg.close();
		workbook.close();
		driver.quit();
		
	}

}
