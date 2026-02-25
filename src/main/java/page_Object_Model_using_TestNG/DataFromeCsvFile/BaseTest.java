package page_Object_Model_using_TestNG.DataFromeCsvFile;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.AfterClass;

public class BaseTest {
	protected WebDriver driver;
	LoginPage loginpage; 
	String csvUrl = "C:\\subline\\usernamepassword.csv";
	@BeforeClass
	public void setup() throws IOException {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("http://127.0.0.1:5500/HTML%20Tutorial/College/login.html");
		loginpage = new LoginPage(driver);
		
		
	}
	 // 🔥 CSV → DataProvider
//    @DataProvider(name = "loginData")
//    public Object[][] getLoginData() throws IOException {
//
//        List<Object[]> data = new ArrayList<>();
//        BufferedReader br = new BufferedReader(new FileReader(csvUrl));
//        String line;
//        boolean isHeader = true;
//
//        while ((line = br.readLine()) != null) {
//            if (isHeader) {
//                isHeader = false;
//                continue;
//            }
//
//            String[] values = line.split(",");
//            data.add(new Object[] { values[0], values[1] });
//        }
//
//        br.close();
//        return data.toArray(new Object[0][]);
//    }
	@DataProvider(name = "loginData")
	public Object[][] getLoginData() throws IOException {

	    List<Object[]> data = new ArrayList<>();
	    BufferedReader br = new BufferedReader(new FileReader(csvUrl));
	    String line;
	    boolean isHeader = true;

	    while ((line = br.readLine()) != null) {

	        // skip header
	        if (isHeader) {
	            isHeader = false;
	            continue;
	        }

	        // 🔥 skip blank lines
	        if (line.trim().isEmpty()) {
	            continue;
	        }

	        String[] values = line.split(",");

	        // 🔥 validate column count
	        if (values.length < 2) {
	            System.out.println("Invalid CSV row skipped: " + line);
	            continue;
	        }

	        data.add(new Object[] {
	            values[0].trim(),
	            values[1].trim()
	        });
	    }

	    br.close();
	    return data.toArray(new Object[0][]);
	}

	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	
	

}
