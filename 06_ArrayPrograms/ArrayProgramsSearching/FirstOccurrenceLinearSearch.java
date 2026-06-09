package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find First Occurrence of Element using Linear Search

Approach:
1. Traverse array from left to right
2. Compare each element with key
3. When first match occurs:
      - store index
      - stop traversal using break
4. Print index if found

Time Complexity:
Best Case  : O(1)
Worst Case : O(n)

Space Complexity:
O(1)
*/

public class FirstOccurrenceLinearSearch  {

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

		// Input search element
		System.out.println("Enter search element");
		int key = sc.nextInt();
		int index = -1;

		// Linear Search
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] == key) {
				index = i;
				break;
			}
		}

		// Output
		if(index != -1) {
			System.out.println("First occurrence found at index: " + index);
		}
		else {
			System.out.println("Element not found");
		}

		sc.close();
	}
}