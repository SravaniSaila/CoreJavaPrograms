package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Jump Search

Definition:
Jump Search is a searching algorithm used for sorted arrays.
Instead of checking elements one by one, array is traversed
by jumping fixed steps.

Approach:
1. Jump Search works only on sorted arrays
2. Calculate jump size using:
      √n
3. Jump block by block until:
      arr[end] >= key
4. Perform Linear Search within that block
5. If key is found:
      print index
6. Otherwise:
      print element not found

Time Complexity:
Best Case  : O(1)
Worst Case : O(√n)

Space Complexity:
O(1)
*/

public class JumpSearch {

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

		// Calculate jump size
		int step = (int)Math.sqrt(n);
		int start = 0;
		int end = step;

		// Jump block by block
		while(end < n && arr[end] < key) {
			start = end;
			end = end + step;
		}

		// Prevent index out of bounds
		if(end >= n) {
			end = n - 1;
		}

		int index = -1;

		// Linear Search within block
		for(int i = start; i <= end; i++) {
			if(arr[i] == key) {
				index = i;
				break;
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