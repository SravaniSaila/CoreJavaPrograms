package com.ControlStatementsTask;
import java.util.Scanner;
public class PrimeNumber {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		int n = obj.nextInt();
		int count = 0;
		for(int i = 1; i <= n ; i++) {
			if(n % i == 0) {
				count++;
			}
		}
		if(count > 2 || n == 1) {
			System.out.println("Not prime number");
		}
		else {
			System.out.println("Prime number");
		}
		obj.close();
	}
}
