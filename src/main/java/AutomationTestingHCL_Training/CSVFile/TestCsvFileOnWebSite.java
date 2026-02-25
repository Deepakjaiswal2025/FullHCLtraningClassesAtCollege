package AutomationTestingHCL_Training.CSVFile;

import java.io.FileReader;
import java.io.IOException;


import java.io.BufferedReader;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCsvFileOnWebSite {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		// path of csv file 
		String pathOfCsvFile = "C:\\subline\\emailpswd.csv";
		// acutal url where we are perfom testing on it
		String url = "https://id.heroku.com/login";
		
		BufferedReader br = new BufferedReader(new FileReader(pathOfCsvFile)); // FileNotFoundException
		String line;
		
		br.readLine();
		while((line = br.readLine())!=null) {
			driver.get(url);
			String[] data = line.split(",");
			
			String email = data[0];
			String password = data[1];
			driver.findElement(By.id("email")).clear();
			driver.findElement(By.id("email")).sendKeys(email);
			
			driver.findElement(By.id("password")).clear();
			driver.findElement(By.id("password")).sendKeys(password);
			
		    Thread.sleep(2000);
		    
		    driver.findElement(By.xpath("//button[@name='commit']")).click();
		    
		
		}
		System.out.println("Acutal url:"+ driver.getCurrentUrl());
		System.out.println("acutal title of this page:"+driver.getTitle());
		br.close();
		driver.quit();
		
		
		
		
		
		
	}

}
