package com.stringprograms;

import java.util.Scanner;

public class UpperCaseCount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		
		int count = 0;
		
		for(int i=0 ; i<s.length();i++) {
			char ch = s.charAt(i);
			
			if(ch >= 'A' && ch <= 'Z') {
				count++;
			}
		}
		
		System.out.println("String "+s + " conatins "+ count + " UpperCase letters");
		
		sc.close();
	}

}
