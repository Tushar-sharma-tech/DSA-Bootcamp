package flowofprogram;

import java.util.Scanner;

public class LeapYear {
    static void main(String[] args) {
        // leap year problem
        System.out.println("enter the year, you wanna check");
        Scanner s=new Scanner(System.in);
        int y= s.nextInt();
 /*       if (y%4==0){
            if (y%100==0){
                if(y%400==0){
                    System.out.println("its an leap year");
                }
                else {
                    System.out.println("not an leap year");
                }

            }
            else {
                System.out.println("its an leap year");
            }

        }
        else{
            System.out.println("not a leap year");
        }**/

        if ((y%4==0 && y%100!=0) || (y%400==0)){
            System.out.println("leap year");

        }
        else {
            System.out.println("not leap year ");
        }
    }

}


