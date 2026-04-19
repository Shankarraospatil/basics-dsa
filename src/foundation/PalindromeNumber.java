package foundation;
import java.util.*;
public class PalindromeNumber {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num=in.nextInt();
        int original=num;
        int reverse=0;
        while(num>0){
            int rem=num%10;
            num=num/10;
            reverse=reverse*10+rem;
        }
        if(reverse==original){
            System.out.println("Palindrome number");
        }else{
            System.out.println("Not Palindrome number");
        }
    }
}
