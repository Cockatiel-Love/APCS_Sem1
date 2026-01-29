/*
 *	Author:
 *  Date:
*/

import java.util.Scanner;

class a {
	public static void main(String args[]) {
	    Scanner sc = new Scanner(System.in);
		System.out.print("Input a number and we'll print out every prime until that number: ");
		int num = sc.nextInt();
		printPrimes(num);
	}
	
	public static boolean checkPrime(int num){
		if (num <= 1)
		{
			return false;
		}
        int counter = num - 1;
        while (counter > 1)
        {
            if (num % counter == 0)
            {
                return false;
            }
            counter--;
        }
        return true;
	}
	
	public static void printPrimes(int cracker){
	    int counter = 1;
	    while(counter <= cracker)
	    {
	        if(checkPrime(counter))
	        {
	            System.out.println(counter);
	        }
	        counter++;
	    }
	}
}
