package com.iterativestatements;

import java.util.Scanner;

public class WhileLoopExample {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		
		while(true) {
			System.out.println("Hello student");
			System.out.println("How are you?");
			System.out.println("Enter yor name to get wishes");
			System.out.println("Enter EXIT to exit from the program");
			
			String message = obj.nextLine();
			
			if(message.equals("EXIT")) {
				break;
			}
			else {
				System.out.println("Hello "+ message + " Good Morning!");
			}
		}
		obj.close();
		
	}

}
