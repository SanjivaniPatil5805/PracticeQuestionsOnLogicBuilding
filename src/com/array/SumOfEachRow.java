package com.array;

public class SumOfEachRow {
	
	public static void main(String[] args) {
		
		int arr[][] = { { 5, 6, 4 }, { 3, 7, 9 }, { 9, 7, 7 } };

		int sum = 0;

		for (int i = 0; i < arr.length; i++) {

			for (int j = 0; j < arr.length; j++) {

				sum += arr[i][j];
				System.out.print(arr[i][j]+" ");

			}
			
			System.out.println("= "+sum);
			sum = 0;
		}

		
	}

}
