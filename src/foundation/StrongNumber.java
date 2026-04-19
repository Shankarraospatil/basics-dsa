package foundation;
import java.util.*;
public class StrongNumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num = in.nextInt();
        int original=num;
        int sum=0;
        while(num>0){
            int rem=num%10;
            num=num/10;
            sum=sum+fact(rem);
        }
        if(original==sum){
            System.out.print("Strong number");
        }else{
            System.out.print("Not strong number");
        }
    }
    public static int fact(int n){
        if(n==0){
            return 1;
        }
        return (n*fact(n-1));
    }
}
