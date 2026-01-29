/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class a {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		int money = 100;
		
		System.out.print("""
		1. Each player starts with $100.
		2. Input a wager less than your total amount of money.
		3. The slot machine will roll 3 numbers from 1 to 10.
		   a. If two numbers match, you double your money.
		   b. If three numbers match, you triple your money.
		   c. If none match, you lose your money.
		--------------------------------------------------
		""");
		
		int wager;
		
		while(true){
			if (money<=0)
			{
				System.out.println("You've run out of money! Thanks for coming! Come back soon!");
				break;
			}
			System.out.print("Would you like to play the slots? (Yes/yes/Y/y) : ");
			String choice = sc.nextLine();
			if (choice.equals("Yes")||choice.equals("yes")||choice.equals("Y")||choice.equals("y"))
			{
				System.out.print("You have $"+money+". How much would you like to wager? ");
				while(true){
					wager = sc.nextInt();
					sc.nextLine();
					if (wager > money)
					{
						System.out.print("You only have $"+money+"! Please enter a smaller number : ");
					}
					else if (wager <= 0)
					{
						System.out.println("Sneaky! No negatives or 0!");
						System.out.print("Please enter a smaller number : ");
					}
					else
					{
						break;
					}
				}
				int roll1 = (int)((Math.random()*10)+1);
				int roll2 = (int)((Math.random()*10)+1);
				int roll3 = (int)((Math.random()*10)+1);
				System.out.println("\nGreat! Let's play!!!");
				System.out.println("Your rolls are:");
				System.out.println("_______________________");
				System.out.println(" | "+roll1+" | "+roll2+" | "+roll3+" |");
				System.out.println("_______________________");
				
				
				 if (roll1 == roll2 && roll2 == roll3)
				{
					System.out.println("JACKPOT! You're wager has now been tripled!");
					money = (money-wager)+wager*3;
					System.out.println("You now have $"+money+".");
				}
				else if (roll1 == roll2||roll2==roll3||roll1==roll3)
				{
					System.out.println("You won! You're wager has now been doubled!");
					money = (money-wager)+wager*2;
					System.out.println("You now have $"+money+".");
				}
				else
				{
					System.out.println("Didn't win this time, better luck next time!");
					money = money-wager;
					System.out.print("You now have $"+money+".");
				
				}
				System.out.println("");
				System.out.println("--------------------------------------------------");
				System.out.println("");
				
				
			}
			else if (choice.equals("No")||choice.equals("no")||choice.equals("N")||choice.equals("n"))
			{
				System.out.println("Sad to see you go! You still have $100 left. Come again soon! Thanks!");
				break;
			}
			else
			{
				System.out.println("That wasn't quite the correct answer. Try again.");
				System.out.println("--------------------------------------------------\n");
			}
		}
		
	}
}
