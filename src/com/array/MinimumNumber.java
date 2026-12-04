package com.array;

//Write a program to find the smallest number in an array.

public class MinimumNumber {
	
	public static void main(String[] args) {
		
		int arr[] = { 45, 64, 75, 54, 34 };

		int min = arr[0];

		for (int i = 0; i < arr.length; i++) {

			min = min < arr[i] ? min : arr[i];

		}

		System.out.println("Min number = " + min);

		
	}

}
