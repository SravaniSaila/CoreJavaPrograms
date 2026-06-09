package com.stringintermediateprograms;

import java.util.Scanner;

public class SeperateAlpDigSC {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		
		String alpha ="";
		String digi ="";
		String schars="";
		for(int i =0 ; i< s.length() ; i++) {
			char ch = s.charAt(i);
			if(ch >='a' && ch <= 'z' || ch >='A' && ch <= 'Z' ) {
				alpha += ch;
			}
			else if(ch >='0' && ch <= '9' ) {
				digi += ch;
			}
			else {
				schars += ch;
			}
			
			
		}
		System.out.println("Aplhabets          : "+alpha);
		System.out.println("Digits             : "+digi);
		System.out.println("Special Characters : "+schars);
		sc.close();
	}

}
