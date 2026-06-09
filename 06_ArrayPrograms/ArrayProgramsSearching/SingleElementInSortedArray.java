package com.ArrayProgramsSearching;

import java.util.Scanner;
/*
Problem:
Find Single Element in Sorted Array

Definition:
Every element appears twice
except one element appearing once.


Approach:
1. Apply Binary Search
2. Ensure mid becomes even
3. Compare:
      arr[mid] and arr[mid + 1]

   Case 1:
   If equal:
      single element lies right side

   Case 2:
   Otherwise:
      single element lies left side including mid

4. Repeat until:
      low == high

5. Final low index contains single element

Time Complexity:
O(log n)

Space Complexity:
O(1)
*/

public class SingleElementInSortedArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];

		System.out.println("Enter array elements in sorted order");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		int low = 0;
		int high = arr.length - 1;
		
		while(low<= high ) {
			int mid = low + ( high - low ) / 2;
			if(mid % 2 == 1) {
				mid--;
			}
			
			if(arr[mid] == arr[mid+1]) {
				low = mid + 2;
			}
			else {
				high = mid - 1;
			}
		}
		
		System.out.println("Single element : "+ low);
		sc.close();
	}

}
