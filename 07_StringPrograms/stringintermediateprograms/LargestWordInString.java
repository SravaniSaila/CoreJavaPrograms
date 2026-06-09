package com.stringintermediateprograms;

import java.util.Scanner;

public class LargestWordInString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		
		String[] arr = s.split(" ");
		
		String largest = arr[0];
		
		for(int i = 1 ; i<arr.length ; i++) {
			if(arr[i].length() > largest.length()) {
				largest = arr[i];
			}
		}
		System.out.println(largest);
		
		sc.close();
	}

}
