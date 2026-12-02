package com.exponent.bankapplication.serviceimpl;
import java.util.Scanner;

import com.exponent.bankapplication.model.Account;
import com.exponent.bankapplication.model.Constant;
import com.exponent.bankapplication.service.RBI;
import com.exponent.bankapplication.validation.Validation;

public class SBIImpl implements RBI {

boolean isAccountCreated = false;
	
	Scanner sc = new Scanner(System.in);
	Account [] accounts=new Account[Constant.maxSize];
	Account ac = new Account();
	int accountCount=0;
	

	@Override
	public void createAccount() {
		System.out.println("Enter Number You Need To Create Account :");

		int n = sc.nextInt();
		sc.nextLine();

		if (n <= 0) {
			System.out.println("Please Enter Valid Number");
			return;
		}

		if (accountCount + n > Constant.maxSize) {
			System.out.println("You Can Create Only " + (Constant.maxSize - accountCount) + " More Account(s)");
			return;
		}

		for (int i = 0; i < n; i++) {

			Account ac = new Account();

			long accountNo = Validation.getAccountNumber();
			ac.setAccountNumber(accountNo);

			String name = Validation.name();
			ac.setName(name);

			String adharNumber = Validation.adharcardNumber();
			ac.setAdharCardNumber(adharNumber);

			String pancardNumber = Validation.pancardNumber();
			ac.setPancardNumber(pancardNumber);

			long contactNumber = Validation.getcontactNumber();
			ac.setContact(contactNumber);

			String email = Validation.email();
			ac.setEmail(email);

			double accountBalance = Validation.accountBalance();
			ac.setAccountBalance(accountBalance);

			accounts[accountCount] = ac;

			accountCount++;

			System.out.println();
			System.out.println("Your Account Number is : " + accountNo);
			System.out.println("Account Created Successfully......!!!");
			System.out.println();

			isAccountCreated = true;
		}
		
	}
	@Override
	public void showAccountDetails() {
		
		if (!isAccountCreated) {

			System.out.println("You need to create account first");
			return;
		}

		boolean flag = true;

		while (flag) {

			System.out.println();
			System.out.println("--------------------------");
			System.out.println("   BANK APPLICATION DATA  ");
			System.out.println("--------------------------");
			System.out.println();

			System.out.println("Enter Your Account Number :");

			long accountNumber = sc.nextLong();

			boolean acfound = false;

			for (int i = 0; i < accountCount; i++) {

				Account ac = accounts[i];

				if (ac != null && accountNumber == ac.getAccountNumber()) {

					System.out.println();
					{
						System.out.println("Account Number  : " + ac.getAccountNumber());
				        System.out.println("Name            : " + ac.getName());
				        System.out.println("Aadhar Number   : " + ac.getAdharCardNumber());
				        System.out.println("Contact         : " + ac.getContact());
				        System.out.println("Email           : " + ac.getEmail());
				        System.out.println("Account Balance : " + ac.getAccountBalance());
						
					}

					acfound = true;

					break;
				}
			}

			if (!acfound) {

				System.out.println("Invalid Account Number");
			}

			System.out.println();
			System.out.println("Do You Want To See Another Account Details ?");
			System.out.println("|----------------------------|");
			System.out.println("|1. Yes                      |");
			System.out.println("|----------------------------|");
			System.out.println("|2. No                       |");
			System.out.println("|----------------------------|");
			

			System.out.println("Enter Your Choice :");

			int choice = sc.nextInt();

			if (choice == 1) {

				flag = true;

			} else if (choice == 2 ) {

				flag = false;

			} else {

				System.out.println("Invalid Choice");
				System.out.println("Returning To Main Menu...");
				flag = false;
			}
		}

        
        
    }

	@Override
	public void showAccountBalance() {

		if (isAccountCreated) {

			System.out.println("Enter Your Account Number :");

			long enterAccountNumber = sc.nextLong();

			boolean acfound = false;

			for (int i = 0; i < accountCount; i++) {

				Account ac = accounts[i];

				if (ac != null && enterAccountNumber == ac.getAccountNumber()) {

					System.out.println("Account Number       : " + ac.getAccountNumber());

					System.out.println("Account Holder Name  : " + ac.getName());

					System.out.println("Account Balance      : " + ac.getAccountBalance());

					acfound = true;

					break;
				}
			}

			if (!acfound) {

				System.out.println("Invalid Account Number");
			}

		} else {

			System.out.println("You need to create account first");
		}
		
	}
	
	@Override
	public void withdrawMoney() {


		if (isAccountCreated) {

			System.out.println("Enter Your Account Number :");

			long enterAccountNumber = sc.nextLong();

			boolean acfound = false;

			for (int i = 0; i < accountCount; i++) {

				Account ac = accounts[i];

				if (ac != null && enterAccountNumber == ac.getAccountNumber()) {

					System.out.println("Enter Amount To Withdraw :");

					double amount = sc.nextDouble();

					if (amount > 0 && amount <= ac.getAccountBalance()) {

						double newBalance = ac.getAccountBalance() - amount;

						ac.setAccountBalance(newBalance);

						System.out.println("Amount Withdraw Successfully");

						System.out.println("Remaining Balance : " + newBalance);

					} else {

						System.out.println("Insufficient Balance or Invalid Amount");
					}

					acfound = true;

					break;
				}
			}

			if (!acfound) {

				System.out.println("Invalid Account Number");
			}

		} else {

			System.out.println("You need to create account first");
		}
		
	}
	
	@Override
	public void depositMoney() {

		if (isAccountCreated) {

			System.out.println("Enter Your Account Number :");

			long enterAccountNumber = sc.nextLong();

			boolean acfound = false;

			for (int i = 0; i < accountCount; i++) {

				Account ac = accounts[i];

				if (ac != null && enterAccountNumber == ac.getAccountNumber()) {

					System.out.println("Enter Amount To Deposit :");

					double amount = sc.nextDouble();

					if (amount > 0) {

						double newBalance = ac.getAccountBalance() + amount;

						ac.setAccountBalance(newBalance);

						System.out.println("Amount Deposited Successfully");

						System.out.println("Updated Balance : " + newBalance);

					} else {

						System.out.println("Invalid Deposit Amount");
					}

					acfound = true;

					break;
				}
			}

			if (!acfound) {

				System.out.println("Invalid Account Number");
			}

		} else {

			System.out.println("You need to create account first");
		}

		
	}
	
	@Override
	public void updateAccountDetails() {
		if (isAccountCreated) {
			System.out.println("Enter Your Acc No");
			double enteredaccno = sc.nextDouble();
			boolean acfound = false;
			for (Account ac : accounts) {
				if (ac != null && enteredaccno == ac.getAccountNumber()) {
					System.out.println("Which field you want to Update");
					System.out.println("__________________________");
					System.out.println("|1| Name                 |");
					System.out.println("|2| Email Id             |");
					System.out.println("|3| Contact number       |");
					System.out.println("|_|______________________|");
					System.out.println(" Please Enter your Choice ");
					int ch = sc.nextInt();
					switch (ch) {
					case 1:
						System.out.println("Enter new name");
						ac.setName(sc.next());
						System.out.println("Name updated succesfully");
						break;
					case 2:
						System.out.println("Enter new Email Id");
						ac.setEmail(sc.next());
						System.out.println("Email Id updated succesfully");
						break;
					case 3:
						//System.out.println("Enter new Contact No");
						ac.setContact(Validation.getcontactNumber());
						System.out.println("Contact no updated succesfully");
						break;

					}
		
				}
			}
		}
	}
}
