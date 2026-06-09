package com.stringprograms.advance;

import java.util.Scanner;

public class MinimumFrontDeletionPalindromeTwoPointer {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string");
		String s= sc.nextLine();
		
		int count=0;
		while(!palindrome(s)) {
			s=s.substring(1);
			count++;
		}
		System.out.println(s);
		System.out.println(count);
		sc.close();
		
	}

	private static boolean palindrome(String s) {
		int i=0 ;
		int j = s.length()-1;
		while(i<j) {
			if(s.charAt(i)!=s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		return true;
	}

}
