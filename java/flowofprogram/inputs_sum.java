package flowofprogram;
import java.util.Scanner;
public class inputs_sum {
    static void main(String[] args) {
        int x=-1;
        int sum=0;
        Scanner s=new Scanner(System.in);
        while(true){
            System.out.println("enter a number");
            int n=s.nextInt();
            if (n==x){
                break;
            }
            else {
                sum+=n;
            }
        }
        System.out.println("ypur sum is");
        System.out.println(sum);
    }
}
