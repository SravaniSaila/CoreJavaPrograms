 package com.ControlStatementsTask;

import java.util.Scanner;

public class ThirdLargestPrime {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number");
	int n = sc.nextInt();
	int primescount = 0;
	
		for(int i = n ; i >=1 ; i--) {
			int count = 0;
			for(int j = 1; j <= i ; j++) {
				if(i % j == 0) {
					count++;
				}
			}
			
			if(count == 2) primescount++;
			
			if(primescount == 3) {
				System.out.println("third largest prime is :" + i);
				break;
			}
		}
		sc.close();
		
	}
	
}
