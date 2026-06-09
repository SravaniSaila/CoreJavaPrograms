package com.iterativestatements;
import java.util.Scanner;
public class FibonacciSeries {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter range");
		int range = sc.nextInt();
		
		int first = 0 ;
		int second = 1;
		System.out.println(first + " "+second+ " ");
		
		for(int i=1;i<=range; i++) {
			int next = first + second;
			System.out.println(next + " ");
		}
		sc.close();
	}

}
