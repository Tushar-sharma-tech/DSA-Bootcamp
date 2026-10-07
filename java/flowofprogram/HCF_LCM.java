package flowofprogram;
import java.util.Scanner;
public class HCF_LCM {
    static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        int x=a;
        int y=b;
        int c=0;
        while(b!=0){
            c=a%b;
            a=b;
            b=c;
        }
        System.out.println("hcf is" + a);
        System.out.println("lcm is" + x*y/a);
    }

}
