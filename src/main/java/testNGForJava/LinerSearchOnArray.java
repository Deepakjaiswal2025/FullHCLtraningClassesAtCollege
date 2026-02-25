package testNGForJava;

import org.testng.Assert;

public class LinerSearchOnArray {
	
	
	public int linearSerch(int arr[], int target) {
		if(arr== null) {
			
			throw new IllegalArgumentException("Array is null");
			
		}
		if(arr.length == 0) {
			throw new IllegalArgumentException("Array is empty");
		}
		
		int found = -1;
		
		for(int i = 0;i<arr.length;i++) {
			if(arr[i]==target) {
				found = arr[i];
			}
		}
		
		
		return found;
	}
			
	

}
