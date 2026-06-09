package com.ArrayProgramsSearching;

import java.util.Scanner;

public class UpperBound {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];

		System.out.println("Enter array elements in sorted order");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter key element");
		int key = sc.nextInt();
		
		int low =0 ;
		int high = arr.length - 1;
		int ans = arr.length;
		
		while(low <= high) {
			int mid = low + ( high - low) / 2;
			if(arr[mid] > key) {
				ans = mid;
				high = mid -1;
				break;
			}
			else {
				low = mid + 1;
			}
		}
		System.out.println("Lower bound"+ ans);
		sc.close();
	}

}
