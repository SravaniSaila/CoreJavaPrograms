package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Recursive Binary Search

Definition:
Recursive Binary Search is a searching algorithm used for sorted arrays.
It repeatedly divides the search space into halves using recursion.

Approach:
1. Binary Search works only on sorted arrays
2. Find middle element
3. Compare middle element with key

   Case 1:
   If arr[mid] == key
      return index

   Case 2:
   If key < arr[mid]
      search left half recursively

   Case 3:
   If key > arr[mid]
      search right half recursively

4. Base Condition:
      If low > high
      element not found

Time Complexity:
Best Case  : O(1)
Worst Case : O(log n)

Space Complexity:
O(log n)
(due to recursive function call stack)
*/

public class BinarySearchRecursive {

	// Recursive Binary Search Method
	static int binarySearch(int arr[], int low, int high, int key) {
		// Base condition
		if(low > high) {
			return -1;
		}

		// Find middle index
		int mid = low + (high - low) / 2;
		// Element found
		if(arr[mid] == key) {
			return mid;
		}
		// Search left half
		if(key < arr[mid]) {
			return binarySearch(arr, low, mid - 1, key);
		}
		// Search right half
		return binarySearch(arr, mid + 1, high, key);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input array size
		System.out.println("Enter array size");
		int n = sc.nextInt();
		int[] arr = new int[n];

		// Input sorted array elements
		System.out.println("Enter sorted array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		// Input search element
		System.out.println("Enter search element");
		int key = sc.nextInt();

		// Call recursive method
		int result = binarySearch(arr, 0, arr.length - 1, key);
		// Output
		if(result != -1) {
			System.out.println("Element found at index: " + result);
		}
		else {
			System.out.println("Element not found");
		}

		sc.close();
	}
}