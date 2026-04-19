package foundation;
import java.util.*;
public class FactorialRecurrsion {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num=in.nextInt();
        System.out.print(fact(num));
    }
    public static int fact(int n){
        if(n==0){
            return 1;
        }
        return (n*fact(n-1));
    }
}
