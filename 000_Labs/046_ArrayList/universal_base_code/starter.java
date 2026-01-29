/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		ArrayList <String> Cookies = new ArrayList<String>();
		Scanner sc = new Scanner(System.in);
		System.out.println("how many diabete bites?");
		int cookies = sc.nextInt();
		for(int i = 0;i < cookies;i++){
			int rand = (int)(Math.random()*3);
			if(rand==0){
				Cookies.add(i,"Oreos");
			}
			else if(rand==1){
				Cookies.add(i,"Peanut Butter");
			}
			else if(rand==2){
				Cookies.add(i,"Chocolate Chip");
			}
		}
		System.out.println(Cookies);


	}
}
