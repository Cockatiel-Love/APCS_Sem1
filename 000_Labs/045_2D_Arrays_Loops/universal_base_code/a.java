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
		System.out.println("How many rows would you like for your 2D array?");
		int rows = sc.nextInt();
		System.out.println("How many columns would you like for your 2D array?");
		int columns = sc.nextInt();
		System.out.println("---------------------------------------");
		int [][] arr = new int[rows][columns];
		for(int r = 0; r < arr.length; r++){
			for(int c = 0; c < arr[0].length; c++){
				arr[r][c] = ((int)((Math.random()*11)+1));
			}
		}
		
		print2Darray(arr);
		System.out.println("---------------------------------------");
		System.out.println("What row would you like to get the average of?");
		int choose = sc.nextInt();
		averageRow(arr,choose);
		averageAll(arr);
	}
	public static void averageRow(int [][] arr, int row){
		double avg = 0;
		for(int i = 0; i < arr[0].length;i++){
			avg = avg + arr[row][i];
		}
		avg = avg/arr[0].length;
		System.out.println("The row average is "+avg);
	}
	public static void averageAll(int [][]arr){
		double avg = 0;
		for(int i = 0; i < arr.length; i++){
			for(int j = 0; j < arr[0].length;j++){
				avg = avg+arr[i][j];
			}
		}
		avg = (avg)/(arr.length*arr[0].length);
		System.out.println("The average of the 2D array is "+avg);
	}
	public static void print2Darray(int [][]arr){
		for(int i = 0; i < arr.length; i++){
			for(int j = 0; j < arr[0].length;j++){
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}
}
