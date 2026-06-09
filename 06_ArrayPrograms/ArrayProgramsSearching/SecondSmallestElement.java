package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find the Second Smallest Element in an Array

Approach:
1. Read array size and elements from user
2. Initialize:
      first  = Integer.MAX_VALUE
      second = Integer.MAX_VALUE
3. Traverse the array

   Case 1:
   If current element is smaller than first:
      - move first to second
      - update first

   Case 2:
   If current element is:
      - smaller than second
      - not equal to first
      then update second

4. After traversal:
      - first contains smallest element
      - second contains second smallest element

Time Complexity:
Best Case  : O(n)
Worst Case : O(n)

Space Complexity:
O(1)
*/

public class SecondSmallestElement {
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

		// Initialize smallest and second smallest
		int first = Integer.MAX_VALUE;
		int second = Integer.MAX_VALUE;

		// Traverse array
		for(int i = 0; i < arr.length; i++) {
			// Update smallest element
			if(arr[i] < first) {

				second = first;
				first = arr[i];
			}

			// Update second smallest element
			else if(arr[i] < second && arr[i] != first) {
				second = arr[i];
			}
		}

		// Output
		System.out.println("Smallest Element        : " + first);
		if(second == Integer.MAX_VALUE) {
			System.out.println("Second smallest element does not exist");
		}
		else {
			System.out.println("Second Smallest Element : " + second);
		}

		sc.close();
	}
}