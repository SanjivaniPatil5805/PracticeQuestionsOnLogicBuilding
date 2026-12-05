package com.array;

//Write a program to find duplicate elements in a 1D array.

public class FindDuplicateElements {
	
	public static void main(String[] args) {
		
		int arr[] = {45, 67, 54, 67, 78, 78, 54};
		
//		for(int i = 0; i < arr.length; i++) {
//			
//			for(int j = 0; j < arr.length; j++) {
//				
//				if(i == j)
//					
//					break;
//				
//				else {
//					
//					if(arr[i] == arr[j]) {
//						
//						System.out.println("Duplicate element : "+arr[i]);
//						
//					}
//					
//				}
//				
//			   }
//		
//	      }
		
		for(int i = 0; i < arr.length; i++) {

		    for(int j = 0; j < i; j++) {

		        if(arr[i] == arr[j]) {
		            System.out.println("Duplicate element : " + arr[i]);
		            break;
		        }
		    }
		}	
		
	}

}
