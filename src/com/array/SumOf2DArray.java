package com.array;

public class SumOf2DArray {

	public static void main(String[] args) {

		int arr[][] = { { 56, 65, 43 }, { 53, 76, 98 }, { 90, 78, 76 } };
		
		int sum = 0;

		for (int i = 0; i < arr.length; i++) {

			for (int j = 0; j < arr.length; j++) {

				sum += arr[i][j];
				
			}

		}
		
		System.out.println("Sum of array = "+sum);
		

	}

}
