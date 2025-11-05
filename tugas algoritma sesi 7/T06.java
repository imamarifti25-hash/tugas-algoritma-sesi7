import java.util.Scanner;
public class T06 {
    public static void main (String[]args){
      Scanner input = new Scanner(System.in);
    
      System.out.print ("Enter a word: ");
      String word =input.nextLine().toLowerCase();
    
      String reversed =" ";
    
      for (int a = word.length() - 1; a>=0; a--){
        reversed += word.charAt(a);
      }
      if (word.equals(reversed)){
        System.out.println(word +"is a palindrome.");
      }else{
        System.out.println(word + "is not a palindrom.");
      }
    }
}
