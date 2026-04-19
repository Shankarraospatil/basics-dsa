package foundational;

import java.util.*;
public class CountDigits {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num=in.nextInt();
        int count=0;
        if(num ==0){
            System.out.println("Number of digits are 1");
        }
        if(num<0){
            num=num*(-1);
        }
        while(num>0){
            int rem=num%10;
            num=num/10;
            count++;
        }
        System.out.println("Number of digits  are "+count);
    }
}
