package AutomationTestingHCL_Training;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
public class FlipkartTest {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		System.out.println("Titel of main page: "+ driver.getTitle());
		System.out.println("url of main page: "+ driver.getCurrentUrl());
		
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("iphone 17 pro max 1tb");
		searchBox.submit(); // For enter after put the name on search box..
		
		
		String mainPage = driver.getWindowHandle();
		System.out.println(" Main page :"+ mainPage);
		
		driver.findElement(By.xpath("//div[normalize-space()='Apple iPhone 17 Pro Max (Silver, 1 TB)']")).click();
		
		Set<String> allPages = driver.getWindowHandles();
		for(String page: allPages) {
			if(!page.equals(mainPage)) {
				driver.switchTo().window(page); // noq driver control new tab..
				break;
			}
		}
		
//		System.out.println(driver.getCurrentUrl());
//        System.out.println(driver.getTitle());		
        
       List<WebElement> list=  driver.findElements(By.className("LS5qY1"));
       System.out.println(list.size());
       for(WebElement we : list) {
    	   System.out.println(we.getText());
       }
		
		
	}

}
