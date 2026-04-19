package foundational;

import java.util.*;
public class Prime {
    public static void main(String[] args){
        Scanner in  =new Scanner(System.in);
        System.out.println("Enter number ");
        int num=in.nextInt();
        if(num<=1) {
            if (num == 1) {
                System.out.println("Neither prime nor composite");
            } else {
                System.out.println("Not a prime");
            }
        }

        for(int i=2 ; i * i <= num ;i++){
            if(num%i == 0){
                System.out.println("Not a prime");
                return;
            }
        }
        System.out.println("Prime number");


    }
}
