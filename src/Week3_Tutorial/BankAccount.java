package Week3_Tutorial;

import java.util.Scanner;

public class BankAccount {

	private String accountNumber;
	private double balance;

	// getter
	public String getAccountNumber() {
		return accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	// setter
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setBalance(double balance) {
		if (balance >= 0) {
			this.balance = balance;
		}
	}

	// deposit money
	public void deposit(double amount) {
		if (amount > 0) {
			balance = balance + amount;
		}
	}

	// withdraw money
	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance = balance - amount;
		} else {
			System.out.println("Cannot withdraw. Not enough balance.");
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		BankAccount ac1 = new BankAccount();
		ac1.setAccountNumber("1234");
		
		// Deposit Money
		System.out.print("Enter an amount to deposit: ");
		double amt = scanner.nextDouble();
		ac1.setBalance(amt);
		System.out.println("Amount deposited to " + ac1.getAccountNumber());
		
		// Withdraw Money
		System.out.print("Enter an amount to withdraw: ");
		amt = scanner.nextDouble();
		System.out.print("Now Balance for AC/NO: " + ac1.getAccountNumber() + " is " + ac1.getBalance());
		
		scanner.close();
	}
}