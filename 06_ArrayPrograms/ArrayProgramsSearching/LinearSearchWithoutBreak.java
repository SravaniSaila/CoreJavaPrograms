package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Linear Search Without Break

Approach:
1. Read array size from user
2. Store array elements
3. Read search element (key)
4. Traverse the complete array
5. Compare each element with key
6. Print all matching index positions
7. Do not use break so that all occurrences are found

Time Complexity:
Best Case  : O(n)
Worst Case : O(n)

Space Complexity:
O(1)
*/

public class LinearSearchWithoutBreak {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		System.out.println("Enter array elements");

		for(int i = 0; i < arr.length; i++) {

			arr[i] = sc.nextInt();
		}

		System.out.println("Enter search element");
		int key = sc.nextInt();

		boolean found = false;

		// Linear Search Without Break
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] == key) {
				found = true;
				System.out.println("Element found at index: " + i);
			}
		}

		// If element not found
		if(!found) {

			System.out.println("Element not found");
		}

		sc.close();
	}
}
