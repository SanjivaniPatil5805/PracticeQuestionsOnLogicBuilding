package com.array;

//Write a program to find the average of elements in a 1D array.

public class AverageOfArrayElements {

	public static void main(String[] args) {

		int arr[] = { 5, 6, 3, 5, 4 };

		double sum = 0;
		double average;

		for (int i = 0; i < arr.length; i++) {

			sum += arr[i];

		}

		System.out.println("Sum = " + sum);
		System.out.println("Number of elements = "+arr.length);
		
		average = sum / arr.length;
		
		System.out.println("Average = "+average);

	}

}
