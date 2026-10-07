package first_java;
import java.util.Scanner;
public class Greetings {
   public static void main() {
       Scanner sc=new Scanner(System.in);
       System.out.println("enter your name");
       String name=sc.nextLine();
       System.out.println("Helllo! nice to meet you " + name);

    }
}
