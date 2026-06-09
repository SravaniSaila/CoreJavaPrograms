package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find Missing Number in Array

Definition:
Given an array containing numbers from 1 to n
with one number missing,
find the missing number.

Approach:
1. Calculate expected sum of numbers from 1 to n
2. Calculate actual sum of array elements
3. Missing number =
      expected sum - actual sum

Formula:
n * (n + 1) / 2

Time Complexity:
O(n)

Space Complexity:
O(1)
*/

public class MissingNumber {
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

		// Total numbers should be n + 1
		int totalNumbers = n + 1;
		// Expected sum
		int expectedSum = totalNumbers * (totalNumbers + 1) / 2;
		// Actual sum
		int actualSum = 0;

		for(int i = 0; i < arr.length; i++) {
			actualSum = actualSum + arr[i];
		}

		// Missing number
		int missingNumber = expectedSum - actualSum;
		// Output
		System.out.println("Missing Number : " + missingNumber);

		sc.close();
	}
}