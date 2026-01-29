/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import pkg.*;
import java.util.Scanner;

class a {
	public static void main(String args[]) {
		// Chicken("6v lvp u5vuy5 y1z5 qpsqy5r"); //do you people like turtles 1.
		// Chicken("sv8vq17r 1r q25 85rq"); //robotics is the best 2.
		// Chicken("q25 z5l qv wpx85s f 1r gg"); //the key to number 4 is 33 3. 
		// Cow("z8r8v 6yzzc 64r8 oys sx z8r8v 6y4z6 ty 18t oys 9yqz",33); //never gonna give you up never going to let you down 4.
		// Chicken("29y4 v4 v2q9w1r 05sr5l wpx85s 1r z5l qv d"); //half of ohtanis jersey number is key to 6 5.
		// Cow("a8 1oy 92 1kx rxdj in 4",8); //13 and 29 are keys to 7 6.
		// Cow("549q94u8 q3t sxys0u3 q7u 2e vqb47y9u bq7yqr1u 3q2u8",13); //12xgx2cy g3d e98e6c3 gzc 4s bgv2z8xc vgz8gf5c 3g4cy 7.
		// Cow("12xgx2cy g3d e98e6c3 gzc 4s bgv2z8xc vgz8gf5c 3g4cy",29); //potatoes and chicken are my favorite variable names 7.
		// Chicken("lvpo5 rp775rr4pyyl 7vxuy5q56 q25 41srq r57q1vw"); //youve successfully completed the first section 8.
		
		// Cow("u4y i1e i5 i6ita5c 314c1i66e1 i5f by6i5 hea5c zbi58 u4y",27); //you are an amazing programmer and human being thank you 9.
		// Cow("amlb mfhp7fcj jlgq fo tap s9a bjlslql aflipa lb hlg9b 210z t9ct",16); //this homework kind of ate but skibidi toilet is minus 1234 aura 10.
		
		// Encode();
		//Cow("spend and hour driving to go to texas roudhouse",12);
		
		String variable;
		variable = Cipher.keyedEncode("message",2);
		System.out.println(variable);
	}
	
	public static void Chicken(String encrypted) {
		System.out.println(encrypted);
		System.out.println(Cipher.encode(encrypted)+"\n");
	}
	
	public static void Cow(String encrypted,int key) {
		System.out.println(encrypted);
		System.out.println(Cipher.keyedEncode(encrypted, key)+"\n");
	}
	
	public static void Encode() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the message you want to encrypt/decode:");
		String input = sc.nextLine();
		System.out.println("Enter the key to encrypt/decode: ");
		int code = sc.nextInt();
		System.out.println("");
	    Cow(input,code);
	}
	
}
