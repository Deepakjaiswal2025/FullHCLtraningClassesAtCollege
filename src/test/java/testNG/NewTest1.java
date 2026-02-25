package testNG;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;

public class NewTest1 {
  
	@BeforeMethod()
	public void beforeMethod() {
		System.out.println("--- starting a test method session heree----");
	}
	
	@Test
	public void testMethode() {
		System.out.println("--- starting a test method session heree----");
		String expected = "testNg";
		String actual = "testNg";
		Assert.assertEquals(actual, expected, "Actual and Expected strings shuold match");
		
	}
	@AfterMethod()
	public void afterMethod() {
		System.out.println("--- last a test method session heree----");
	}

}
