package com.ControlStatementsTask;

import java.util.Scanner;

public class NthLargestPrime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		
		System.out.println("N value");
		int n = sc.nextInt();
		
		int primescount = 0;
		for(int i = num ; i >= 1 ; i--) {
			int count = 0;
			for(int j = 1 ; j <= i ; j++) {
				if(i % j == 0) {
					count++;
				}
			}
			
			if(count == 2) primescount++;
			
			if(primescount == n) {
				System.out.print(i);
			}
		}
		sc.close();
	}
}
