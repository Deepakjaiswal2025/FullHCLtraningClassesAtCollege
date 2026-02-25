package checkBoxes;

import java.awt.Checkbox;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class HandelsCheckBoxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		// 1) Select specific checkBox
		//driver.findElement(By.xpath("//input[@id='sunday']")).click();
		
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sunday']"))).click();
//		
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='thursday']"))).click();
		
		// 2) Select all checkBoxes
		List<WebElement>checkboxes = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//input[@class = 'form-check-input' and @type='checkbox']")));
		
//		for(int i =0; i<checkboxes.size(); i++) {
//			checkboxes.get(i).click();
//		}
		
		// By using enhance for loop
		
//		for(WebElement checkbox:checkboxes) {
//			checkbox.click();
//		}
//		
		 
		// 3) select last two or three boxes. How to check formula total checkboxes - (jitna tumchte ho chek krne jaise me last three check box)
		/// start index from = total check - three , exmaple 7 - 3 = 4 is start index last three check box like 4, 5, 6

		//		int last_three = checkboxes.size()-3;
//		for(int i = last_three; i<checkboxes.size(); i++) {
//   		    checkboxes.get(i).click();
//		}
		
//		 4) Select first three check boxes;
		for(int i=0;i<3;i++) {
			checkboxes.get(i);
		}
		
		// 5) unselecte checkboxes if they are selected
		
//		for(int i=0;i<3;i++) {
//			checkboxes.get(i);
//		}
//		
//	   Thread.sleep(3000);
//	   
//	   for(int i =0; i<checkboxes.size(); i++) {
//		   if(checkboxes.get(i).isSelected()) {
//			   checkboxes.get(i).click();
//			}
//		}
	   
		

	}

}

