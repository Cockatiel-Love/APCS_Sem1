/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What symbol would you like to use?");
		String symbol = sc.nextLine();
		System.out.println("How many rows would you like for your 2D array?");
		int rows = sc.nextInt();
		System.out.println("How many columns would you like for your 2D array?");
		int columns = sc.nextInt();
		System.out.println("---------------------------------------");
		int [][] arr = new int[rows][columns];
		for(int i = 0; i < rows; i++){
			for(int j = 0; j < columns;j++){
				System.out.print(symbol+" ");
			}
			System.out.println();
		}
		
	}
}
