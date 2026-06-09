package com.stringprograms;

import java.util.Scanner;

public class PalindromTwoPointer {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		
		int i =0;
		int j = s.length()-1;
		boolean palindrome= true;
		while(i <j) {
			if(s.charAt(i)!=s.charAt(j)) {
				palindrome = false;
				break;
			}
			i++;
			j--;
		}
		if(palindrome) System.out.println("palindrome");
		else System.out.println("Not palindrome");
		sc.close();
		
	}

}
