/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class a {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Please enter your name: ");
		String name = sc.nextLine();
		System.out.print("Please enter an integer: ");
		int num = sc.nextInt();
		System.out.println("");
		
		int counter = 0;
		while (counter<num){
			System.out.println(counter+". "+name);
			counter = counter + 1;
		}


		
	}
}
