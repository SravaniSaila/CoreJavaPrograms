package com.ControlStatementsTask2;

import java.util.Scanner;

public class AutomorphicNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int temp =n;
		int square = n * n;
		int nofdigits = 0; 
		for(int i = 1; i<= n ; i++) {
			n /= 10;
			nofdigits++;
		}
		int value = 1; 
		for(int i = 1; i<=nofdigits ; i++) {
			value = value * 10;
		}
		if(value == temp) System.out.println(temp + "is automorphic number");
		else {
			System.out.println(temp +" is not an automorphic number");
		}
		sc.close(); 
	}
}
