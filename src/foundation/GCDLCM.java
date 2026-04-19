package foundation;
import java.util.*;
public class GCDLCM {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter First number : ");
        int num1=in.nextInt();
        System.out.print("Enter Second number : ");
        int num2=in.nextInt();
        int first=num1;
        int second=num2;
        if(num1 <= 0 || num2 <= 0){
            System.out.print("Enter valid numbers");
            return;
        }
        while(num2!=0){
            int temp=num1%num2;
            num1=num2;
            num2=temp;
        }
        int gcd=num1;
        int lcm=(first*second)/gcd;
        System.out.print("GCD : "+gcd+" LCM : "+lcm);
    }
}
