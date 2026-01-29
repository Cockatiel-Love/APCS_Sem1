/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class a {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Please input your first number: ");
		int num1 = sc.nextInt();
		System.out.print("\nPlease input your second number: ");
		int num2 = sc.nextInt();
		if (num1 != num2)
		{
			System.out.println("Your numbers are different!"); 
		}
		else
		{
			System.out.println("Your numbers are the same!");
		}
	}
}
