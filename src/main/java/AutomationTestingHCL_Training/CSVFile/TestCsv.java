package AutomationTestingHCL_Training.CSVFile;

import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.lang.Exception;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/// Using csv file
public class TestCsv {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		System.out.println("actual titel: "+driver.getTitle());
		System.out.println("actual url: "+driver.getCurrentUrl());
//		InputStream is = TestCsv.class.getClassLoader().getResourceAsStream("TestData/loginData.csv");
//		if (is == null) {
//            System.out.println("CSV file not found!");
//            return;
//        }
//      BufferedReader br = new BufferedReader(new InputStreamReader(is));		
		
//		String csvFile = "E:\\notes\\selenium\\userpass.csv";
//		BufferedReader br = new BufferedReader(new FileReader(csvFile));
		String csvFile = "src/test/resources/TestData/loginData.csv";

		BufferedReader br = new BufferedReader(new FileReader(csvFile));
		
		String line;
		
		 br.readLine(); // skip header row
		
		 while((line = br.readLine())!=null) {
			 
			 driver.get("http://127.0.0.1:5500/HTML%20Tutorial/College/login.html");

			 String[] data = line.split(",");
			 
			 String username = data[0];
			 String password = data[1];
			 
			 driver.findElement(By.id("username")).clear();
			 driver.findElement(By.id("username")).sendKeys(username);
			 
			 driver.findElement(By.id("password")).clear();
			 driver.findElement(By.id("password")).sendKeys(password);
			 
			 driver.findElement(By.id("loginBtn")).click();
			 
			 Thread.sleep(2000);
			
			
			 
			 
		 }
		br.close();
		driver.quit();
	}

}
