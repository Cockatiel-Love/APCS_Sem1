/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class a {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int random = (int)(Math.random()*1001);
		while(true)
		{
			System.out.print("Please enter a number between 1 and 1000: ");
			int guess = sc.nextInt();
			if (guess > random)
			{
				System.out.println("Your number was too high, guess again.");
			}
			else if (guess < random)
			{
				System.out.println("Your number was too low, guess again.");
			}
			else
			{
				System.out.println("You got the number!!! Congrats!");
				break;
			}
		}
	}
}
