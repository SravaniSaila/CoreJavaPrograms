package com.stringprograms.advance;

import java.util.Scanner;
/*

Problem Statement:
Remove all adjacent duplicate characters from the string.

Example:
Input  : abbaca
Output : ca


Approach:
1. Traverse the string character by character.
2. Use StringBuilder as a stack.
3. Compare current character with last character of StringBuilder.
4. If both are same:
      remove last character.
5. Else:
      append current character.
6. Continue until all characters are processed.
7. Finally remaining string will be answer.


Time Complexity  : O(n)
Space Complexity : O(n)

Where:
n = length of string

*/
public class RemoveAdjacentDuplicates {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string");
		String s = sc.nextLine();
		
		StringBuilder sb = new StringBuilder();
		
		for(int i =0 ; i<s.length();i++) {
			char ch = s.charAt(i);
			int len = sb.length();
			if(len >0 && ch == sb.charAt(len - 1)) {
				sb.deleteCharAt(len-1);
			}
			else {
				sb.append(ch);
			}
		}
		System.out.println(sb);
		
		sc.close();
	}

}
