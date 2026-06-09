package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Interpolation Search

Definition:
Interpolation Search is an improved searching technique used for
uniformly distributed sorted arrays.

Instead of checking middle element like Binary Search,
it estimates the probable position of key using formula.

Approach:
1. Interpolation Search works only on sorted arrays
2. Estimate probable position using interpolation formula
3. Compare estimated position element with key

   Case 1:
   If element found
      return index

   Case 2:
   If key > arr[pos]
      search right side

   Case 3:
   If key < arr[pos]
      search left side

4. Repeat until element is found or range becomes invalid

Time Complexity:
Best Case    : O(1)
Average Case : O(log log n)
Worst Case   : O(n)

Space Complexity:
O(1)
*/

public class InterpolationSearch {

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
		int low = 0;
		int high = n - 1;

		int index = -1;

		// Interpolation Search
		while(low <= high &&
			  key >= arr[low] &&
			  key <= arr[high]) {

			// Estimate probable position
			int pos = low + ((key - arr[low]) * (high - low))
					/ (arr[high] - arr[low]);

			// Element found
			if(arr[pos] == key) {
				index = pos;
				break;
			}

			// Search right side
			else if(key > arr[pos]) {
				low = pos + 1;
			}

			// Search left side
			else {
				high = pos - 1;
			}
		}

		// Output
		if(index != -1) {
			System.out.println("Element found at index: " + index);
		}
		else {
			System.out.println("Element not found");
		}

		sc.close();
	}
}