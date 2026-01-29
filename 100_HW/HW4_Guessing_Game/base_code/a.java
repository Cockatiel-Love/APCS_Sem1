/*
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;

class a {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("The goal of the game is to guess a word with two hints!\n");

		

		int rand = (int)(Math.random()*3);
		String guess;

		if (rand == 0)
		{
			System.out.println("It's a fruit!");
			System.out.print("What is your guess? ");
			guess = sc.nextLine();
			if ((guess.equals("Apple"))||(guess.equals("apple")))
			{
				System.out.println("\nYou got it! Woo!");
			}
			else
			{
				System.out.println("\nYou sadly didn't guess right, here's another hint!");
				System.out.println("It's a red fruit!");
				guess = sc.nextLine();
				if ((guess.equals("Apple"))||(guess.equals("apple")))
				{
					System.out.println("\nYou got it! Woo!");
				}
				else
				{
					System.out.println("\nThe answer was apple, better luck next time!");
				}
			}

		}
		if (rand == 1)
		{
			System.out.println("It's a planet in our solar system!");
			System.out.print("What is your guess? ");
			guess = sc.nextLine();
			if ((guess.equals("Earth"))||(guess.equals("earth")))
			{
				System.out.println("\nYou got it! Woo!");
			}
			else
			{
				System.out.println("\nYou sadly didn't guess right, here's another hint!");
				System.out.println("It's the only one with humans on it!");
				guess = sc.nextLine();
				if ((guess.equals("Earth"))||(guess.equals("earth")))
				{
					System.out.println("\nYou got it! Woo!");
				}
				else
				{
					System.out.println("\nThe answer was Earth, better luck next time!");
				}
			}

		}
		if (rand == 2)
		{
			System.out.println("It's a furry animal!");
			System.out.print("What is your guess? ");
			guess = sc.nextLine();
			if ((guess.equals("Cat"))||(guess.equals("cat")))
			{
				System.out.println("\nYou got it! Woo!");
			}
			else
			{
				System.out.println("\nYou sadly didn't guess right, here's another hint!");
				System.out.println("It's a feline friend!");
				guess = sc.nextLine();
				if ((guess.equals("Cat"))||(guess.equals("cat")))
				{
					System.out.println("\nYou got it! Woo!");
				}
				else
				{
					System.out.println("\nThe answer was cat, better luck next time!");
				}
			}

		}
	}
}
