package foundation;
import java.util.*;
public class FibonacciSeries {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num=in.nextInt();
        int fib1=0;
        int fib2=1;
        if(num<=0){
            System.out.print("Enter valid number");
            return;
        }
        if(num==1){
            System.out.print(fib1);
            return;
        }if(num==2) {
            System.out.print(fib1 + " " + fib2);
            return;
        }
        System.out.print(fib1 + " " + fib2+" ");
        for(int i=0;i<num-2;i++){
            int fib3=fib1+fib2;
            fib1=fib2;
            fib2=fib3;
            System.out.print(fib3+" ");
        }

    }
}
