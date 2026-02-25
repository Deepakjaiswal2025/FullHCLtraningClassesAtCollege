package testNG;
import testNGForJava.FindEvenOdd;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
public class FindEvenOddTest {
	FindEvenOdd obj;
	@BeforeTest
	void setup(){
		System.out.println("statring of testing session...");
		obj = new FindEvenOdd();
	}
	
	@Test
	void testValidOdd() {
		int num =19;
		Assert.assertEquals(obj.isOdd(num), 19, "this is odd number..");
	}
	@Test
	void testValidEven() {
		int num =14;
		Assert.assertEquals(obj.isEven(num), 14, "this isEven number..");
	}
	
	@Test(expectedExceptions = IllegalArgumentException.class)
	void testValidEvenOddWithZeroNum() {
		obj.isEven(0);
		obj.isOdd(0);
	}
	
	
	
	
	
	
	@AfterClass
	void tearDown() {
		System.out.println("Ending of testing session.... by by..");
	}
	

}
