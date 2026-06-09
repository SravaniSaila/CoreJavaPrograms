package com.arraysortingprograms;

import java.util.Scanner;

/*
Problem:
Optimized Bubble Sort
Definition:
Optimized Bubble Sort stops early
if array becomes already sorted.

Approach:
1. Traverse array multiple times
2. Compare adjacent elements
3. Swap if elements are in wrong order
4. Use a boolean variable:
      swapped

5. If no swapping occurs in a pass:
      array already sorted
      stop immediately

Time Complexity:
Best Case  : O(n)
Worst Case : O(n²)

Space Complexity:
O(1)
*/
public class BubbleSortOptimized {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];

		System.out.println("Enter array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		boolean swapped;
		
		for(int i =0 ; i< arr.length - 1 ; i ++) {
			swapped= false;
			for(int j = 0 ; j <arr.length - i - 1 ; j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					 arr[j] = arr[j+1];
					 arr[j+1] = temp;
					 
					 swapped = true;
				}
			}
			
			if(!swapped) {
				break;
			}
		}
		System.out.println("Array element in sorted order");
		for(int x: arr) {
			System.out.print(x + " ");
		}
		
		sc.close();
	}

}
