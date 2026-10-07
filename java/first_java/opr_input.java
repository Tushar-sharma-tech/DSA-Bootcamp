package first_java;
import java.util.Scanner;
public class opr_input {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);

        System.out.println("enter first number");
        int a= s.nextInt();

        System.out.println("enter second number");
        int b=s.nextInt();

        System.out.println("choose your operator: +,*,/,-");
       String add="+";
        String sub="-";
        String mul="*";
        String div="/";
        String opr=s.next();
        int result;
        if (opr.equals(add)){
            result=a+b;
            System.out.println("result is: "+result);
        } else if (opr.equals(sub)) {
            result=a-b;
            System.out.println("result is: "+result);
        }else if (opr.equals(mul)) {
            result=a*b;
            System.out.println("result is: "+result);
        }
        else if(opr.equals(div)){
            if(b==0){
                System.out.println("error! division by 0");
            }
            else {
                result=a/b;
                System.out.println("result is: "+result);
            }
        }
        else {
            System.out.println("invalid operator!");
        }

    }
}
