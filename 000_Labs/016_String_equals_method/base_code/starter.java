/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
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
	}
}
