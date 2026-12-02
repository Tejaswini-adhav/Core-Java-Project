package com.exponent.bankapplication.model;

public class Account {

		
		private long accountNumber;
		private String name;
		private String adharCardNumber;
		private String pancardNumber;
		private long contact;
		private String email;
		private double accountBalance;
		
		public long getAccountNumber() {
			return accountNumber;
		}
		public void setAccountNumber(long accountNumber) {
			this.accountNumber = accountNumber;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getAdharCardNumber() {
			return adharCardNumber;
		}
		public void setAdharCardNumber(String adharCardNumber) {
			this.adharCardNumber = adharCardNumber;
		}
		public String getPancardNumber() {
			return pancardNumber;
		}
		public void setPancardNumber(String pancardNumber) {
			this.pancardNumber = pancardNumber;
		}
		public long getContact() {
			return contact;
		}
		public void setContact(long contact) {
			this.contact = contact;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public double getAccountBalance() {
			return accountBalance;
		}
		public void setAccountBalance(double accountBalance) {
			this.accountBalance = accountBalance;
		}
		
		@Override
		public String toString() {
			return "Account [Account Number=" + accountNumber + ", Name=" + name + ", Aadhar Card Number=" + adharCardNumber
					+ ", Pan Card Number=" + pancardNumber + ", Contact=" + contact + ", Email=" + email + ", Account Balance="
					+ accountBalance+ "]";
		}

	
}
