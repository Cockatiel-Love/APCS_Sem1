/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class a {
	public static void main(String args[]) {
		int [] arr1 = new int[1000];
		int i = 0;
		int a = 3;
		while (i<arr1.length){
			arr1[i]=a;
			System.out.print(arr1[i]+", ");
			i++;
			a=a+3;
		}
		
		System.out.println("-------------------------------------");
		int [] arr2 = new int[1000];
		i = 0;
		int c = 1000;
		while (i<arr2.length){
			arr2[i]=c;
			System.out.print(arr2[i]+", ");
			i++;
			c--;
		}


		
	}
}
