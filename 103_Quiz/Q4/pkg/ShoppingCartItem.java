package pkg;
import java.util.*;

public class ShoppingCartItem {
    private String itemName;
    private double itemCost;
    private int quantity;
    
    public ShoppingCartItem(){
        itemName = "Nothing";
        itemCost = 0.0;
        quantity = 0;
    }
    public ShoppingCartItem(String N,double C,int Q){
        itemName = N;
        itemCost = C;
        quantity = Q;
    }
    
    public void cartToString(){
        System.out.println("You have "+quantity+" of "+itemName+" for $"+itemCost+" each.");
    }
    public String getItemName(){
        return itemName;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getTotalCost(){
        return itemCost*quantity;
    }
    public double getItemCost(){
        return itemCost;
    }
    public double getTotalWithTax(){
        return (itemCost*quantity)*1.12;
    }
    public double quantityToCostCalculator(int Q){
        return Q*itemCost;
    }
    public boolean compareItemCost(ShoppingCartItem P){
        
        if (itemCost < P.getItemCost())
        {
            return true;
        }
        else{
            return false;
        }
    }
    
    public ShoppingCartItem copyCart(){
        ShoppingCartItem blank = new ShoppingCartItem(itemName,itemCost,quantity);
        return blank;
    }
    
}
