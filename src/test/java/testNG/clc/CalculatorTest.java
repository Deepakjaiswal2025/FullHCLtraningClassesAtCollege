package testNG.clc;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import testNGForJava.Calculator;

public class CalculatorTest {
	Calculator calc;
	@BeforeClass
	public void beforeTest() {
		calc = new Calculator();
	}
	
	@Test
	public void testAdd() {
		Assert.assertEquals(calc.add(2, 3),5, "satisfy");
	}
	
	@Test
	public void testSub() {
		Assert.assertEquals(calc.subtract(3, 3),0, "satisfy");
	}
	@Test
	public void testMult() {
		Assert.assertEquals(calc.multiply(2, 3),6, "satisfy");
	}
	@Test(expectedExceptions = ArithmeticException.class)
	public void testDivisonByZero() {
		calc.divide(10, 0);
	}


}
