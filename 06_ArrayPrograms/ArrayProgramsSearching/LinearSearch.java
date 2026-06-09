package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Linear Search

Approach:
1. Read array size from user
2. Store array elements
3. Read element to search
4. Traverse array sequentially
5. Compare each element with key
6. If element is found, stop searching
7. Print result accordingly

Time Complexity:
Best Case  : O(1)
Worst Case : O(n)

Space Complexity:
O(1)
*/

public class LinearSearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input array size
		System.out.print("Enter array size: ");
		int n = sc.nextInt();

		int[] arr = new int[n];

		// Input array elements
		System.out.println("Enter array elements:");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		// Input element to search
		System.out.print("Enter element to search: ");
		int key = sc.nextInt();
		boolean found = false;

		// Linear Search
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] == key) {
				found = true;
				break;
			}
		}

		// Output
		if(found) {
			System.out.println("Element found");
		}
		else {
			System.out.println("Element not found");
		}

		sc.close();
	}
}