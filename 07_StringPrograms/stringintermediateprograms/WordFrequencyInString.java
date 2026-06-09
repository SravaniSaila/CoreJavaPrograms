package com.stringintermediateprograms;

import java.util.Scanner;

public class WordFrequencyInString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		
		String[] arr = s.split(" ");
		for(int i = 0 ; i<arr.length ; i++) {
			int count = 1;
			if(arr[i].equals("visited")) {
				continue;
			}
			for(int j = i + 1 ; j <arr.length ; j++) {
				
				if(arr[i].equals(arr[j])) {
					count++;
					arr[j] = "visited";
				}
				
			}
			System.out.println(arr[i] + ":"+ count);
		}
		sc.close();
	}

}
