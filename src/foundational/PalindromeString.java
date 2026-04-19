package foundational;

import java.util.*;
public class PalindromeString {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter string ");
        String str=in.next();
        String reverse="";
        for(int i=str.length()-1;i>=0;i--){
            reverse=reverse+str.charAt(i);
        }
        if(str.equals(reverse)){
            System.out.println("Palinddrome string");
        }else{
            System.out.println("Not a palindrome string");
        }

    }
}
