/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class a {
	public static void main(String args[]) {
		//Employee michael = new Employee();
		//michael.employeeToString();
		Employee dwight = new Employee(1987,"Dwight","Schrute", 4416.66);
		Employee jim = new Employee(2474,"Jim","Halpert", 4416.66);
		Employee pam = new Employee(2011,"Pam","Beesly", 2250.0);
		Employee sid = new Employee(6767,"Sidney","Sztajnkrycer", 6767.41);
		dwight.raiseSalary(67);
		jim.raiseSalary(41);
		pam.raiseSalary(21);
		sid.raiseSalary(69);
		dwight.employeeToString();
		jim.employeeToString();
		pam.employeeToString();
		sid.employeeToString();	
		
	}
}
