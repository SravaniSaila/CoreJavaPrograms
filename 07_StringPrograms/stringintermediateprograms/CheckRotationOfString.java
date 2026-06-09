package com.stringintermediateprograms;

import java.util.Scanner;

class CheckRotationOfString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s1 = sc.nextLine();
		String s2 = sc.nextLine();
		
		String temp = s1+ s1;
		
		if(s1.length() == s2.length()) {
			
			if(temp.contains(s2)) {
				System.out.println("Rotation");
			}
			else {
				System.out.println("Not Rotation");
			}
		}else {
			System.out.println("Not Rotation");
		}
		
		
		sc.close();
	}

}
