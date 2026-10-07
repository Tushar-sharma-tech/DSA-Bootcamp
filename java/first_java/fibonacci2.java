package first_java;
import java.util.Scanner;
public class fibonacci2 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter the the number upto you want the fibonacci series");
        int n=s.nextInt();
        int first=0;
        int second=1;

        for (int i=0;i<n;i++){
            if(i==0){
                System.out.print(first+" ");
            } else if (i==1) {
                System.out.print(second+" ");
            }
            else {
                int sum=first+second;
                System.out.print(sum+" ");
              first=second;
              second=sum;

            }
        }
    }



}
