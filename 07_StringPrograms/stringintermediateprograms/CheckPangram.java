package com.stringintermediateprograms;

import java.util.Scanner;

public class CheckPangram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		s = s.toLowerCase();
		boolean pangram= true;
		for(char ch ='a'; ch <='z';ch++) {
			if(s.indexOf(ch)==-1) {
				pangram = false;
				break;
			}
		}
		if(pangram) {
			System.out.println("Pangram");
		}else {
			System.out.println("notpangram");
		}
		sc.close();
	}

}
