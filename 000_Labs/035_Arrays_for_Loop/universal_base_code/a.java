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
		int i = 0;
		for (i = 0;i < 1000; i++){
			arr[i] = (int)(Math.random()*101);
		}
		for (i = 0;i < 1000; i++){
			System.out.println(arr[i]);
		}

		
	}
}
