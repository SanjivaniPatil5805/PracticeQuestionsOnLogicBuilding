package com.array;

//Write a program to find the largest number in an array.

public class MaximumNumber {

	public static void main(String[] args) {

		int arr[] = { 45, 64, 75, 54, 34 };

		int max = arr[0];

		for (int i = 0; i < arr.length; i++) {

			max = max > arr[i] ? max : arr[i];

		}

		System.out.println("Max number = " + max);

	}

}
