/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class a {
	public static void main(String args[]) {
		// Your code goes below here
		Dog x = new Dog("Sid",12);
		Dog y = new Dog("Max","Black");
		if (x.isSleeping()){
			System.out.println(x.getName()+" is sleeping");
		}
		else {
			x.bark();
			if (y.isSleeping()){
				System.out.println(x.getName()+" is sleeping");
				y.bark();
			}
			else {
				System.out.println(x.getName()+" is awake");
				y.bark();
			}
		}



	}
}
