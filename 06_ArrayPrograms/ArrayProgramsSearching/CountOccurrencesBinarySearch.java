package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Count Occurrences of Element in Sorted Array using Binary Search

Approach:
1. Read array size and elements from user
2. Binary Search works only on sorted arrays
3. Find first occurrence of the element
4. Find last occurrence of the element
5. Count occurrences using formula:

      count = lastIndex - firstIndex + 1

6. If first occurrence remains -1:
      element is not present in array

Time Complexity:
Finding First Occurrence : O(log n)
Finding Last Occurrence  : O(log n)

Overall Time Complexity:
O(log n)

Space Complexity:
O(1)
*/

public class CountOccurrencesBinarySearch {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input array size
		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		// Input array elements
		System.out.println("Enter array elements in sorted order");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		// Input search element
		System.out.println("Enter key element");
		int key = sc.nextInt();

		// Find first occurrence
		int first = firstOccurrence(arr, key);

		// Element not found
		if(first == -1) {
			System.out.println("Element not found");
		}
		else {
			// Find last occurrence
			int last = lastOccurrence(arr, key);
			// Count occurrences
			int count = last - first + 1;
			System.out.println("First occurrence index : " + first);
			System.out.println("Last occurrence index  : " + last);
			System.out.println("Count of element       : " + count);
		}

		sc.close();
	}

	// Method to find first occurrence
	public static int firstOccurrence(int[] arr, int key) {
		int low = 0;
		int high = arr.length - 1;
		int index = -1;
		
		while(low <= high) {
			int mid = low + (high - low) / 2;
			// Element found
			if(arr[mid] == key) {
				index = mid;
				// Search left side
				high = mid - 1;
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

		return index;
	}
	

	// Method to find last occurrence
	public static int lastOccurrence(int[] arr, int key) {

		int low = 0;
		int high = arr.length - 1;
		int index = -1;
		
		while(low <= high) {
			int mid = low + (high - low) / 2;
			// Element found
			if(arr[mid] == key) {
				index = mid;
				// Search right side
				low = mid + 1;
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

		return index;
	}
}