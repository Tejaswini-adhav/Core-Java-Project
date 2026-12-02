package com.exponent.bankapplication.controller;

import java.util.Scanner;

import com.exponent.bankapplication.service.RBI;
import com.exponent.bankapplication.serviceimpl.SBIImpl;

public class AdminController {

public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("              WELCOME TO SBI BANK                   ");
		System.out.println();
		boolean flag=true;
		RBI rbi=new SBIImpl();
		
		
		
		while(flag)
		{
			System.out.println("|===================================================|");
			System.out.println("|            1. Create new Account                  |");
			System.out.println("|===================================================|");
			System.out.println("|            2. Show Account Details                |");
			System.out.println("|===================================================|");
			System.out.println("|            3. Show Account Balance                |");
			System.out.println("|===================================================|");
			System.out.println("|            4. Deposit Money                       |");
			System.out.println("|===================================================|");
			System.out.println("|            5. Withdraw Money                      |");
			System.out.println("|===================================================|");
			System.out.println("|            6. Update Account Details              |");
			System.out.println("|===================================================|");
			System.out.println("|            7. Exit                                |");
			System.out.println("|===================================================|");
			
			System.out.print("Enter your choice from above options: ");
			int choice=sc.nextInt();
			System.out.println();
			
			switch(choice)
			{
			case 1:
				rbi.createAccount();
				break;
				
			case 2:
				rbi.showAccountDetails();
				break;
				
			case 3:
				rbi.showAccountBalance();
				break;
				
			case 4:
				rbi.depositMoney();
				break;
				
			case 5:
				rbi.withdrawMoney();
				break;
				
			case 6:
				rbi.updateAccountDetails();
				break;
				
			case 7:
				flag=false;
				break;
				
			default:
				System.out.println("You entered wrong input....! Please enter valid input.");
				System.out.println();
				break;
			}
		}
		System.out.println("Thank You. Please visit Again.");
		sc.close();
	}
}
