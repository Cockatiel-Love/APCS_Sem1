/*
	Author: 
	Date: 
	Collaborator(s):
*/

import pkg.*;
import java.util.*;

class a {
	public static void main(String args[]) {
		Spiderman x = new Spiderman("Tobey Maguire",48,"Green Goblin");
		Spiderman y = new Spiderman("Andrew Garfield",40,"Electro");
		Spiderman z = new Spiderman("Tom Holland",27,"Vulture");
		Spiderman w = new Spiderman();
		
		x.setAge(12);
		System.out.println(x.getAge());
		System.out.println(w.getAge());
		w.fight();

		
	}
}
