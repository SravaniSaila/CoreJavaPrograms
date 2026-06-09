package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find Peak Element using Binary Search

Definition:
A Peak Element is an element greater than its neighbours.

Approach:
1. Initialize:
      low = 0
      high = array length - 1

2. Find middle element

3. Compare:
      arr[mid] and arr[mid + 1]

   Case 1:
   If arr[mid] < arr[mid + 1]
      array is in increasing slope
      peak lies on right side

   Case 2:
   If arr[mid] > arr[mid + 1]
      array is in decreasing slope
      peak lies on left side including mid

4. Repeat until:
      low == high

5. That index becomes peak index

Time Complexity:
O(log n)

Space Complexity:
O(1)
*/

public class PeakElements {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Input array size
		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		// Input array elements
		System.out.println("Enter array elements");

		for(int i = 0; i < arr.length; i++) {

			arr[i] = sc.nextInt();
		}

		int low = 0;
		int high = arr.length - 1;

		// Binary Search
		while(low < high) {

			// Find middle index
			int mid =
				low + (high - low) / 2;

			// Increasing slope
			if(arr[mid] < arr[mid + 1]) {

				// Peak lies on right side
				low = mid + 1;
			}

			// Decreasing slope
			else {

				// Peak lies on left side including mid
				high = mid;
			}
		}

		// Output
		System.out.println(
			"Peak Element : " + arr[low]);

		System.out.println(
			"Peak Index : " + low);

		sc.close();
	}
}