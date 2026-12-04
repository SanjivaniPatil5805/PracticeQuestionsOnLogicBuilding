package com.array;

//Create one array and copy all its elements into another array.

public class CopyElementsFromAnotherArray {

	public static void main(String[] args) {

		int arr[] = { 55, 54, 22, 75, 67 };

		int copy[] = new int[arr.length];

		for (int i = 0; i < arr.length; i++) {
			
				copy[i] = arr[i];
				System.out.println(copy[i]);

			}

		}

}
