package foundation;
import java.util.*;
public class Factorial {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num=in.nextInt();
        int fact=1;
        for(int i=2;i<=num;i++){
            fact=fact*i;
        }
        System.out.println(fact);
    }
}
