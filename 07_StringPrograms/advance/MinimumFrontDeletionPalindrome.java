package com.stringprograms.advance;

import java.util.Scanner;

public class MinimumFrontDeletionPalindrome {
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
	
		int count =0;
		while(!palindrome(s)) {
			s=s.substring(1);
			count++;
		}
		System.out.println(count);
		sc.close();
	}

	private static boolean palindrome(String s) {
		String rev ="";
		boolean palindrome= false;
		for(int i =s.length()-1 ; i>=0 ; i--) {
			char ch = s.charAt(i);
			rev+=ch;
		}
		if(s.equals(rev)) {
			palindrome = true;
		}
		return palindrome;
	}

}
