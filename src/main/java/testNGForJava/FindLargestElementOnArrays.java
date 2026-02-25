package testNGForJava;

public class FindLargestElementOnArrays {
	public int findLargest(int arr[]) {
		if(arr== null) {
			throw new IllegalArgumentException("Arrayncannot be null");
		}
		
		if(arr.length == 0) {
			throw new IllegalArgumentException("Array cannnot be empty");
		}
		int max = arr[0];
		
		for(int i = 1; i<arr.length;i++) {
			if(max<arr[i]) {
				max = arr[i];
			}
		}
		
		return max;
		
	}

}
