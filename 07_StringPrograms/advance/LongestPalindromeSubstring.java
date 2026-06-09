package com.stringprograms.advance;

import java.util.Scanner;

public class LongestPalindromeSubstring {
	
	public static boolean palindrome(String s) {
		int i = 0 ;
		int j = s.length()-1;
		while(i<j) {
			if(s.charAt(i)!=s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		return true;
		
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String");
        String s = sc.nextLine();

        String longest = "";
        for(int i=0; i<s.length(); i++) {

            for(int j=i+1; j<=s.length(); j++) {

                String sub = s.substring(i, j);
                if(palindrome(sub) && sub.length()>longest.length()){
                	longest= sub;
                }
            }
        }
        System.out.println(longest);
        sc.close();
	}

}
