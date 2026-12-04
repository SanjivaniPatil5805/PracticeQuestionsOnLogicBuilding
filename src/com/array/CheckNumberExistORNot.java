package com.array;

import java.util.Scanner;

public class CheckNumberExistORNot {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int arr[] = {76, 83, 87, 90, 13, 54, 32};
		
		System.out.print("Enter a number : ");
		int num = sc.nextInt();
		
		boolean found = false;
		
		for(int i = 0 ; i < arr.length ; i++) {
			
			if(num == arr[i]) {
				System.out.println("This number exist in array at" +i+" index position." );
				found = true;
				break;
			} 
		
		}
		
		if(found == false)
			System.out.println("This number is not exist in array.");
		
		sc.close();
		
	}

}
