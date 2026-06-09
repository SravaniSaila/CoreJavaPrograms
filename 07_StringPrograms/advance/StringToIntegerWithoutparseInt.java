package com.stringprograms.advance;

import java.util.Scanner;

public class StringToIntegerWithoutparseInt {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		  int num = 0;

	        for(int i = 0; i < s.length(); i++) {

	            num = num * 10 + (s.charAt(i) - '0');
	        }

	        System.out.println(num);
		sc.close();
	}

}
