/*
    Lecture note example - Input!!
*/
import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        double item1Price = 6.96;
        double item2Price = 56.31;
        double item3Price = 69420.41;
        System.out.println("Welcome to Sztajnkrycer Cafe!");
        System.out.println("Here's our amazing menu:");
        System.out.println("1.🌭 Wienerschnitzel A La Carte - $"+item1Price);
        System.out.println("2.🥑 Avocado Toast. - $"+item2Price);
        System.out.println("3.🥩 Tomato served with steak drizzled in extra ketchup with a side of chopped, undercooked hotdogs. - $"+item3Price);
        
        System.out.println();
        
        System.out.println("What's the name for your order?");
        String name = sc.nextLine();
        
        System.out.println();
        
        System.out.println("How many Wienerschnitzel A La Cartes would you like?");
        int quantity1 = sc.nextInt();
        System.out.println("How many Avocado Toasts would you like?");
        int quantity2 = sc.nextInt();
        System.out.println("How many Tomato served with steak drizzled in extra ketchup with a side of chopped, undercooked hotdogs would you like?");
        int quantity3 = sc.nextInt();
        
        double total1 = quantity1*item1Price;
        double total2 = quantity1*item2Price;
        double total3 = quantity3*item3Price;
        double currentTotal = total1+total2+total3;
        System.out.println("Your current total is: $"+currentTotal);
        
        System.out.println("What percent would you like to tip?");
        double tipPercent = sc.nextDouble();
        double tip = currentTotal * (tipPercent/100);
        double grandtotal = currentTotal + tip;
        
        System.out.println();
        System.out.println(name + "'s Receipt:");
        System.out.println(quantity1 + " x " + "Wienerschnitzel A La Carte = $" + total1 );
        System.out.println(quantity2 + " x " + "Avocado Toast = $" + total2 );
        System.out.println(quantity3 + " x " + "Tomato served with steak drizzled in extra ketchup with a side of chopped, undercooked hotdogs = $" + total3 );
        System.out.println("Tip (" + tipPercent +"%) = $" + tip);
        System.out.println("---------------------------------");
        System.out.println("Grand Total = " + grandtotal);
        System.out.println("---------------------------------");
        System.out.println("Thanks for stuffing your fat face here! Never come again!");
	}
}
