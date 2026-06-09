package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find First Occurrence of Element using Binary Search

Approach:
1. Binary Search works only on sorted arrays
2. Initialize:
      low = 0
      high = array length - 1
3. Find middle element
4. Compare middle element with key

   Case 1:
   If arr[mid] == key
      - store mid in index
      - continue searching on left side
      - because first occurrence may exist before mid

   Case 2:
   If key > arr[mid]
      - search right half

   Case 3:
   If key < arr[mid]
      - search left half

5. Repeat until search space becomes empty
6. If index remains -1, element is not present
7. Otherwise print first occurrence index

Time Complexity:
Best Case  : O(1)
Worst Case : O(log n)

Space Complexity:
O(1)
*/

public class FirstOccurrenceBinarySearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input array size
		System.out.println("Enter Array Size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		// Input array elements
		System.out.println("Enter array elements in sorted order");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		// Input search element
		System.out.println("Enter search element");
		int key = sc.nextInt();
		int low = 0;
		int high = arr.length - 1;

		int index = -1;

		// Binary Search
		while(low <= high) {
			int mid = low + (high - low) / 2;

			// Element found
			if(arr[mid] == key) {
				index = mid;
				// Search left side for first occurrence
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

		// Output
		if(index != -1) {
			System.out.println("First occurrence found at index: " + index);
		}
		else {
			System.out.println("Element not found");
		}

		sc.close();
	}
}