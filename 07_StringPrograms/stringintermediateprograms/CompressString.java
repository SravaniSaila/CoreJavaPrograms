package com.stringintermediateprograms;

import java.util.Scanner;

/*

Problem Statement:
Compress the given string by counting consecutive repeated characters.

Example:
Input  : aaabbcc
Output : a3b2c2


Approach:
1. Take a string input from the user.
2. Initialize count = 1.
3. Traverse the string character by character.
4. Compare current character with next character.
5. If both are same:
      increment count.
6. Else:
      append character and count to result.
      reset count to 1.
7. Finally append the last character and count.


Time Complexity  : O(n)
Space Complexity : O(n)

*/

public class CompressString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		String result="";
		int count=1;
		for(int i =0 ; i <s.length() ; i++) {
			if(s.charAt(i) == s.charAt(i+1)) {
				count++;
			}
			else {
				result = result + s.charAt(i) + count;
				count = 1;
			}
		}
		
		result = result + s.charAt(s.length()-1)+ count;
		System.out.println("result");
		sc.close();
	}

}
