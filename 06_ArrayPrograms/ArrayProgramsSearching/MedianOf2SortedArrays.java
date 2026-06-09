package com.ArrayProgramsSearching;

import java.util.Scanner;

public class MedianOf2SortedArrays {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First array size");
		int m = sc.nextInt();
		
		int[] arr1 = new int[m];

		System.out.println("Enter array elements in sorted order");
		for(int i = 0; i < arr1.length; i++) {
			arr1[i] = sc.nextInt();
		}
		
		//Second Array
		System.out.println("Enter Second array size");
		int n = sc.nextInt();
		
		int[] arr2 = new int[n];

		System.out.println("Enter array elements in sorted order");
		for(int i = 0; i < arr2.length; i++) {
			arr2[i] = sc.nextInt();
		}
		
		//Merged array
		int[] merged = new int[m + n];
		
		int i = 0;
		int j = 0;
		int k = 0;
		 
		while(i < m && j < n) {
			if(arr1[i] < arr2[j]) {
				merged[k++] = arr1[i++];
			}
			else {
				merged[k++] = arr2[j++];
			}
		}
		while(i < m) {
			merged[k++] = arr1[i++];
		}
		while(j < n ) {
			merged[k++] = arr2[j++];
		}
		
		int total = m + n;
		
		double median; 
		
		if(total % 2 == 1) {
			median = merged[total / 2];
		}
		else {
			median = (merged[total/2] + merged[(total/2) - 1]) / 2.0;
		}
		
		System.out.println("Median" + median);
		
		sc.close();
	}

}
