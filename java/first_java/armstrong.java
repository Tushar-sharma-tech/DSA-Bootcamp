package first_java;
import java.util.Scanner;
import java.lang.Math;
public class armstrong {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter first number");
        int a= s.nextInt();
        String str=String.valueOf(a);


        int total=0;

        for (int i = 0; i < str.length(); i++) {
            int digit=str.charAt(i)-'0';
            total += (int) Math.pow(digit,str.length());
        }
        System.out.println(total);
        if (total==a){
            System.out.println("armstrong");
        }
        else {
            System.out.println("not armstrong");
        }
    }
}
