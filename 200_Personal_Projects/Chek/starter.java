/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

class Starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Let's gamble!");
        System.out.println("How many slots do you want? (Minimum = 2)");

        int slots;
        List<Integer> rolls = new ArrayList<>();

        while (true) {
            slots = sc.nextInt();
            if (slots >= 2) {
                break;
            }
            System.out.println("Try Again");
        }

        int counter = 0;
        while (counter < slots) {
            int roll = (int)(Math.random() * 10) + 1;
            rolls.add(roll);
            System.out.println("Slot " + (counter + 1) + ": " + roll);
            counter++;
        }
    }
}
