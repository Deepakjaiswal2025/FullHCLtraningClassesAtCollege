package AutomationTestingHCL_Training.CSVFile;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class TestCSV2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1:3000/HTML Tutorial/College/login.html?serverWindowId=dcff9e78-78f7-4ae3-8650-ff543af5d376");
		String csvFile ="C:\\subline\\userpass.csv";

				
		
		BufferedReader br = new BufferedReader(new FileReader(csvFile));
		String line;
		boolean isFirstLine = true;
		 while((line = br.readLine())!=null) {
			 
				
			 if(isFirstLine) {
				 isFirstLine = false;
				 continue;
			 }
			 String[] data = line.split(",");
			 
			 String username = data[0];
			 String password = data[1];
			 
			 driver.findElement(By.id("username")).clear();
			 driver.findElement(By.id("username")).sendKeys(username);
			 
			 driver.findElement(By.id("password")).clear();
			 driver.findElement(By.id("password")).sendKeys(password);
			 
			 driver.findElement(By.id("loginBtn")).click();
			 
//			 String un = "aaaaa";
//			 if(un.equals(username)) {
//				 System.out.println("login successsul for: "+username);
//			 }
//			 else {
//				 System.out.println("Login failed for: "+ username);
//			 }
			 Thread.sleep(2000);
			// 🔁 VERY IMPORTANT: go back for next row
	         driver.navigate().back();
	         Thread.sleep(1000);
			
 
		 }
		 br.close();
		 driver.quit();

	}

}
