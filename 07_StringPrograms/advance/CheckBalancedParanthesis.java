package com.stringprograms.advance;

import java.util.Scanner;

class CheckBalancedParanthesis {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string with only paranthesis");
		String s = sc.nextLine();
		
		boolean valid = true;
		int count = 0;
		for(int i=0 ; i <s.length(); i++) {
			if(s.charAt(i)=='(') {
				count++;
			}else {
				count--;
			}
			if(count<0) {
				valid = false;
			}
		}
		if(count != 0) {
			valid= false;
		}
		System.out.println(valid);
		sc.close();
	}

}
