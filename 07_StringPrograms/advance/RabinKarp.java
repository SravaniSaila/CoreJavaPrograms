package com.stringprograms.advance;

import java.util.Scanner;

public class RabinKarp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String");
        String s = sc.nextLine();
        System.out.println("Enter patttern");
        String p = sc.nextLine();
        
        for(int i = 0 ; i < (s.length()-p.length()); i++) {
        		String sub = s.substring(i, i+p.length());
        		if(sub.equals(p)) {
        			System.out.println("Pattern found at :"+i);
        		}
        }
        
        sc.close();
	}

}
