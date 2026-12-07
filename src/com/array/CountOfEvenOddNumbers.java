package com.array;

public class CountOfEvenOddNumbers {

	public static void main(String[] args) {

		int arr[][] = { { 56, 65, 43 }, { 55, 64, 33 }, { 44, 66, 98 } };

		int even = 0, odd = 0;
		
		for (int i = 0; i < arr.length; i++) {

			for (int j = 0; j < arr[i].length; j++) {

				if(arr[i][j] % 2 == 0)
					even++;
				else
					odd++;
			}

		}
		
		System.out.println("Count of Even Numbers : "+even);
		System.out.println("Count of Odd Numbers : "+odd);


	}

}
