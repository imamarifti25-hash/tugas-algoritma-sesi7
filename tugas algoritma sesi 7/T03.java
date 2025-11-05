import java.util.Scanner;
public class T03 {
 public static void main(String[]args){
    Scanner input = new 
  Scanner(System.in);
  
  int number,largest,smallest, total =0,count =0;
    char choice;
     
    System.out.print("enter a number:");
    number = input.nextInt();

    largest = number;
    smallest = number;
    total += number;
    count++;

    do{
        System.out.print("Enter another number? (y/n):");
        choice = input.next().charAt(0);
        if (choice == 'y'|| choice == 'y')
        {
            System.out.print("Enter a number:");
            number = input.nextInt();

            if (number > largest) largest = number;
            if (number< smallest) smallest = number;

            total+= number;
            count++;
        }
    }while (choice == 'y' || choice == 'y');

    double average = (double) total / count;

    System.out.println("\n===RESULT ===");
    System.out.println("Largest Number :" + largest);
    System.out.println("Smallest Number:" + smallest);
    System.out.println("Total Sum :" +total);
    System.out.println("Average Value :" + average);         
    }   
}
