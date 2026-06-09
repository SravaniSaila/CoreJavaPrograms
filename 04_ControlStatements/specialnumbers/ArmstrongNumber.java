package com.cdgn.service;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = obj.nextInt();
		int temp = n; //temporary variable to store n value
		int count = 0;
		while(n > 0) {
			n /= 10;
			count++;
		}
		n = temp;
		int sum = 0;
		while(n > 0) {
			int rem = n%10;
			int power =1;
			for(int i=1; i<=count;i++) {
				power *= rem;
			}
			sum += power;
			n /=10;
		}
		n = temp;
		
		if(n == sum) System.out.println(n + " is an armstrong number");
		
		else System.out.println(n  +" is not an armstrong number");
		obj.close();
	}
}
