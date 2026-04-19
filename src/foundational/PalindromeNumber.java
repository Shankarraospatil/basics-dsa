package foundational;

import java.util.*;
public class PalindromeNumber {

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number ");
        int num =  in.nextInt();
        int reverse=0;
        int rem=0;
        int original=num;
        while (num > 0) {
            rem=num%10;
            num=num/10;
            reverse=reverse*10+rem;
        }
        if(original==reverse){
            System.out.println("Palindrome number");
        }else{
            System.out.println("Not a palindrome number");
        }

        }
    }

