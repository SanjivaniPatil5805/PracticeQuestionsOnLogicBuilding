package com.array;

//Write a program to find the sum of all elements in an integer  array.

public class SumOfArrayElements {
	
	public static void main(String[] args) {
		
		int arr[] = {5, 6, 3, 5, 4};
		
		int sum = 0 ;
		
		for(int i = 0; i < arr.length; i++) {
			
			sum += arr[i];
			
		}
		
		System.out.println("Sum = "+sum);
		
	}

}
