/*
	Author:
	Date:
*/
import java.util.*;

class a {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a word or phrase:");
		String Sent = sc.nextLine();
		int Len = Sent.length();
		Boolean cap = true;
		System.out.println("\nYour word/phrase as sPoNgE cAsE:");
		for(int i = 0;i < Len;i++){
			cap = !cap;
			if(Sent.substring(i,i+1).equals(" ")){
				cap = true;
			}
			if(cap){
				System.out.print((Sent.substring(i,i+1).toUpperCase()));
			}
			else{
				System.out.print((Sent.substring(i,i+1).toLowerCase()));
			}
		}
	}
}
