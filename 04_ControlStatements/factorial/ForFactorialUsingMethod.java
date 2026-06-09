package com.iterativestatements;

import java.util.Scanner;

public class ForFactorialUsingMethod {
	public static int getFact(int number) {
		if(number >= 0) {
			int fact = 1;
			for(int i = 1; i <= number ; i++) {
				fact = fact * i ;
				
			}
			return fact;
			}
			else {
				return -1;
			}
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number:");
		int number = sc.nextInt();
		
		int result = getFact(number);
		
		if(result != -1) {
			System.out.println("Factorial is "+result);
		}
		else {
			System.out.println("Please enetr positive number");
		}
		
		sc.close();
	
	}

}
