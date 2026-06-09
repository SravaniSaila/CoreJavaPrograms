package com.stringintermediateprograms;

import java.util.Scanner;

public class WordsStringwithVowelCount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		s = s.toLowerCase();
		String[] arr = s.split(" ");
		int count=0;
		for(int i = 0 ; i < arr.length ; i++) {
			
			char ch = Character.toLowerCase((arr[i].charAt(0)));
			
			if(ch =='a' || ch =='e' || ch =='i' || ch =='o' || ch =='u') {
				count++;
			}
			
		}	
		System.out.println(count);
		
		sc.close();
	}

}
