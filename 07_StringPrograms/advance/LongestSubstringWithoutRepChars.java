package com.stringprograms.advance;

import java.util.Scanner;
/*

Problem Statement:
Find the longest substring without repeating characters.

Example:
Input  : abcabcbb
Output : abc
Length : 3


Approach:
1. Start from every character of the string.
2. Create a temporary substring.
3. Expand the substring character by character.
4. Check whether current character already exists in substring.
5. If duplicate found:
      stop current substring.
6. Else:
      add character to substring.
7. Compare current substring length with longest substring.
8. Store the maximum length substring.


Time Complexity  : O(n^3)
Space Complexity : O(n)

*/

public class LongestSubstringWithoutRepChars {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		
		String longest ="";
		for(int i=0 ; i<s.length() ; i++) {
			String temp="";
			for(int j=i ; j<s.length() ; j++) {
				char ch = s.charAt(j);
				if(temp.indexOf(ch)!= -1) {
					break;
				}
				
				temp+=ch;
				if(temp.length() > longest.length()) {
					longest = temp;
				}
			}
		}
		System.out.println(longest);
		System.out.println(longest.length());
		
		sc.close();
	}
}