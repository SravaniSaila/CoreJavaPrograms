package com.stringintermediateprograms;

import java.util.Scanner;

public class LastHighestFrequencyCharacter {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		int max = 1;
		char ch =' ';
		for(int i =0 ; i <s.length(); i++) {
			int count = 1;
			for(int j = i+1 ; j <s.length(); j++) {
				if(s.charAt(i) == s.charAt(j)) {
					count++;
					
				}
			}
			if(count >= max) {
				max = count;
				ch = s.charAt(i);
			}
		}
		System.out.println(max+":"+ch);
		sc.close();
	}

}
