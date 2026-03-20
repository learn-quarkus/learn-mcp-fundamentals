import java.util.Scanner;

public class sample {
    public static void main(String[] args) {

        String name = "Arpana";
        int customerid = 12345;
        int purchaseAmount = Integer.parseInt(args[0]);

        double discount = 0.0;
        double finalAmount = 0.0;


        if (purchaseAmount < 10000) {
            discount = 0.0;
        } else if (purchaseAmount >= 10000 && purchaseAmount <= 25000) {
            discount = purchaseAmount * 2.5 /100;
        } else if (purchaseAmount > 25000 && purchaseAmount <= 50000) {
            discount = purchaseAmount * 5 /100 ;
        } else {
            discount = purchaseAmount * 7.5 / 100;
        }
        
        finalAmount = purchaseAmount - discount;
        
        System.out.println("The name is " + name);
        System.out.println("The customerid is " + customerid);
        System.out.println("The purchaseAmount is " + purchaseAmount);

        System.out.println("The discount is " + discount);

        System.out.println("The final amount is " + finalAmount);


    }

    
}
