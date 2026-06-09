package com.ArrayProgramsSearching;

import java.util.Scanner;

public class SqaureRoot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number");
		int n = sc.nextInt();

		int low = 1;
		int high = n;
		int index =0;
		
		while(low <= high) {
			int mid = low + (high- low) / 2;
			
			if(mid * mid == n) {
				index = mid;
				break;
			}
			if(mid * mid < n) {
				index = mid;
				low = mid + 1;
			}
			else {
				high= mid -1;
			}
		}
		
			System.out.println(index);
			sc.close();
	}

}
