package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find Missing Number using XOR

Approach:
1. XOR all array elements
2. XOR numbers from 1 to n
3. Remaining value is missing number

Time Complexity : O(n)
Space Complexity: O(1)
*/

public class MissingNumberUsingXOR {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		System.out.println("Enter array elements");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		int xor = 0;
		for(int i = 0; i < arr.length; i++) {
			xor = xor ^ arr[i];
		}
		for(int i = 1; i <= n + 1; i++) {
			xor = xor ^ i;
		}

		System.out.println("Missing Number : " + xor);

		sc.close();
	}
}