package com.array;

public class MinMaxNumberFrom2DArray {
	
	public static void main(String[] args) {
		
		int arr[][] = {{56,65,43},{55,64,33},{44,66,98}};
		
	   int max = arr[0][0], min = arr[0][0];
		
		for (int i = 0; i < arr.length; i++) {

			for (int j = 0; j < arr[i].length; j++) {

				max = max < arr[i][j] ? arr[i][j] : max;
				
				min = min > arr[i][j] ? arr[i][j] : min;

			}
			
		}
		
		System.out.println("Max element : "+max);
		System.out.println("Min element : "+min);
		
	}

}
