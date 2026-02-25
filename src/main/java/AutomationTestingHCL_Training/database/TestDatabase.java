package AutomationTestingHCL_Training.database;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.sql.Connection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestDatabase {
	public static void main(String[] args) throws SQLException, InterruptedException {
		
		 
		// step 1  launch Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String loginUrl = "http://127.0.0.1:5500/HTML%20Tutorial/College/login.html"; 
		
		
		// STEP 2: Create WebDriverWait (IMPORTANT)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));		
        
     // step 3 setup db
     //   ----------------
     	//String driver = "mysql.cj.jdbc.Driver"; not nned to write manually 
     //beacuse now mordern jbdc automtically loaded driver when we can pass the DriverManager.getConnection(url, usernam, password);
        
		
		String dUrl = "jdbc:mysql://localhost:3306/automate_testing";
		String dUser = "root";
		String dPassword = "Deepak@3210";
		
		Connection con = DriverManager.getConnection(dUrl,dUser, dPassword);
		Statement st = con.createStatement();
		String query = "Select username, password from User";
		ResultSet rs = st.executeQuery(query);
		
		while(rs.next()) {
			String username = rs.getString("username");
			String password = rs.getString("password");
			driver.get(loginUrl);
			
			//driver.findElement(By.id("username")).clear();
			  // WAIT + ENTER USERNAME
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")))
                .clear();
			driver.findElement(By.id("username")).sendKeys(username);
			//Thread.sleep(1000);
			
			//driver.findElement(By.id("password")).clear();
			
			  // WAIT + ENTER PASSWORD
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")))
                .clear();
			driver.findElement(By.id("password")).sendKeys(password);
			//Thread.sleep(1000);
			
			//driver.findElement(By.id("loginBtn")).click();
			 // WAIT + CLICK LOGIN BUTTON
            wait.until(ExpectedConditions.elementToBeClickable(By.id("loginBtn")))
                .click();
		//	Thread.sleep(2000);
			
			String user ="admin";
			if(user.equals(username)) {
				System.out.println("Login successfuly for username:"+username);
			}else {
				System.out.println("Login Fialed for username:"+username);
			}
			
		}
		con.close();
		st.close();
		rs.close();
		driver.close();
		
		
		
		
	}

}
