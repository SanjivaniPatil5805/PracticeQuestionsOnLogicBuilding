package com.array;

//Write a program to remove duplicate elements from a 1D array.

public class RemoveDuplicateElementsFromArray {

	    public static void main(String[] args) {

	        int arr[] = {45, 67, 54, 67, 78, 78, 54};

	        for(int i = 0; i < arr.length; i++) {

	            int count = 0;

	            for(int j = 0; j < i; j++) {

	                if(arr[i] == arr[j]) {
	                    count++;
	                    break;
	                }
	            }

	            if(count == 0) {
	                System.out.print(arr[i] + " ");
	            }
	        }
	    }

}
