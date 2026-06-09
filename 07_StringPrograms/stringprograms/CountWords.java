package com.stringprograms;

import java.util.Scanner;

public class CountWords {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		
		String[] arr = s.split(" ");
		
		System.out.println(arr.length);
		
		sc.close();
	}

}
