package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Sentinel Linear Search

Definition:
Sentinel Linear Search is an optimized version of Linear Search
where the search element is temporarily placed at the last index
to reduce repeated boundary checking.

Approach:
1. Store original last element
2. Place key at last index (Sentinel)
3. Traverse array until key is found
4. Restore original last element
5. Check whether:
      - element genuinely exists
      - OR key was only sentinel

Time Complexity:
Best Case  : O(1)
Worst Case : O(n)

Space Complexity:
O(1)
*/

public class SentinelLinearSearch {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Input array size
		System.out.println("Enter size of array");
		int n = sc.nextInt();

		int[] arr = new int[n];

		// Input array elements
		System.out.println("Enter array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		// Input search element
		System.out.println("Enter Search element");
		int key = sc.nextInt();

		// Store original last element
		int last = arr[n - 1];

		// Place sentinel
		arr[n - 1] = key;
		int index = 0;

		// Search element
		while(arr[index] != key) {
			index++;
		}
		// Restore original last element
		arr[n - 1] = last;
		// Check element found or not
		if(index < n - 1 || arr[n - 1] == key) {
			System.out.println("Element found at index : " + index);
		}
		else {
			System.out.println("Element not found");
		}

		sc.close();
	}
}