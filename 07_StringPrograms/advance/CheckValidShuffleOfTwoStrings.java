package com.stringprograms.advance;

import java.util.Scanner;
/*

Problem Statement:
Check whether the given result string is formed by interleaving
two strings while maintaining the order of characters.

Example:
Input:
s1     = abc
s2     = def
result = adbcef

Output:
true


Approach:
1. Traverse the result string character by character.
2. Maintain two pointers:
      i -> for s1
      j -> for s2
3. Compare current character of result with current character of s1.
4. If matched:
      move pointer i.
5. Else compare with current character of s2.
6. If matched:
      move pointer j.
7. If character matches neither:
      result is not a valid interleaving.
8. If traversal completes successfully:
      result is a valid interleaving.


Time Complexity  : O(n)
Space Complexity : O(1)

Where:
n = length of result string

*/


public class CheckValidShuffleOfTwoStrings {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string 1");
		String s1 = sc.nextLine();
		System.out.println("Enter string 2");
		String s2 = sc.nextLine();
		System.out.println("Enter result string ");
		String result = sc.nextLine();
		
		int i = 0 ;
		int j = 0;
		boolean valid = true;
		
		for(int k =0 ; k <result.length(); k++) {
			char ch = result.charAt(k);
			
			if(i<s1.length() && ch == s1.charAt(i)) {
				i++;
			}
			else if(j < s2.length() && ch == s2.charAt(j)) {
				j++;
			}
			else {
				valid = false;
				break;
			}
		}
		System.out.println(valid);
		sc.close();
	}

}
