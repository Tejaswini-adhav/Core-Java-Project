package com.exponent.bankapplication.serviceimpl;
import java.util.Scanner;

import com.exponent.bankapplication.model.Account;
import com.exponent.bankapplication.service.RBI;
import com.exponent.bankapplication.validation.Validation;

public class SBIImpl implements RBI {

boolean isAccountCreated = false;
	
	Scanner sc = new Scanner(System.in);
	Account ac = new Account();
	
	@Override
	public void createAccount() {

			System.out.println("Enter number of account details you need to create: ");
			int n=sc.nextInt();
			for(int i=0;i<n;i++)
			{
				
				long accountNo=Validation.getAccountNumber();
				ac.setAccountBalance(accountNo);
				
				String name=Validation.name();
				ac.setName(name);
				
				String adharCardNumber=Validation.adharcardNumber();
				ac.setAdharCardNumber(adharCardNumber);
				
				long contactNumber=Validation.getcontactNumber();
				ac.setContact(contactNumber);
				
				String email=Validation.email();
				ac.setEmail(email);
				
				double countBalance=Validation.accountBalance();
				ac.setAccountBalance(countBalance);
				
				
				System.out.println("Your Account Number is: "+accountNo);
				
				isAccountCreated=true;
				
				System.out.println("Account created Successfully..!");
				System.out.println();
				
		
		isAccountCreated = true;
		
	    System.out.println("Account Create Successfully......!!!");
	    System.out.println();
	}
	}

	@Override
	public void showAccountDetails() {
//		System.out.println("--------------------------");
//		System.out.println("   BANK APPLICATION DATA  ");
//		System.out.println("--------------------------");
//		System.out.println();
		
		System.out.println("Enter Your Account Number:");
		long accountNumber = sc.nextLong();
		if(accountNumber == ac.getAccountNumber())
		{
//			System.out.println("|------------|--------------|------------------|-----------|---------------|---------------|----------------|");
//			System.out.println("|  Account No|    Name      | Adharcard Number |  PanCard  | Contact Number|    Email      | Account Balance|");
//			System.out.println("|------------|--------------|------------------|-----------|---------------|---------------|----------------|");
//			System.out.println("|"+ac.getAccountNumber()+" "+"|"+ac.getName()+" "+"|"+ac.getAdharCardNumber()+"      "+"|"+ac.getPancardNumber()+"  "+"|"+ac.getContact()+"     "+"|"+ac.getEmail()+""+"|"+ac.getAccountBalance()+"         "+"|");
//			System.out.println("|------------|--------------|------------------|-----------|---------------|---------------|----------------|");
			
			System.out.println("ACCOUNT NUMBER:         "+ac.getAccountNumber());
			System.out.println("ACCOUNT HOLDER NAME:    "+ac.getName());
			System.out.println("AADHAR CARD NUMBER:     "+ac.getAdharCardNumber());
			System.out.println("PAN CARD NUMBER:        "+ac.getPancardNumber());
			System.out.println("CONTACT NUMBER:         "+ac.getContact());
			System.out.println("EMAIL:                  "+ac.getEmail());
			System.out.println("ACCOUNT BALANCE:        "+ac.getAccountBalance());	
		}
		else
		{
			System.out.println("Account Doesn't Exit !!!!!");
		}
		
	}
	

	@Override
	public void showAccountBalance() {
		System.out.println("Enter Your Account Number :");
		long accountNumber = sc.nextLong();
		if(accountNumber == ac.getAccountNumber())
		{
			System.out.println("Current Account Balance :"+ac.getAccountBalance());
		}
		else
		{
			System.out.println("Account Doesn't Exit !!!!!");
		}
	}

	@Override
	public void depositMoney() {
		
		if(isAccountCreated) {
		System.out.println("Enter Amount You Want to Deposit : ");
		 double depositMoney = sc.nextDouble();
		double updatedBalance = ac.getAccountBalance() + depositMoney;
		ac.setAccountBalance(updatedBalance);	
		System.out.println("Deposite Amount:"+depositMoney);
		System.out.println("Updated Amount:"+updatedBalance);
		
		}else {
			System.out.println("you need to create account...!");
			createAccount();
		}
	}

	@Override
	public void withdrawMoney() {
		if(isAccountCreated) {
		System.out.println("Enter Amount You Want to Withdreaw : ");
		double withdrawMoney = sc.nextDouble();
		double updatedBalance = ac.getAccountBalance() - withdrawMoney;
		ac.setAccountBalance(updatedBalance);	
		System.out.println("Withdraw Amount:"+withdrawMoney);
		System.out.println("Updated Amount:"+updatedBalance);
		}else {
			System.out.println("you need to create account...!");
			createAccount();
		}
	}


	



	@Override
	public void updateAccountDetails() {
		boolean flag=true;
		while(flag)
		{
			System.out.println("|===========================================|");
			System.out.println("|            1. Change Name                 |");
			System.out.println("|===========================================|");
			System.out.println("|            2. Change Contact Number       |");
			System.out.println("|===========================================|");
			System.out.println("|            3. Change Email Id             |");
			System.out.println("|===========================================|");
			System.out.println("|            4. Exit                        |");
			System.out.println("|===========================================|");
			
		System.out.println("Enter your Choice from above:");
		int ch = sc.nextInt();
		
		switch(ch)
		{
		case 1:
			System.out.println("Enter Your Change Name :");
			ac.setName(sc.next());
			break;
			
		case 2:
			System.out.println("Enter Your Change Contact Number :");
			ac.setContact(sc.nextLong());
			break;
			
		case 3:
			System.out.println("Enter Your Change Email Address :");
			ac.setEmail((sc.next()));
			break;
			
		case 4:
			System.out.println("Updation completed");
			flag=false;
			break;
			
		default:
			System.out.println("Your Choice is Wrong Please Correct Your Choice From 1 to 2");
			break;
		}
		}
		//sc.close();
		
	}
}
