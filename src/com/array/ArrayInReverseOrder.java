package com.array;

//Write a program to print array elements in reverse order.

public class ArrayInReverseOrder {

	public static void main(String[] args) {

		int arr[] = { 23, 56, 67, 33, 64 };

		for (int i = arr.length - 1; i >=  0; i--) {

			System.out.println(arr[i]);

		}

	}

}
