/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class a {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		// BankAccount x = new BankAccount();
		// BankAccount y = new BankAccount("Jimmy");
		// BankAccount z = new BankAccount("Bob",5000,true);
		// BankAccount f = new BankAccount("Sidney",6000,false);
		System.out.println("Welcome to the Poole ATM!");
		System.out.println("We're going to create a bank account! What info do we know?");
		System.out.println("1 - Nothing");
		System.out.println("2 - Owner");
		System.out.println("3 - Owner and Initial Deposit");
		int choice = sc.nextInt();
		if (choice == 1)
		{
			BankAccount x = new BankAccount();
			System.out.println("\nAccount successfully created!");
			System.out.println("\n--- Account Info ---");
			x.displayAccountInfo();
			System.out.println("\nWould you like to check your balance of this account? (yes/no)");
			sc.nextLine();
			String choice2 = sc.nextLine();
			if (choice2.equals("yes"))
			{
				x.checkBalance();
				System.out.println("\nThank you for coming to the Poole ATM!");
			}
			else if (choice2.equals("no"))
			{
				System.out.println("Great! No balance checked.");
				System.out.println("\nThank you for coming to the Poole ATM!");
			}
			else
			{
				System.out.println("You don't like to listen to instructions :P");
				System.out.println("\nThank you for coming to the Poole ATM!");
			}
		}
		else if (choice == 2)
		{
			System.out.println("\nWhat is the name of the owner of this bank account?");
			sc.nextLine();
			String owner = sc.nextLine();
			BankAccount x = new BankAccount(owner);
			System.out.println("\n--- Account Info ---");
			x.displayAccountInfo();
			System.out.println("\nWould you like to check your balance of this account? (yes/no)");
			String choice2 = sc.nextLine();
			if (choice2.equals("yes"))
			{
				x.checkBalance();
				System.out.println("\nThank you for coming to the Poole ATM!");
			}
			else if (choice2.equals("no"))
			{
				System.out.println("Great! No balance checked.");
				System.out.println("\nThank you for coming to the Poole ATM!");
			}
			else
			{
				System.out.println("You don't like to listen to instructions :P");
				System.out.println("\nThank you for coming to the Poole ATM!");
			}
			
		}
		else if (choice == 3)
		{
			System.out.println("\nWhat is the name of the owner of this bank account?");
			sc.nextLine();
			String owner = sc.nextLine();
			System.out.println("How much are you initally depositing into this account?");
			int money = sc.nextInt();
			sc.nextLine();
			BankAccount x = new BankAccount(owner,money);
			System.out.println("\n--- Account Info ---");
			x.displayAccountInfo();
			System.out.println("\nWould you like to check your balance of this account? (yes/no)");
			String choice2 = sc.nextLine();
			if (choice2.equals("yes"))
			{
				x.checkBalance();
				System.out.println("\nThank you for coming to the Poole ATM!");
			}
			else if (choice2.equals("no"))
			{
				System.out.println("Great! No balance checked.");
				System.out.println("\nThank you for coming to the Poole ATM!");
			}
			else
			{
				System.out.println("You don't like to listen to instructions :P");
				System.out.println("\nThank you for coming to the Poole ATM!");
			}
		}
		else
		{
			System.out.println("\nAccount unsuccessfuly created!");
		}
		
		
	}
}
