package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Linear Search with Index Position

Approach:
1. Read array size from user
2. Store array elements in array
3. Read search element (key)
4. Traverse array sequentially
5. Compare each element with key
6. If match found:
      - Store index position
      - Stop searching using break
7. If index remains -1, element is not present

Time Complexity:
Best Case  : O(1)
Worst Case : O(n)

Space Complexity:
O(1)
*/

public class LinearSearchIndex {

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
			System.out.println("Element found at index: " + index);
		}
		else {
			System.out.println("Element not found");
		}

		sc.close();
	}
}