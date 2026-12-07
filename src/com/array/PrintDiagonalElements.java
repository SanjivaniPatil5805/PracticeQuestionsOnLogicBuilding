package com.array;

public class PrintDiagonalElements {

	public static void main(String[] args) {

		int arr[][] = { { 56, 65, 43 }, { 55, 64, 33 }, { 44, 66, 98 } };

		System.out.println("Left diagonal elements : ");

		for (int i = 0; i < arr.length; i++) {

			System.out.println(arr[i][i]);

//			for (int j = 0; j < arr.length; j++) {
//
//				if (i == j)
//
//					System.out.println(arr[i][j]);
//
//			}

		}

		System.out.println("Right diagonal elements : ");

		for (int i = 0; i < arr.length; i++) {
			
			System.out.println(arr[i][arr.length - 1 - i]);

//			for (int j = 0; j < arr.length; j++) {
//
//				if (i + j == arr.length - 1)
//
//					System.out.println(arr[i][j]);
//
//			}

		}

	}

}
