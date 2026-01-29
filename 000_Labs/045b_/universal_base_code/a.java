/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class a {
	public static void main(String args[]) {
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user
			2. Create a 2D String array with a size of 5 larger than the word size in both directions
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
		*/

		String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a word that you'd like to hide in a crossword:");
		String word = sc.nextLine();
		int length = word.length();
		String [][] crossword = new String[length+5][length+5];
		System.out.println("\n\n\n\n\n\n\n\n\n\n-----Crossword Puzzle-----");
		
		
		
		// for(int i = 0; i < crossword.length; i++){
		// 	for(int j = 0; j < crossword[0].length;j++){
		// 		crossword[i][j] = "-";
		// 	}
		// }
		int opt = (int)(Math.random()*3);
		int yaaa = (int)(Math.random()*2);
		boolean fow;
		if(yaaa==0){
			fow = true;
		}
		else{
			fow = false;
		}
		if(opt == 0){
			GenerateVert(word,crossword,fow);
		}
		else if(opt == 1){
			GenerateHorz(word,crossword,fow);
		}
		else{
			GenerateDiag(word,crossword,fow);
		}	

		
		for(int i = 0; i < crossword.length; i++){
			for(int j = 0; j < crossword[0].length;j++){
				if((crossword[i][j])==null){
					crossword[i][j]=letters[(int)(Math.random()*letters.length)];
				}
			}
		}
		
		
		for(int i = 0; i < crossword.length; i++){
			for(int j = 0; j < crossword[0].length;j++){
				System.out.print(crossword[i][j]+" ");
			}
			System.out.println();
		}
	}
	public static void GenerateVert(String word,String[][] crossword,boolean forward){
		int col = (int)(Math.random()*crossword.length);
		int row = (int)(Math.random()*(crossword.length-word.length()));
		if(forward){
			for(int i = 0; i < word.length();i++){
				crossword[i+row][col] = word.substring(i,i+1);
			}
		}
		else{
			for(int i = 0; i < word.length();i++){
				crossword[row+word.length()-i][col] = word.substring(i,i+1);
			}
		}
	}
	public static void GenerateHorz(String word,String[][] crossword,boolean forward){
		int row = (int)(Math.random()*crossword.length);
		int col = (int)(Math.random()*(crossword.length-word.length()));
		if(forward){
			for(int i = 0; i < word.length();i++){
				crossword[row][i+col] = word.substring(i,i+1);
			}
		}
		else{
			for(int i = 0; i < word.length();i++){
				crossword[row][col+word.length()-i] = word.substring(i,i+1);
			}	
		}
	}
	public static void GenerateDiag(String word,String[][] crossword,boolean forward){
		int row = (int)(Math.random()*(crossword.length-word.length()));
		int col = (int)(Math.random()*(crossword.length-word.length()));
		if(forward){
			for(int i = 0; i < word.length();i++){
				crossword[i+row][i+col] = word.substring(i,i+1);
			}
			
		}
		else{
			for(int i =0; i < word.length();i++){
				crossword[row+word.length()-i][col+word.length()-i] = word.substring(i,i+1);
			}
		}
	}
}
