package com.stringprograms.advance;

import java.util.Scanner;

public class CheckIsomorphicStrings {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First String");
        String s1 = sc.nextLine();

        System.out.println("Enter Second String");
        String s2 = sc.nextLine();

        if(s1.length() != s2.length()) {
            System.out.println(false);
            return;
        }

        boolean flag = true;

        for(int i = 0; i < s1.length(); i++) {

            for(int j = i + 1; j < s1.length(); j++) {

                if((s1.charAt(i) == s1.charAt(j) &&
                   s2.charAt(i) != s2.charAt(j)) ||

                   (s1.charAt(i) != s1.charAt(j) &&
                   s2.charAt(i) == s2.charAt(j))) {

                    flag = false;
                    break;
                }
            }

            if(!flag) {
                break;
            }
        }

        System.out.println(flag);

        sc.close();
    }
}