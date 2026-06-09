package com.stringprograms.advance;

import java.util.Scanner;
/*

Problem Statement:
Find and print all possible permutations of a string.

Permutation means arranging all characters
of the string in every possible order.

Example:
Input  : ABC

Output :
ABC
ACB
BAC
BCA
CAB
CBA


Approach:
1. Traverse each character of the string.
2. Fix one character at a time.
3. Remove fixed character from original string.
4. Add fixed character to result string.
5. Recursively find permutations for remaining characters.
6. When original string becomes empty:
      print the generated permutation.


Time Complexity  : O(n!)
Space Complexity : O(n)

Where:
n = length of string

*/
public class AllPermutationsOfString {
	
	private static void permutation(String str, String res){
		if(str.length()==0) {
			System.out.println(res);
			return;
		}
		for(int i= 0; i <str.length(); i++) {
			char ch = str.charAt(i);
			String left = str.substring(0,i);
			String right = str.substring(i+1);
			permutation(left+right,res+ch);
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		permutation(str,"");
		
		sc.close();
	}

	

}
