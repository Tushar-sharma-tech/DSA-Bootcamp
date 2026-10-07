package first_java;
import java.util.Scanner;
public class Simple_interest {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter the Principle");
        int p=s.nextInt();

        System.out.println("enter the time in years");
        int t=s.nextInt();

        System.out.println("enter the rate (percentage)");
        int r=s.nextInt();

        int interest=(p*t*r)/100;
        System.out.println("calculated simple interest is: "+interest);
    }
}
