package com.ArrayProgramsSearching;

import java.util.Scanner;

public class FloorElementInArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int n = sc.nextInt();

		int[] arr = new int[n];

		System.out.println("Enter array elements");

		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter target element");
		int target = sc.nextInt();
		int low = 0 ;
		int high = arr.length - 1;
		int ans = -1;
		while(low <= high) {
			int mid = low + ( high - low)/2;
			if(arr[mid]<=target) {
				ans = arr[mid];
				low = mid + 1;
			}
			else {
				high = mid -1;
			}
		}
		System.out.println(ans);
		sc.close();
	}

}
