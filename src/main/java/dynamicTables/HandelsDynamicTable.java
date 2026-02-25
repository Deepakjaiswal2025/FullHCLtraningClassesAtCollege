package dynamicTables;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class HandelsDynamicTable {
	/*
	 * Scenario (perform task on table)
	 * For Chrome process get value of CPU load. 
	 * Compare it with value in the yellow label.
	 */
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		
		driver.get("https://practice.expandtesting.com/dynamic-table#google_vignette");
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@class=\"table table-striped\"]/tbody/tr"));
		System.out.println("total number of row :"+ rows.size());
		for(int i=0;i<rows.size();i++) {
			
			//WebElement name = driver.findElement(By.xpath("//table[@class=\"table table-striped\"]/tbody/tr[" + i + "]/td[1]"));
			
			WebElement name = rows.get(i).findElement(By.xpath("./td[1]"));

			 System.out.println(name.getText());
			if(name.getText().equals("Chrome")) {
				
				String cpuLoad = driver.findElement(By.xpath("//td[normalize-space()='Chrome']/following-sibling::*[contains(text(), '%')]")).getText();
			     //System.out.println(cpuLoad);
				String actualCpuvalue =driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText(); 
				
				if(actualCpuvalue.contains(cpuLoad)) {
					System.out.println("actualCpuvalue: "+actualCpuvalue+" = "+ "cpuLoad: "+cpuLoad);
					System.out.println("CPU load of crome is  equal");
				}
				else {
					System.out.println("CPU load of crome is not eual");
				}
				
				
			     
			     
			     
			
			
			}
			
				
			
		}
		
	}

}
