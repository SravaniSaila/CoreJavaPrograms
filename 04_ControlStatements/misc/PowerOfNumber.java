package com.ControlStatementsTask;

import java.util.Scanner;

public class PowerOfNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the base value:");
		int base = sc.nextInt();
		System.out.print("Enter the exponent value:");
		int exp = sc.nextInt();
		int res = 1;
		for(int i = 1 ; i <= exp; i++) {
			res = res * base;
		}
		System.out.println(res);
		sc.close();
	}

}
