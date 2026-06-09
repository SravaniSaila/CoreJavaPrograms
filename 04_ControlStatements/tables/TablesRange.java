package com.task;

import java.util.Scanner;

public class TablesRange {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		
		for(int k=1; k<= n;k++) {
		for(int i = 1; i <= 10; i++) {
			System.out.println(k +" * "+ i +" = "+ k * i);
		}
		}  
		
		sc.close();

	}
}

