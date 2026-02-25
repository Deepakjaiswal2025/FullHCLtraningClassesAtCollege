package testNGForJava;

public class FindEvenOdd {
	
	public int isEven(int num) {
		if(num==0) {
			throw new IllegalArgumentException("Exception is occur beacuse 0 is not odd/even");
		}
		
		if(num%2==0) {
			return num;
		}
		return -1;
	}
	
	public int isOdd(int num) {
		if(num==0) {
			throw new IllegalArgumentException("Exception is occur bcz 0 is not odd/ even");
	
		}
		if(num%2!=0) {
			return num;
		}
		return -1;
	}
	

}
