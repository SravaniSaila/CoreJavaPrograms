package com.ArrayProgramsSearching;

 /*
 Problem: Find Largest Element in a given Array
 
 Approach:
 1.Read array size and element from user
 2.Assume First element as Maximum
 3.Traverse the complete array
 4.Compare each element with current maximum
 5.If larger  element found -->update maximum
 6.print largest
 
Time Complexity:
Best Case  : O(n)
Worst Case : O(n)

Space Complexity:
O(1)
 
  */

import java.util.Scanner;

public class LargestElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//Input array size
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		//Input array elements
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		//Assume First element as maximum
		int high = arr[0];
		
		//Traverse array
		for(int i=0;i<arr.length;i++) {
			if(arr[i] >high) {
				//update maximum
				high = arr[i];
			}
		}
		//print largest element
		System.out.println("Largest element"+high);
		
		sc.close();

	}

}
