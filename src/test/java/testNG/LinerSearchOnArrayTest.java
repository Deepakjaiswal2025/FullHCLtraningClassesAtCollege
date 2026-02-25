package testNG;

import org.testng.Assert;
import java.util.Scanner;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import testNGForJava.LinerSearchOnArray;

public class LinerSearchOnArrayTest {
	LinerSearchOnArray ln;
	Scanner sc;
	@BeforeTest
	public void setup() {
		 System.out.println("Starting session here.....");
		ln = new LinerSearchOnArray();
		sc = new Scanner(System.in);
	}
	@Test
	public void testSimpleLinearSearchFoundElm() {
		int[] arr = {1,2,3,5,6,100};
		Assert.assertEquals(ln.linearSerch(arr, 6), 6, "found succefully..");
	}
	
	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testLinearSearchNullArray() {
		ln.linearSerch(null,1 );
	}
	
	
	

	@Test
	public void testLinearSearchSingElmArray() {
		int arr[] = {3};
		Assert.assertEquals(ln.linearSerch(arr, 3),3);
	}
	
	@Test(expectedExceptions = IllegalArgumentException.class)
	public void testLinearSearchEmptyArray() {
		int arr[] = {};
		ln.linearSerch(arr, 10);
	}
	@Test
	public void testLinearSearchInNegativeNumbers(){
		int[] arr = {-10, -2,-3, -4};
         Assert.assertEquals(ln.linearSerch(arr, -3), -3);

		}
	
	

}
