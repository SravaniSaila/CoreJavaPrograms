package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Two Sum Problem

Approach:
1. Traverse array using nested loops
2. Check every pair
3. If sum equals target:
      print indexes

Time Complexity : O(n²)
Space Complexity: O(1)
*/

public class TwoSumProblem {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		System.out.println("Enter array elements");

		for(int i = 0; i < arr.length; i++) {

			arr[i] = sc.nextInt();
		}

		System.out.println("Enter target value");
		int target = sc.nextInt();

		boolean found = false;

		for(int i = 0; i < arr.length; i++) {

			for(int j = i + 1; j < arr.length; j++) {

				if(arr[i] + arr[j] == target) {

					System.out.println(
						"Indexes : " + i + " " + j);

					found = true;
					break;
				}
			}

			if(found) {

				break;
			}
		}

		if(!found) {

			System.out.println("Pair not found");
		}

		sc.close();
	}
}