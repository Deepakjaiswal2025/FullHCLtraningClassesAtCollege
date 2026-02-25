package testNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import testNGForJava.SimpleInterest;

public class SimpleInterestTest {
	SimpleInterest si;
	
	@BeforeClass
	void setup() {
		si = new SimpleInterest();
	}
	@Test(expectedExceptions = IllegalArgumentException.class)
	void testSimpleInterest () {
		si.calculateSI(0, 0, 0);
	}
	
	@AfterClass
	void tearDown() {
		System.out.println("Ending of testing.....");
	}

}
