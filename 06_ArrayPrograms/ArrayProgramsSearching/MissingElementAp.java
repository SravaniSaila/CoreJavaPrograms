package com.ArrayProgramsSearching;

import java.util.Scanner;

public class MissingElementAp {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter array size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]= sc.nextInt();
		}
		
		int dif =(arr[arr.length-1] - arr[0])/arr.length;
		int missing = -1;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i+1] - arr[i] != dif) {
				missing = arr[i] + dif;
				break;
			}
		}
		System.out.println("Mising number"+missing);
		sc.close();
	}

}
