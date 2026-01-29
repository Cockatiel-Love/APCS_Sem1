/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

class a {
	public static void main(String args[]) {
		//create array
		System.out.println("----------------------------------------------------");
		System.out.println("These are the 20 numbers");
		int [] arr = new int[20];
		for (int i = 0; i < arr.length;i++ ){
			arr[i] = (int)((Math.random()*10)+1);
			System.out.print(arr[i]+" ");
		}
		System.out.println("\n----------------------------------------------------");
		//find dupes
		int dupes = 0;
		int rand = (int)((Math.random()*10)+1);
		System.out.println("The random number to look for is "+rand);
		for (int i = 0; i < arr.length; i++){
			if(arr[i]==rand){
				System.out.println("Duplicate found at index "+i);
				dupes++;
			}
		}
		System.out.println("Total number of duplicates for "+rand+" is "+dupes);
		System.out.println("----------------------------------------------------");
		//two consecutives
		System.out.println("Looking for two in a row: ");
		for (int i = 0; i < arr.length-1; i++){
			if(arr[i]==arr[i+1]){
				System.out.println("Two in a row found at indexes "+i+" and "+(i+1)+". The number is "+arr[i]);
			}
		}
	}
}
