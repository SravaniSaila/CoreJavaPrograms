package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Search Element in Sorted 2D Array

Approach:
1. Read rows, columns and array elements from user
2. This approach works only for sorted 2D arrays
3. Start searching from top-right corner

   Case 1:
   If current element == key
      element found

   Case 2:
   If key > current element
      move downward

   Case 3:
   If key < current element
      move left

4. Repeat until element is found or indexes go out of bounds
5. If element is not present:
      print "Element not found"

Time Complexity:
Best Case  : O(1)
Worst Case : O(m + n)

Space Complexity:
O(1)
*/

public class SearchTwoDSortedArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Input row size
		System.out.println("Enter row size of array");
		int m = sc.nextInt();

		// Input column size
		System.out.println("Enter column size of array");
		int n = sc.nextInt();
		int[][] arr = new int[m][n];

		// Input array elements
		System.out.println("Enter the elements of array");
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}

		// Display array
		System.out.println("Entered elements of array");

		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

		// Input search element
		System.out.println("Enter Search Element");
		int key = sc.nextInt();

		// Start from top-right corner
		int i = 0;
		int j = n - 1;

		boolean found = false;

		// Search element
		while(i < m && j >= 0) {

			// Element found
			if(arr[i][j] == key) {
				System.out.println("Element found at [" + i + "," + j + "]");
				found = true;
				break;
			}
			// Move downward
			else if(key > arr[i][j]) {
				i++;
			}
			// Move left
			else {
				j--;
			}
		}

		// Element not found
		if(!found) {

			System.out.println("Element not found");
		}

		sc.close();
	}
}   