 import java.util.ArrayList;
 import java.util.Scanner;

 public class T07{
    public static void main (String[]args){

        ArrayList<String>usernames = new ArrayList<>();
        ArrayList<String>pasword = new ArrayList<>();

        usernames.add("imam");
        pasword.add("1214");

        usernames.add("tusan");
        pasword.add("1513");

        usernames.add("nizar");
        pasword.add("0986");

        usernames.add("nabil");
        pasword.add("1155");

        usernames.add("alan");
        pasword.add("1555");

        Scanner input = new Scanner(System.in);

        System.out.print("Enter username:");
        String user = input.nextLine();

        System.out.print("Enter pasword:");
        String pass = input.nextLine();
    
        if (usernames.contains(user)){
            int index = usernames.indexOf(user);

        if (pasword.get(index). equals (pass)){    
       
        System.out.println("\nUsernsme and pasword are valid, you may enter the dashboard.");
        }else{

            System.out.println("\nInvalid username or pasword.System.err.println");
        }
        }else{
        System.out.println("\nInvalid username or pasword.");
    }

    }
 }

