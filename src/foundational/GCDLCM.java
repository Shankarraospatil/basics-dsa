package foundational;

import java.util.Scanner;

public class GCDLCM {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter two numbers ");
        int a = in.nextInt();
        int b = in.nextInt();
        int num1=a;
        int num2=b;
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        System.out.println("GCD is "+a);
        System.out.println("LCM is "+(num1 * num2)/a);

    }

}
