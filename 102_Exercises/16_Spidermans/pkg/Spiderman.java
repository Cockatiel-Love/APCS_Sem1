package pkg;
import java.util.Scanner;
import java.util.Random;


public class Spiderman {
	String actor;		// What's the actors name?
	int age;			// What's the age of the actor?
	String villain;		// Who's the arch nemesis of this Spiderman?

	// Create constructors for each combination of actor/age/villain. Use the defaults above if not an input parameter.
	// Default constructor! 				Actor - Unknown, Age - 0, Villain - Unknown
	// String Actor constructor! 			Age - 0, Villain Unknown 
	// int Age constructor! 				Actor - Unknown, Villain Unknown
	// String Actor, int Age constructor! 	Villain Unknown
	// String Actor, int Age, Sttring Villain constructor!		
	
	// -------------------------------------t--
	// Create accessor and mutator methods for actor, age, and villain (6 total methods)
	// Ex: getAge and setAge
	public Spiderman() {
		actor = "unknown";
		age = 0;
		villain = "unknown";
	}
	public Spiderman(String ACT) {
		actor = ACT;
		age = 0;
		villain = "unknown";
	}
	public Spiderman(int old) {
		actor = "unknown";
		age = old;
		villain = "unknown";
	}
	public Spiderman(String ACT, int old) {
		actor = ACT;
		age = old;
		villain = "unknown";
	}
	public Spiderman(String ACT, int old, String EVIL) {
		actor = ACT;
		age = old;
		villain = EVIL;
	}

	// ---------------------------------------
	public void fight(){
		System.out.println("Spidey shoots his web at " + villain);
	}

	public void printArt(){				// Prints out Spidey!
	System.out.println("           :              ");  
    System.out.println("           ;              ");   
    System.out.println("          :               ");   
    System.out.println("          ;               ");   
    System.out.println("         /                ");   
    System.out.println("       o/                 ");   
    System.out.println("     ._/\\___,             ");    
    System.out.println("         \\                ");   
    System.out.println("         /    			  "); 
	}
	
	public int getAge(){
		return age;
	}
	public void setAge(int change){
		age = change;
	}
	public String getActor(){
		return actor;
	}
	public void setActor(String change){
		actor = change;
	}
	public String getVillain(){
		return villain;
	}
	public void setVillain(String change){
		villain = change;
	}
}
