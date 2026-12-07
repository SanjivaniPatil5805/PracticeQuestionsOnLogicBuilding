package com.array;

public class SumOfEachColumn {

	public static void main(String[] args) {
		
		int arr[][] = { { 5, 6, 4 }, { 3, 7, 9 }, { 9, 7, 7 } };

		int sum = 0;

		for (int i = 0; i < arr.length; i++) {

		    for (int j = 0; j < arr[i].length; j++) {
		        System.out.print(arr[i][j] + "    ");
		    }

		    System.out.println();
		}
		
		for (int i = 0; i < arr[0].length; i++) {

		    for (int j = 0; j < arr.length; j++) {
		        sum += arr[j][i];
		    }

		    System.out.print(sum + "   ");
		    sum = 0;
		}

		
	}
	
}
