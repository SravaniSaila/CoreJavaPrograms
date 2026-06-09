package com.task;

import java.util.Scanner;

public class productOfNums {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int prod = 1;
		for(int i = 1; i <= n; i++) {
			prod *= i;
		}
		System.out.println("Product of "+ n + " numbers is "+prod);
		sc.close();
	}

}
