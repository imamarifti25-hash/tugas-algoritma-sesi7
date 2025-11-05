import java.util.Scanner;
public class T05 {
 public static void main(String[]args){
    Scanner input = new Scanner(System.in);
    final double pricePerltem =35000;

    System.out.print("Enter total number of items:");
    int quantity = input.nextInt();

    double initialTotal = quantity*pricePerltem;

    int multiples = quantity / 10; double discount = multiples*5;

    if (discount >50 ){
        discount = 50;   
    }
    double discountAmount = (discount/100)* initialTotal;
    double finalTotal = initialTotal-discountAmount;
    
    System.out.println("\n===CALCULATION RESULT ===");
       System.out.println("intialTotal : Rp" + initialTotal);
    
       System.out.println("Discount :" + discount + "%" );
       System.out.println("DiscountAmount : Rp" + discountAmount);
       System.out.println("finalTotal :Rp"+ finalTotal);
    }

}
    

