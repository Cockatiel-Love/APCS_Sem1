/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Pick a number between 1 - 1000: "); 
		int answer = (int)(Math.random()*999+1);
		int guess = sc.nextInt();
		if (guess != answer)
		{
			System.out.println("Your number wasn't the random number. The number was "+answer+ ".");
		}
		else
		{
			System.out.println("Correct Guess");
		}

	}
}
