package com.ArrayProgramsSearching;

import java.util.Scanner;

public class MissingNumberSortedArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) {
			arr[i]= sc.nextInt();
		}
		
		int low = 0;
		int high = arr.length;
		int index = -1;
		
		while(low <= high) {
			int mid = low +(high - low)/2;
			if(arr[mid]==mid +1) {
				low = mid + 1;
			}
			else {
				index = mid + 1;
				high = mid -1;
			}
		}
		System.out.println("Missing number is"+index);
		sc.close();
	}

}
