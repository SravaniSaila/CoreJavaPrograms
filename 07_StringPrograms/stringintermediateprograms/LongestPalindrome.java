package com.stringintermediateprograms;

import java.util.Scanner;

public class LongestPalindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		String[] arr = s.split(" ");
		String longest = arr[0];
		for(int i=0 ; i <arr.length ; i++) {
			String rev="";
			for(int j = arr[i].length()-1; j>=0 ; j--) {
				rev += arr[i].charAt(j);
			}
			if(rev.equals(arr[i]) && arr[i].length()>longest.length()) {
				longest = arr[i];
			}
		}
		System.out.println(longest);
		sc.close();
	}

}
