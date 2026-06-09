package com.stringintermediateprograms;

import java.util.Scanner;

public class SmallestWordInString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		
		String[] arr = s.split(" ");
		
		String smallest = arr[0];
		for(int i = 1 ; i<arr.length;i++) {
			if(arr[i].length() < smallest.length()) {
				smallest = arr[i];
			}
		}
		System.out.println(smallest);
		sc.close();
	}

}
