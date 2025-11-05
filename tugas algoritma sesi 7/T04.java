import java.util.Scanner;

public class T04 {

    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter name:");
        String nama =input.nextLine().toUpperCase();

          for (int a=0; a< nama.length(); a++){
            for (int b = 0; b<=a; b++){

        System.out.print(nama.charAt(b)+" ");

       }
         System.out.println();  

        }
    }
}
