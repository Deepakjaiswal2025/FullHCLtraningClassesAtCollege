package testingWithSelenium;
/*Test
 1) Lunch browser(chrome)
 2) Open URL https://demo.opencart.com
 3) Validate titel should be "demo website"
 4) close browser
  
  
  
 */
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class Day_1 extends Exception{
	public static void main(String[] args) {
		//lunch browser
	//	ChromeDriver driver = new ChromeDriver();
	//	WebDriver driver = new ChromeDriver();
		// site is open on edge brwoser
		WebDriver driver = new EdgeDriver();
		//2) Open URL https://demo.opencart.com
		driver.get("https://demo.webocreation.com/en-gb?route=common/home#google_vignette");
		driver.manage().window().maximize();
		
		 //3) Validate titel should be "Your Store"
		String act_title = driver.getTitle();
		System.out.println(act_title);
		if(act_title.equals("demo website")) {
			  System.out.println("Test passed");
		}
		else {
			System.out.println("Test failed ");
		}
		
		// 4 close broswer
		driver.close();
		//driver.quit();
	}
}
