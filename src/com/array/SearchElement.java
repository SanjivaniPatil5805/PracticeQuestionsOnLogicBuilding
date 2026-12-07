package com.array;

import java.util.Scanner;

public class SearchElement {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int arr[][] = {{ 56, 65, 43 }, { 55, 64, 33 }, { 44, 66, 98 }};
		
		System.out.print("Enter an integer value : ");
		int search = sc.nextInt();
		
		boolean found = false;
		
		for(int i = 0; i <arr.length; i++) {
			
			for(int j = 0 ; j < arr[i].length; j++) {
				
				if(search == arr[i][j]) {
					
					found = true;
					System.out.println("Element found at intdex ["+i+"]["+j+"]");
					
				}
				
			}
			
		}
		
		if(!found)
			System.out.println("Element is not found.");
		
		sc.close();
		
	}

}
