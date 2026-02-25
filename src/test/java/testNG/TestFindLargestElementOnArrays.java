package testNG;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import testNGForJava.FindLargestElementOnArrays;

public class TestFindLargestElementOnArrays {
	FindLargestElementOnArrays lr;
	
	@BeforeClass
	public void setup() {
		lr = new FindLargestElementOnArrays();
	}
	@Test
	public void testLargestInNormalArray() {
		int[] arr = {10, 20, 30, 40, 5};
		Assert.assertEquals(lr.findLargest(arr), 40);
	}
	
	@Test
	public void testLargestInNegativeNumbersArray() {
		int arr[] = {-10, -20, -30, -1};
		Assert.assertEquals(lr.findLargest(arr), -1);
	}
	@Test
	public void testLargestInSingleElementArray() {
		int arr[] = {5};
		Assert.assertEquals(lr.findLargest(arr), 5);
	}
	
	@Test(expectedExceptions = IllegalArgumentException.class)	
	public void testNullArray() {
		
		lr.findLargest(null);
	}
	
	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testEmpty() {
		int[] arr = {};
		lr.findLargest(arr);
		
	}
	
	
	

}
