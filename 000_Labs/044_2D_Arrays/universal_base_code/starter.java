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
		int [][] arr = new int[5][3];
		for(int i = 0; i < 5; i++){
			for(int j = 0; j < 3;j++){
				arr[i][j] = (int)(Math.random()*5);
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		double avg = 0;
		for(int i = 0; i < 5; i++){
			for(int j = 0; j < 3;j++){
				avg = avg+arr[i][j];
			}
		}
		avg = (avg)/(5*3);
		System.out.println(avg);
		
	}
}
