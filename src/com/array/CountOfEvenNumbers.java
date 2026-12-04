package com.array;

//Write a program to count even numbers in an array.

public class CountOfEvenNumbers {
	
	public static void main(String[] args) {
		
		int arr[] = {56, 76, 87, 54, 33, 97};
		
		int count = 0;
		
		for(int i = 0; i < arr.length; i++) {
			
			if(arr[i] % 2 == 0) 
				
				count++;
				
			
		}
		
		System.out.println("Count of even numbers = "+count);
		
	}

}
