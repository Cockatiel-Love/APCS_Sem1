/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class a {
    public static void main(String args[]) {
    	Scanner sc = new Scanner(System.in);
    	System.out.println("What is your base number? ");
    	int num1 = sc.nextInt();
    	System.out.println("What is your exponent number? ");
      	int num2 = sc.nextInt();
        int answer = pow(num1,num2);
        System.out.println("Your answer is: "+answer);
    }
    public static int pow(int x, int y){
    	int answer = x;
    	int counter = 0;
    	while (true)
    	{
    		counter = counter + 1;
    		if (counter == y)
    		{
    			break;
    		}
    		answer = answer * x;
    	}
        return answer;
    }
}
