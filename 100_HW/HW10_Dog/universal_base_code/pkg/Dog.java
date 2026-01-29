package pkg;
import java.util.Scanner;
import java.util.Random;


public class Dog {
	String name;
	int age;
	String breed;
		
	public Dog() {
		name = "Clifford";
		age = 3;
		breed = "big red dog";
	}
	public Dog(String NAME) {
		name = NAME;
		age = 1;
		breed = "dog dog";
	}
	public Dog(String NAME,String BREED) {
		name = NAME;
		age = 1;
		breed = BREED;
	}
	public Dog(String NAME,int AGE) {
		name = NAME;
		age = AGE;
		breed = "dog dog";
	}
	
	public void setName(String INPUT) {
		name = INPUT;
	}
	public void setAge(int INPUT) {
		age = INPUT;
	}
	public void setBreed(String INPUT) {
		breed = INPUT;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public String getBreed() {
		return breed;
	}
	public boolean isSleeping() {
		int random = (int)(Math.random()*2);
		if (random == 0){
			return false;
		}
		else{
			return true;
		}
	}
	public void bark() {
		System.out.println(name+" is a "+breed+" that is "+age+" years old!");
	}
}
