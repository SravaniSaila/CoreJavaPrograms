package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find Maximum Element in Bitonic Array

Definition:
A Bitonic Array is an array that:
- first increases
- then decreases

Example:
1 3 8 12 4 2

Maximum element:
12

Approach:
1. Apply Binary Search
2. Compare:
      arr[mid] and arr[mid + 1]

   Case 1:
   If arr[mid] < arr[mid + 1]
      array is in increasing slope
      maximum lies on right side

   Case 2:
   Otherwise
      array is in decreasing slope
      maximum lies on left side including mid

3. Repeat until:
      low == high

4. Final low index gives:
      - maximum element
      - peak index

Time Complexity:
O(log n)

Space Complexity:
O(1)
*/

public class MaxInBitonicArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] arr = new int[n];
		System.out.println("Enter bitonic array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int low = 0;
		int high = arr.length - 1;

		while(low < high) {
			int mid =
				low + (high - low) / 2;
			if(arr[mid] < arr[mid + 1]) {
				low = mid + 1;
			}

			else {
				high = mid;
			}
		}
		System.out.println(
			"Maximum element : " + arr[low]);

		System.out.println(
			"Peak index : " + low);

		sc.close();
	}
}