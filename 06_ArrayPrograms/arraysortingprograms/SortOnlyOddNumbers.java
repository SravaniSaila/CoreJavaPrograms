package com.arraysortingprograms;

import java.util.Scanner;

public class SortOnlyOddNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];

		System.out.println("Enter array elements in sorted order");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		for(int i= 0 ; i< arr.length - 1 ; i++) {
			for(int j = i + 1; j< arr.length ; j++) {
				if(arr[i] % 2==1 && arr[j] %2 ==1 && arr[i] > arr[j]) {
					int temp =arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		System.out.println("Sorted array");
		for(int x : arr) {
			System.out.print(x + " ");
		}
		sc.close();
	}

}
