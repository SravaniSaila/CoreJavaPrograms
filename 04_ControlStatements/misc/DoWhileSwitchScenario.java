package com.ControlStatementsTask;

import java.util.Scanner;

public class DoWhileSwitchScenario {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int orderagain;
		int result = 0;
		do {
			
			
			System.out.println("Restraunt menu");
			System.out.println("1.Pizaa 20rs");
			System.out.println("2.burger 30rs");
			System.out.println("3.momos 35rs");
			System.out.println("4.dosa 40rs");
			System.out.println("5.popcorn 30rs");
			
			System.out.println("Place order by enetring choice");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Ordered pizza");
				result += 20;
				break;
			case 2:
				System.out.println("Ordered burger");
				break;
			case 3:
				System.out.println("Ordered momos");
				result +=30;
				break;
			case 4:
				System.out.println("Ordered dosa");
				result += 35;
				break;
			case 5:
				System.out.println("Ordered popcorn");
				result +=40;
				break;
			default:
				System.out.println("Enter valid choice");
				result +=30;
			}
			
			System.out.println("enter 1 to order again:");
			orderagain = sc.nextInt();
			
			
		}while(orderagain == 1);
		
		sc.close();
	}

}
