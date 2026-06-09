package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find Minimum Element in Rotated Sorted Array

Definition:
A rotated sorted array is a sorted array
rotated some number of times.

Example:
4 5 6 7 1 2 3

Minimum element:
1

Approach:
1. Apply Binary Search
2. Compare middle element with last element

   Case 1:
   If arr[mid] > arr[high]
      minimum element lies on right side

   Case 2:
   Otherwise
      minimum element lies on left side including mid

3. Repeat until:
      low == high

4. Final low index gives:
      - minimum element
      - index of minimum element

Time Complexity:
O(log n)

Space Complexity:
O(1)
*/

public class MinInRotatedArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println(
			"Enter rotated sorted array elements");

		for(int i = 0; i < arr.length; i++) {

			arr[i] = sc.nextInt();
		}

		int low = 0;
		int high = arr.length - 1;

		while(low < high) {
			int mid =
				low + (high - low) / 2;
			if(arr[mid] > arr[high]) {
				low = mid + 1;
			}
			else {
				high = mid;
			}
		}
		System.out.println(
			"Minimum element in array : "
			+ arr[low]);

		System.out.println(
			"Index of minimum element : "
			+ low);

		sc.close();
	}
}