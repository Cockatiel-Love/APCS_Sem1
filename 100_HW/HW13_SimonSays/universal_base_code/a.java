/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;
import pkg.*;

class a {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();

        /* 
            Basics of the game:
            - Given a set of words, the player must memorize the colors
            - After a 5 second delay, the player must type in each color one at a time on separate lines
            - At any point, if they type in an incorrect color, the game ends. The game will print out the correct colors.
            - If they get them all right, the game will continue and add one more word to the series.
            - The series changes every round.
        */

        // //  Given the Colors class, use the following method calls to help this program.
        // Colors.print("Test 1");         // This prints out the value given without a new line   
        // Colors.println("Test 2");       // This prints out the value given then a new line
        // Colors.print("Test 3", "BRIGHT_Red");       // 2 String parameters: Value, Color of text
        // Colors.println("Test 4", "BRIGHT_Red");     // 2 String parameters: Value, Color of text WITH a new line after
        // Colors.print("Test 5", "BRIGHT_Red", "BG_Blue");         // 3 String parameters: Value, Color of text, Color of background
        // Colors.println("Test 6", "BRIGHT_Red", "BG_Blue");       // 3 String parameters: Value, Color of text, Color of background WITH a new line after
        // // Notice: for the colors, you must concatenate "BRIGHT_" or "BG_" to the input parameter to get the bright or background versions of the colors.

        // Feel free to comment out the test code above when you start your assignment
        

        int chicken = 1; //# of words
        if(diff == 1){
            while(true){
                int errors = 0; //check words at end
                String [] words = new String[chicken];
                System.out.println("--------------------------------------");
                for (int i = 0; i < chicken;i++){ //prints words person needs to memorize
                    words[i] = getColorWord();
                    System.out.println(words[i]);
                }
                System.out.println("\n--------------------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have : ");
                delay(5);
                for (int i = 0; i < 20; i++){ //bunch of spaces
                    System.out.println("");
                }
                System.out.println("Please enter the words that you saw on separate lines!");
                for (int i = 0; i < chicken;i++){ //checks if its right
                    if(!(words[i].equalsIgnoreCase(sc.nextLine()))){
                        errors++;
                    }
                }
                if (errors>0){
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS ");
                    printArray(words);
                    break;
                }
                else{
                    System.out.println("You got it! Onto the next level!");
                }
                
                chicken++;
            }

        }
        else if(diff == 2){
            while(true){
                int errors = 0; //check words at end
                String [] words = new String[chicken];
                String [] colorPrint = new String[chicken];
                String [] colorT = new String[chicken];
                System.out.println("--------------------------------------");
                for (int i = 0; i < chicken;i++){ //prints words person needs to memorize
                    words[i] = getColorWord();
                    colorPrint[i] = getColorWord();
                    colorT[i] = ("BRIGHT_"+colorPrint[i]);
                    Colors.println(words[i],colorT[i]);
                }
                System.out.println("\n--------------------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have : ");
                delay(5);
                for (int i = 0; i < 20; i++){ //bunch of spaces
                    System.out.println("");
                }
                int rand = (int)(Math.random()*2);
                if (rand == 0){
                    System.out.println("Please enter the words that you saw on separate lines!");
                    for (int i = 0; i < chicken;i++){ //checks if its right
                        if(!(words[i].equalsIgnoreCase(sc.nextLine()))){
                            errors++;
                        }
                    }
                }
                else if (rand == 1){
                    System.out.println("Please enter the TEXT COLORS that you saw on separate lines!");
                    for (int i = 0; i < chicken;i++){ //checks if its right
                        if(!(colorPrint[i].equalsIgnoreCase(sc.nextLine()))){
                            errors++;
                        }
                    }
                }
                if (errors>0){
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS ");
                    printArray(words); 
                    System.out.print("\nTEXT COLORS ");
                    printArray(colorPrint);
                    break;
                }
                else{
                    System.out.println("You got it! Onto the next level!");
                }
                chicken++;
            }
        }
        else if(diff == 3){
            while(true){
                int errors = 0; //check words at end
                String [] words = new String[chicken];
                String [] colorPrint = new String[chicken];
                String [] colorT = new String[chicken];
                String [] bckPrint = new String[chicken];
                String [] bckT = new String[chicken];
                System.out.println("--------------------------------------");
                for (int i = 0; i < chicken;i++){ //prints words person needs to memorize
                    words[i] = getColorWord();
                    colorPrint[i] = getColorWord();
                    colorT[i] = ("BRIGHT_"+colorPrint[i]);
                    bckPrint[i] = getColorWord();
                    bckT[i] = ("BG_"+bckPrint[i]);
                    Colors.println(words[i],colorT[i],bckT[i]);
                    
                }
                System.out.println("\n--------------------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have : ");
                delay(5);
                for (int i = 0; i < 20; i++){ //bunch of spaces
                    System.out.println("");
                }
                int rand = (int)(Math.random()*3);
                if (rand == 0){
                    System.out.println("Please enter the words that you saw on separate lines!");
                    for (int i = 0; i < chicken;i++){ //checks if its right
                        if(!(words[i].equalsIgnoreCase(sc.nextLine()))){
                            errors++;
                        }
                    }
                }
                else if (rand == 1){
                    System.out.println("Please enter the TEXT COLORS that you saw on separate lines!");
                    for (int i = 0; i < chicken;i++){ //checks if its right
                        if(!(colorPrint[i].equalsIgnoreCase(sc.nextLine()))){
                            errors++;
                        }
                    }
                }
                else if (rand == 2){
                    System.out.println("Please enter the BACKGROUND COLORS that you saw on separate lines!");
                    for (int i = 0; i < chicken;i++){ //checks if its right
                        if(!(bckPrint[i].equalsIgnoreCase(sc.nextLine()))){
                            errors++;
                        }
                    }
                }
                if (errors>0){
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS ");
                    printArray(words); 
                    System.out.print("\nTEXT COLORS ");
                    printArray(colorPrint);
                    System.out.print("\nBG COLORS ");
                    printArray(bckPrint);
                    break;
                }
                else{
                    System.out.println("You got it! Onto the next level!");
                }
                chicken++;
            }
        }
        else {
            System.out.println("Wrong number, try again.");
        }
    }

    // This method should take in a String array as a parameter and print out each element in the array.
    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
	}


    // This method can be called to return a random color. This syntax is the correct syntax for the Colors class. 
    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    // This method can be called to delay for a certain number of seconds.
    // The parameter count represents the number of seconds to delay.
    public static void delay(int count){
        for (int i = 0; i < count; i++) {
			System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
}
