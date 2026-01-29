/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class a {
	public static void main(String args[]) {
		Wizard[] x = new Wizard[100];
		Warrior[] y = new Warrior[100];
		for (int i = 0; i < 100;i++){
			x[i] = new Wizard();
			y[i] = new Warrior();
		}
		//fight
		int wizIndex=0;
		int warIndex=0;
		while(wizIndex<100 && warIndex<100)
		{
			Wizard wiz=x[wizIndex];
			Warrior war=y[warIndex];
			wiz.attack(war);
			if(war.isDead())
			{
				warIndex++;
			}
			war.attack(wiz);
			if(wiz.isDead())
			{
				wizIndex++;
			}
			
		}
		if(wizIndex>=100 && warIndex>=100)
		{
			System.out.println("Draw");
		}
		else if(wizIndex>=100)
		{
			System.out.println("Warriors won with "+(100-warIndex)+" left in their army.");
		}
		else
		{
			System.out.println("Wizards won with "+(100-wizIndex)+" left in their army.");
		}
	}
}
