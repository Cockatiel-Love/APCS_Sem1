/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		int rand0to9 = (int)(Math.random() * 10);
        System.out.println("A number between 0 - 9: " + rand0to9);

        int rand1to10 = (int)(Math.random() * 10) + 1;
        System.out.println("A number between 1 - 10: " + rand1to10);

        double rand2_5to3_5 = Math.random() + 2.5;  
        System.out.println("A number between 2.5 and 3.5: " + rand2_5to3_5);

        double rand14to589 = Math.random() * (589 - 14) + 14; 
        System.out.println("A double between 14 and 589: " + rand14to589);
	}
}
