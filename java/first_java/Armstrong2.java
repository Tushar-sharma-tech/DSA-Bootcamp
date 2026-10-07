package first_java;

import java.util.Scanner;
import java.lang.Math;
public class Armstrong2 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter first number");
        int a= s.nextInt();
        System.out.println("enter second number");
        int b=s.nextInt();

        for (int j=a;j<=b;j++) {
            String str=String.valueOf(j);
            int total=0;
            for (int i = 0; i < str.length(); i++) {
                int digit = str.charAt(i) - '0';
                total += (int) Math.pow(digit, str.length());
            }

            if (total == j) {
                System.out.println(j);
            }
        }
    }
}
