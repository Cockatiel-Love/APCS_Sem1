/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class a {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence.");
        String sent = sc.nextLine();
        String ans = " ";
        while(sent.indexOf(" ")!=-1){
            int space = sent.indexOf(" ");
            String word = sent.substring(0,space);
            sent = sent.substring(space+1);
            ans = word +" "+ ans;
        }
        ans = sent + " " + ans;
        System.out.println(ans);
    }
}

