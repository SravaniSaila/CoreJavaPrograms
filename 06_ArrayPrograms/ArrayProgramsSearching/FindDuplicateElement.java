package com.ArrayProgramsSearching;

import java.util.Scanner;

public class FindDuplicateElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		/*
		Problem:
		Find Duplicate Elements in Array

		Approach:
		1. Compare every element with remaining elements
		2. If same element found:
		      print duplicate

		Time Complexity : O(n²)
		Space Complexity: O(1)
		*/
		
		System.out.println("Enter Array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) {
			arr[i]= sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i] == arr[j]) {
					System.out.println(arr[i]);
					break;
				}
			}
		}
		
		sc.close();
	}

}
