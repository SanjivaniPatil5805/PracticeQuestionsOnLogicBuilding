package com.array;

//Create an array of size 5. Take values from user using Scanner and display them.

import java.util.Scanner;

public class TakeValuesOfArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int arr[] = new int[5];

		System.out.print("Enter five integer values :");

		for (int i = 0; i < 5; i++) {

			arr[i] = sc.nextInt();

		}

		System.out.print("The values of array = ");

		for (int i = 0; i < 5; i++) {

			System.out.print(arr[i] + " ");

		}

		sc.close();

	}

}
