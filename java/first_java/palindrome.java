package first_java;
import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter a string");
        String st= s.next();
        Boolean ispalindrome=true;
        for (int i = 0, j=st.length()-1; i <j ; i++,j--) {

                if(st.charAt(i)!=st.charAt(j)) {
                    ispalindrome=false;
                    break;
                }


        }
        if (ispalindrome){
            System.out.println("string is palindrome");
        }
        else {
            System.out.println("not palindrome");
        }
    }
}
