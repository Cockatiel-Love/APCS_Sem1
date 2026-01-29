/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class a {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What do you want to print? (Animal,Object,Face): "); 
		String choice = sc.nextLine();
		if (choice.equals("Animal")||(choice.equals("animal")))
		{
			System.out.println("""
			
				 ^    ^
				(O)  (O)
				 --<>--
				 [oooo]
				/      \\
				 				""");

		}
		else if (choice.equals("Object")||(choice.equals("object")))
		{
			System.out.println("""
			 _______
			|   |   |	
			|   |   |
			|       |
			|       |
			|       |
			|_______|		
						""");
		}
		else if (choice.equals("Face")||(choice.equals("face")))
		{
			System.out.println("""
				
				O   O
				  <
				\\___/
						""");
		}
	}
}
