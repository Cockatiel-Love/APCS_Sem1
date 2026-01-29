/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class a {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your name? ");
		String name = sc.nextLine();
		System.out.println("What is your title? Ex: Slayer of Dragons");
		String title = sc.nextLine();
		
		System.out.println("Would you like to be a Wizard, Warrior, or Rogue? "); 
		String choice = sc.nextLine();
		if ((choice.equals("Wizard")) || (choice.equals("wizard")))
		{
			System.out.println("You've chosen the Wizard! Excelsior!");
		}
		else if ((choice.equals("Warrior")) || (choice.equals("warrior")))
		{
			System.out.println("You've chosen the Warrior! For honor!");
		}
		else if ((choice.equals("Rogue")) || (choice.equals("rogue")))
		{
			System.out.println("You've chosen the Rogue! How cunning!");
		}
		else
		{
			System.out.println("You've decided not to chose a role. Rerun program.");
		}
		
		int points = 20;
		int input;
		int strength = 0;
		int dexterity = 0;
		int intelligence = 0;
		int charisma = 0;
		
		System.out.println("\nYou have 20 skill points to spend in the following: Strength, Dexterity, Intelligence, and Charisma. Spend them wisely.");
		//strength
		System.out.print("\nStrength (1-10): ");
		input = sc.nextInt();
		if ((input>points)||(input>10))
		{
			System.out.print("Please input a smaller value. Strength (1-10): ");
			input = sc.nextInt();
			points = points - input;
			strength = strength + input;
			System.out.println("You have "+points+ " left to spend.");
		}
		else
		{
			points = points - input;
			strength = strength + input;
			System.out.println("You have "+points+ " left to spend.");
		}
		//dexterity
		System.out.print("\nDexterity (1-10): ");
		input = sc.nextInt();
		if ((input>points)||(input>10))
		{
			System.out.print("Please input a smaller value. Dexterity (1-10): ");
			input = sc.nextInt();
			points = points - input;
			dexterity = dexterity + input;
			System.out.println("You have "+points+ " left to spend.");
		}
		else
		{
			points = points - input;
			dexterity = dexterity + input;
			System.out.println("You have "+points+ " left to spend.");
		}
		//intelligence
		System.out.print("\nIntelligence (1-10): ");
		input = sc.nextInt();
		if ((input>points)||(input>10))
		{
			System.out.print("Please input a smaller value. Intelligence (1-10): ");
			input = sc.nextInt();
			points = points - input;
			intelligence = intelligence + input;
			System.out.println("You have "+points+ " left to spend.");
		}
		else
		{
			points = points - input;
			intelligence = intelligence + input;
			System.out.println("You have "+points+ " left to spend.");
		}
		//charisma
		System.out.print("\nCharisma (1-10): ");
		input = sc.nextInt();
		if ((input>points)||(input>10))
		{
			System.out.print("Please input a smaller value. Charisma (1-10): ");
			input = sc.nextInt();
			points = points - input;
			charisma = charisma + input;		}
		else
		{
			points = points - input;
			charisma = charisma + input;		}
		//finish
		System.out.println("\nYou have " + points + " to spend for next time.");
		System.out.println("--------------------------------------------------");
		System.out.println("You are "+ name +", the "+ title +" of CVHS.");
		System.out.println("You're a "+ choice +" with the following stats!");
		System.out.println("Strength - "+strength);
		System.out.println("Dexterity - "+dexterity);
		System.out.println("Intelligence - "+intelligence);
		System.out.println("Charisma - "+charisma);
		System.out.println("\nGood luck on your quest "+name+"!");
	}
}
