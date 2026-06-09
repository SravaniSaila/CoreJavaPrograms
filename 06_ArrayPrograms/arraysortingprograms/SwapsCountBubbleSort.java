package com.arraysortingprograms;

import java.util.Scanner;
/*
Problem:
Count Number of Swaps in Bubble Sort

Definition:
Bubble Sort repeatedly compares adjacent elements
and swaps them if they are in wrong order.

This program counts how many swaps occur
during the sorting process.

Approach:
1. Traverse array using Bubble Sort
2. Compare adjacent elements:
      arr[j] and arr[j+1]

3. If:
      arr[j] > arr[j+1]

   swap elements
   4. Increase swap counter whenever swap occurs

5. After all passes:
      print total swaps

Time Complexity:
Best Case  : O(n²)
Worst Case : O(n²)

Space Complexity:
O(1)
*/

public class SwapsCountBubbleSort {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		System.out.println("Enter array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		int count = 0;
		for(int i =0 ; i<arr.length - 1;i++) {
			for(int j = i + 1 ; j < arr.length ; j++) {
				if(arr[j]<arr[i]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
					count++;
				}
			}
			
		}
		
		System.out.println(count);
		sc.close();
	}

}
