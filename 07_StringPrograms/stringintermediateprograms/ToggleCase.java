package com.stringintermediateprograms;

import java.util.Scanner;

public class ToggleCase {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		
		String result ="";
		for(int i =0 ; i< s.length() ; i++) {
			char ch = s.charAt(i);
			if(ch >='a' && ch <= 'z') {
				result += (char) (ch-32);
			}
			if(ch >='A' && ch <= 'Z') {
				result += (char) (ch+32);
			}
		}
		System.out.println(result);
		sc.close();
	}

}
