/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class a {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Write a sentence!");
        String text1 = sc.nextLine();
        System.out.println("Write a sentence!");
        String text2 = sc.nextLine();
        System.out.println("\nThis is using the methods!");
  
        
        toString(text1);
        toStringCombined(text1, text2);
    }
    
    public static void toString(String string1) {
        System.out.println(string1);
    }
    
    public static void toStringCombined(String string1, String string2) {
        System.out.println(string1 + " " + string2);
    }
}

