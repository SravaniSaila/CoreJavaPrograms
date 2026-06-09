package com.stringprograms.advance;

import java.util.Scanner;

/*

Problem Statement:
Find the longest common prefix among all strings in the array.

Example:
Input  :
flower
flow
flight

Output :
fl

Approach:
1. Take first string as the initial common prefix.
2. Compare the prefix with remaining strings one by one.
3. Check whether current string starts with the prefix.
4. If not:
      remove last character from prefix.
5. Repeat until current string starts with prefix.
6. Continue for all strings.
7. Finally remaining prefix will be the longest common prefix.


Time Complexity  : O(n * m^2)
Space Complexity : O(1)

Where:
n = number of strings
m = length of prefix

*/

public class LongestCommonPrefix {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Length of String Array");
		int n = sc.nextInt();
		sc.nextLine();
		String[] arr = new String[n];
		System.out.println("Enter Array elements");
		for(int i = 0 ; i <arr.length ; i++) {
			arr[i] = sc.nextLine();
		}
		
		String longest = arr[0];
		for(int i = 1 ; i <arr.length ; i++) {
			while(arr[i].indexOf(longest) != 0) {
				longest = longest.substring(0 , longest.length()-1);
			}
		}
		
		System.out.println(longest);
		sc.close();
	}

}
