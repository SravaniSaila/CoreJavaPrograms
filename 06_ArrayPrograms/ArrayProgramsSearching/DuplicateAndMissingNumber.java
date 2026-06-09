package com.ArrayProgramsSearching;

import java.util.Scanner;

/*
Problem:
Find Duplicate and Missing Number

Example:
1 2 2 4 5

Duplicate : 2
Missing   : 3

Approach:
1. Use frequency array
2. Count occurrences
3. Frequency 0 -> Missing
4. Frequency 2 -> Duplicate

Time Complexity : O(n)
Space Complexity: O(n)
*/

public class DuplicateAndMissingNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("Enter arraya elements");
		for(int i=0;i<arr.length ;i++) {
			arr[i] = sc.nextInt();
		}
		
		int[] freq = new int[n+1];
		
		for(int i=1 ; i< n ;i++) {
			freq[arr[i]]++;
		}
		int missing = -1;
		int duplicate = -1;
		
		for(int i=1;i<freq.length;i++) {
			if(freq[i] == 0) {
				missing = i;
			}
			
			if(freq[i] == 2) {
				duplicate = i;
			}
		}
		System.out.println("Misiing number is :"+ missing);
		System.out.println("Duplicate number is :"+ duplicate);
		
		sc.close();
	}
}
