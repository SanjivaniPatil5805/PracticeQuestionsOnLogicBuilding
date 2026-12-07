package com.array;

public class AddititonOfDiagonalElements {
	
	public static void main(String[] args) {
		
		int arr[][] = {{ 56, 65, 43 }, { 55, 64, 33 }, { 44, 66, 98 }};
		
		int sum1 = 0, sum2 = 0;
		
		for(int i = 0; i < arr.length; i++) {
			
			for(int j = 0; j < arr.length; j++){
				
				if(i == j)
					sum1 += arr[i][j];
				
				if(i + j == arr.length - 1)
					sum2 += arr[i][j];
				
			}			
		}
		
		System.out.println("Left diagonal sum = "+sum1);
		System.out.println("Right diagonal sum = "+sum2);

		
	}

}
