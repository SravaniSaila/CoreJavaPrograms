package com.stringprograms.advance;

import java.util.Scanner;

public class CountSubstrings {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String");
        String s = sc.nextLine();

        int n = s.length();

        int total = n * (n + 1) / 2;

        System.out.println(total);
        sc.close();
    }

}
