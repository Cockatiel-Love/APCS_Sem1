/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class a {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a first name and last name with a space in the middle.");
		String word = sc.nextLine();
		System.out.println("The last name is: "+word.substring(word.indexOf(" ")+1,word.length()));
		
	}
}
