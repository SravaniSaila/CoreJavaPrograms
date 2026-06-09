package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Search Element in 2D Array

Approach:
1. Read array size and elements from user
2. Traverse the complete 2D array using nested loops
3. Compare each element with search key
4. If element is found:
      - print row and column index
      - stop searching
5. If element is not present:
      print "Element not found"

Time Complexity:
Best Case  : O(1)
Worst Case : O(n²)

Space Complexity:
O(1)
*/

public class SearchTwoDArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Input array size
		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[][] arr = new int[n][n];

		// Input array elements
		System.out.println("Enter elements of array");
		for(int i=0; i<arr.length;i++) {
			for(int j=0; j<arr[i].length;j++) {
				arr[i][j] = sc.nextInt();
			}
		}

		// Display array
		System.out.println("Array elements:");
		for(int i = 0;i< arr.length;i++) {
			for(int j = 0;j<arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

		// Input search element
		System.out.println("Enter search element");
		int key = sc.nextInt();
		boolean found = false;

		// Search element
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i].length; j++) {
				if(arr[i][j] == key) {
					System.out.println("Element found at: [" + i + "," + j + "]");
					found = true;
					break;
				}
			}
			// Stop outer loop if element found
			if(found) {
				break;
			}
		}

		// Element not found
		if(!found) {
			System.out.println("Element not found");
		}

		sc.close();
	}
}