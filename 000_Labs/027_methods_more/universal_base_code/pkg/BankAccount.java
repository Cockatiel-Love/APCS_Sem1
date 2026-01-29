/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	private String owner;
	private int accountNumber;
	private int balance;
	private boolean isActive;
	private static int nextAccountNumber = (int)((Math.random()*950)+50);

	// -------CONSTRUCTORS-------
	public BankAccount() {
		owner = "unknown";
		balance = 0;
		accountNumber = nextAccountNumber;
		nextAccountNumber ++;
		isActive = true;
	}
	public BankAccount(String own) {
		owner = own;
		balance = 0;
		accountNumber = nextAccountNumber;
		nextAccountNumber ++;
		isActive = true;
	}
	public BankAccount(String own, int money){
		owner = own;
		balance = money;
		accountNumber = nextAccountNumber;
		nextAccountNumber ++;
		isActive = true;
	}


	// -------METHODS-------
	public void checkBalance(){
		System.out.println("Current Account Balance: $"+balance);
	}
	public void displayAccountInfo(){
		System.out.println("Owner: "+owner);
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Balance: $"+balance);
		if (isActive){
		System.out.println("Status: Active");
		}
		else{
		System.out.println("Status: Inactive");
		}
	}
}