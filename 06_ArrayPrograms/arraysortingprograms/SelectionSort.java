package com.arraysortingprograms;

import java.util.Scanner;

/*
Problem:
Selection Sort

Definition:
Selection Sort repeatedly selects the minimum element
from unsorted part of array
and places it at correct position.

Approach:
1. Divide array into:
      - sorted part
      - unsorted part

2. Assume current index as minimum

3. Traverse remaining unsorted array
4. Find actual minimum element
5. Swap minimum element with current index
6. Repeat for all positions

Time Complexity:
Best Case  : O(n²)
Worst Case : O(n²)

Space Complexity:
O(1)
*/
public class SelectionSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];

		System.out.println("Enter array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		for(int i =0 ; i < arr.length - 1 ; i++ ) {
			int min = i ;
			for(int j = i+1 ; j < arr.length ; j++) {
				if(arr[j]< arr[min]) {
					min = j;
				}
			}
			
			int temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;
		}
		
		System.out.println("Sorted array");
		for(int x: arr) {
			System.out.print(x + " ");
		}
		sc.close();
		
	}

}
