package com.arraysortingprograms;

import java.util.Scanner;

/*
Problem:
Insertion Sort

Definition:
Insertion Sort places each element
at its correct position
in the already sorted part of array.

Approach:
1. Assume first element is already sorted
2. Pick next element as current
3. Compare current with previous elements
4. Shift larger elements one position right
5. Insert current element at correct position
6. Repeat for all elements

Time Complexity:
Best Case  : O(n)
Worst Case : O(n²)

Space Complexity:
O(1)
*/

public class InsertionSort {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		System.out.println("Enter array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		for(int i = 1; i < arr.length - 1 ; i++) {
			int current = arr[i];
			int j  = i - 1;
			
			while(j >= 0 && arr[j]<current) {
				arr[j+1] = arr[j];
				j--;
			}
			arr[j+1] = current;
		}

		// Output sorted array
		System.out.println("Sorted array");
		for(int x : arr) {
			System.out.print(x + " ");
		}
		sc.close();
	}
}