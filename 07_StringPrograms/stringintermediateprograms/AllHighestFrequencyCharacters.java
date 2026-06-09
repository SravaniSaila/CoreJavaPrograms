package com.stringintermediateprograms;

import java.util.Scanner;

public class AllHighestFrequencyCharacters {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		
		//calculating highest frequency
		int max = 1;
		for(int i = 0  ; i<s.length(); i++) {
			int count = 1;
			for(int j = i+1 ; j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					count++;
				}
			}
			if(count> max) {
				max =count;
				
			}
		}
		
		for(int i = 0; i < s.length(); i++) {

            int count = 0;

            for(int j = 0; j < s.length(); j++) {

                if(s.charAt(i) == s.charAt(j)) {
                    count++;
                }
            }

            if(count == max && s.indexOf(s.charAt(i)) == i) {
                System.out.println(s.charAt(i));
            }
        }
		sc.close();
	}

}
