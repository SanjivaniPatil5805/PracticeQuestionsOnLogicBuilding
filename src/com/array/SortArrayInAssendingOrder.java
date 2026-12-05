package com.array;

import java.util.Arrays;

//Write a program to sort a 1D array in ascending order.

public class SortArrayInAssendingOrder {
	
	public static void main(String[] args) {
		
		int arr[] = {45, 78, 54, 22, 90};
		
		for(int i = 0; i < arr.length; i++) {
			
			for(int j = 0; j < arr.length - 1 - i; j++ ) {
				
				int temp;
				
				if(arr[j] > arr[j+1]) {
					
					temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					
				}
				
			}
			
			
		}
		
		System.out.println(Arrays.toString(arr));
		
		
	}

}
