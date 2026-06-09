package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find Smallest Element in Array

Approach:
1. Read array size and elements from user
2. Assume first element as minimum
3. Traverse the complete array
4. Compare each element with current minimum
5. If smaller element is found:
      update minimum
6. Print smallest element

Time Complexity:
Best Case  : O(n)
Worst Case : O(n)

Space Complexity:
O(1)
*/

public class SmallestElement {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Input array size
		System.out.println("Enter Array size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		// Input array elements
		System.out.println("Enter Array Elements");

		for(int i = 0; i < arr.length; i++) {

			arr[i] = sc.nextInt();
		}

		// Assume first element as minimum
		int min = arr[0];

		// Traverse array
		for(int i = 1; i < arr.length; i++) {

			// Update minimum element
			if(arr[i] < min) {

				min = arr[i];
			}
		}

		// Output
		System.out.println("Smallest Element: " + min);

		sc.close();
	}
}