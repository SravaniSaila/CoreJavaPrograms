package com.stringprograms;

import java.util.Scanner;

public class StringWithOnlyDigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		
		boolean flag = true;
		for(int i=0 ;i < s.length() ;i++) {
			
			char ch = s.charAt(i);
			if(ch > '9' || ch < '0') {
				flag = false;
				break;
			}
			
		}
		if(flag) {
			System.out.println("Only digits");
		}
		else {
			System.out.println("Not only digits ");
		}
		
		sc.close();
	}

}
