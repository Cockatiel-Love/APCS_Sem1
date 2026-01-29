/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] numbers = new int[100];
		for (int i = 0;i < numbers.length; i++){
			numbers[i] = (int)((Math.random()*100)+1);
		}
		toStringArray(numbers);
		System.out.println("The average of "+ numbers.length +" random numbers is: "+getArrayAverage(numbers));
		System.out.println("The maximum of "+ numbers.length +" random numbers is: "+getArrayMax(numbers));
		System.out.println("The minimum of "+ numbers.length +" random numbers is: "+getArrayMin(numbers));
	}
	public static void toStringArray(int[] arr){
		for (int i = 0; i < arr.length;i++){
			System.out.println(arr[i]);
		}
	}
	public static int getArrayAverage(int[] arr){
		int avg = 0;
		for (int i = 0;i < arr.length;i++){
			avg = avg + arr[i];
		}
		avg = avg/arr.length;
		return avg;
	}
	public static int getArrayMax(int[] arr){
		int max = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++){
			if(arr[i] > max){
				max = arr[i];
			}
		}
		return max;
	}
	public static int getArrayMin(int[] arr){
		int min = Integer.MAX_VALUE;
		for (int i = 0; i < arr.length; i++){
			if(arr[i] < min){
				min = arr[i];
			}
		}
		return min;
	}
}
