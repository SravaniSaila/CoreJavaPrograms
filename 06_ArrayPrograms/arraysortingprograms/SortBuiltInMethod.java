package com.arraysortingprograms;

import java.util.Arrays;
import java.util.Scanner;

/*
Problem:
Sort an array using inbuilt Arrays.sort() method

Definition:
Arrays.sort() is an inbuilt Java method
used to sort array elements in ascending order.

Approach:
1. Import Arrays class
2. Create array
3. Use:
      Arrays.sort(array)
   to sort elements
4. Use:
      Arrays.toString(array)
   to print array elements

Time Complexity:
O(n log n)

Space Complexity:
O(log n)
(depends on internal sorting algorithm)
*/

public class SortBuiltInMethod {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];

		System.out.println("Enter array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		sc.close();
	}

}
