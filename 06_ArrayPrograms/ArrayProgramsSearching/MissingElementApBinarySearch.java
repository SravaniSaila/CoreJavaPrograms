package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find Missing Element in Arithmetic Progression
using Binary Search

Example:
2 4 6 10 12

Missing Element:
8

Approach:
1. Find common difference
2. Apply Binary Search
3. Expected value at index i:
      arr[0] + (i * d)
4. If arr[mid] matches expected:
      move right
5. Otherwise:
      missing element lies left side

Time Complexity : O(log n)
Space Complexity: O(1)
*/

public class MissingElementApBinarySearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("Enter array elements");
		for(int i=0; i < arr.length ; i++) {
			arr[i] = sc.nextInt();
		}
		
		int dif = (arr[arr.length -1] - arr[0])/arr.length;
		int low = 0;
		int high = arr.length -1;
		int missing = -1;
		
		while(low <= high) {
			int mid = low + ( high - low) / 2;
			int expected = arr[0] + dif * mid;
			
			if(arr[mid] == expected) {
				low = mid + 1;
			}
			else {
				missing = expected;
				high = mid -1;
			}
		}
		
		if(missing != 1) {
			System.out.println("missing element is :" + missing);
		}
		
		sc.close();
	}

}
