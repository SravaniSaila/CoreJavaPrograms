package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Exponential Search

Definition:
Exponential Search is a searching algorithm used for sorted arrays.
It first finds a probable range exponentially,
then applies Binary Search within that range.

Approach:
1. Check if first element itself is key
2. Start with index = 1
3. Double the index until:
      arr[i] > key
      OR array size exceeds
4. Probable range becomes:
      i/2 to min(i, n-1)
5. Apply Binary Search within that range
6. Print index if element found

Time Complexity:
Range Finding : O(log n)
Binary Search : O(log n)

Overall Complexity:
O(log n)

Space Complexity:
O(1)
*/

public class ExponentialSearch {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		System.out.println("Enter sorted array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
 
		System.out.println("Enter search element");
		int key = sc.nextInt();

		// Check first element
		if(arr[0] == key) {
			System.out.println("Element found at index : 0");
			sc.close();
			return;
		}

		int i = 1;

		// Find probable range exponentially
		while(i < n && arr[i] <= key) {
			i = i * 2;
		}

		// Define search range
		int low = i / 2;
		int high = Math.min(i, n - 1);

		// Apply Binary Search
		int index = binarySearch(arr, low, high, key);

		// Output
		if(index != -1) {
			System.out.println("Element found at index : " + index);
		}
		else {
			System.out.println("Element not found");
		}
		sc.close();
	}

	// Binary Search Method
	public static int binarySearch(int[] arr, int low, int high, int key) {
		while(low <= high) {
			int mid = low + (high - low) / 2;

			// Element found
			if(arr[mid] == key) {
				return mid;
			}

			// Search right half
			else if(key > arr[mid]) {
				low = mid + 1;
			}

			// Search left half
			else {
				high = mid - 1;
			}
		}

		return -1;
	}
}