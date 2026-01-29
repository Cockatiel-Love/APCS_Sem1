/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class a {
	public static void main(String args[]) {
		int [] arr  = new int[1000];
		int counter = 0;
		while (counter<1000){
			arr[counter] = (int)(Math.random()*101);
			counter++;
		}
		counter = 0;
		while (counter<1000){
			System.out.println(arr[counter]);
			counter++;
		}

		
	}
}
