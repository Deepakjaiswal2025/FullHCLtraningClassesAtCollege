package page_Object_Model_using_TestNG.DataFromeCsvFile;


import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest{
	

	//LoginPage loginpage; 
	
	@Test(dataProvider = "loginData")
	public void testValidLoginPage(String username, String password) {
		
		loginpage.login(username, password);
		driver.navigate().refresh();
	    loginpage = new LoginPage(driver);
	}
	

}
