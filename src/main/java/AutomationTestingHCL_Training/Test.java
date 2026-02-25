package AutomationTestingHCL_Training;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("frame.html");
		driver.switchTo().frame(0);
		driver.quit();
//		WebDriver driver1 = new ChromeDriver();
//		driver1.get("https://technocratsgroup.edu.in");
//		driver1.switchTo().frame(0);
//		driver1.quit();
		
	}

}
