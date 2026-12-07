package com.array;

public class TwoDimensionalArray {

	public static void main(String[] args) {

		int arr[][] = {{56,65,43},{53,76,98},{90,78,76}};
		
		for(int i = 0; i < arr.length; i++) {
			
			for(int j = 0; j < arr.length; j++) {
				
				System.out.print(arr[i][j]+" ");
				
			}
			
			System.out.println();
			
		}
		
		System.out.println();
		
		char ch[][] = { { 'a', 'b', 'c', 'd' }, { 'e', 'f', 'g', 'h' }, { 'i', 'j', 'k', 'l' } };
		
//		System.out.println(ch.length);
		
		for(int i = 0; i < ch.length; i++) {
			
			for(int j = 0; j <= ch.length; j++) {
				
				System.out.print(ch[i][j]+" ");
				
			}
			
			System.out.println();
			
		}

	}

}
