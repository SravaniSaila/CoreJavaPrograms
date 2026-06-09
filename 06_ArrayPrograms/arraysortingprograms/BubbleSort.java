package com.arraysortingprograms;

import java.util.Scanner;


/*
Problem:
Bubble Sort

Definition:
Bubble Sort repeatedly compares adjacent elements
and swaps them if they are in wrong order.

Largest elements move toward the end
like bubbles rising upward.

Approach:
1. Traverse array multiple times
2. Compare adjacent elements:
      arr[j] and arr[j+1]

3. If:
      arr[j] > arr[j+1]

   swap them

4. After every pass:
      largest element reaches correct position

5. Repeat until array becomes sorted


Time Complexity:
Best Case  : O(n²)
Worst Case : O(n²)

Space Complexity:
O(1)
*/

public class BubbleSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];

		System.out.println("Enter array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		for(int i = 0 ; i < arr.length -1 ; i++) {
			for(int j = 0 ; j < arr.length -i-1 ; j++) {
				if(arr[j]>arr[j+1]) {
				
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
				
			}
		}
		System.out.println("Array elements in sorted order");
		for(int i : arr) {
			System.out.print( i + " ");
		}
		
		sc.close();
	}
}
