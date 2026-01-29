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
	private double balance;
	private boolean isActive;
	private static int nextAccountNumber = (int)((Math.random()*950)+50);

	// -------CONSTRUCTORS-------
	public BankAccount() {
		owner = "unknown";
		balance = 0.0;
		accountNumber = nextAccountNumber;
		nextAccountNumber ++;
		isActive = true;
	}
	public BankAccount(String own) {
		owner = own;
		balance = 0.0;
		accountNumber = nextAccountNumber;
		nextAccountNumber ++;
		isActive = true;
	}
	public BankAccount(String own, double money){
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
	public String getOwner() {
		return owner;
	}
	public void setOwner(String OWNER) {
		owner = OWNER;
	}
	public double getBalance() {
		return balance;
	}
	public void closeAccount() {
		isActive = false;
	}
	public boolean isActive() {
		return isActive;
	}
	public void deposit(double MONEY) {
		if (isActive){
		balance = balance + MONEY;
		}
		else{
			System.out.println("Account is closed. Cannot deposit.");
		}
	}
	public void withdraw(double MONEY) {
		if (isActive&&MONEY <= balance){
			balance = balance - MONEY;
		}
		else{
			System.out.println("Insufficient Funds");
		}
	}
}