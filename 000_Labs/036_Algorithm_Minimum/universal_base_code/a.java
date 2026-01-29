/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class a {
	public static void main(String args[]) {
		//create array
		int rand = (int)(Math.random()*(200-51+1)+51);
		int [] arr = new int[rand];
		int i = 0;
		for (i = 0;i < rand; i++){
			arr[i] = (int)((Math.random()*100)+1);
		}
		System.out.println("There are 2 elements.");
		//find min
		int min = Integer.MAX_VALUE;
		for (i = 0; i < arr.length; i++){
			if(arr[i] < min){
				min = arr[i];
			}
		}
		System.out.println("The minimum of "+ rand +" random numbers is: "+min);
		//find max
		int max = Integer.MIN_VALUE;
		for (i = 0; i < arr.length; i++){
			if(arr[i] > max){
				max = arr[i];
			}
		}
		System.out.println("The maximum of "+ rand +" random numbers is: "+max);
		//find avg
		int avg = 0;
		for (i = 0;i < arr.length; i++){
			avg = avg + arr[i];
		}
		avg = avg/arr.length;
		System.out.println("The average of "+ rand +" random numbers is: "+avg);
		
	}
}
