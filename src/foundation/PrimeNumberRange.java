package foundation;
import java.util.*;
public class PrimeNumberRange {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter starting number : ");
        int start=in.nextInt();
        System.out.print("Enter ending number : ");
        int end=in.nextInt();
        if(start<=0 || end<=0 || end<=start){
            System.out.print("Enter valid numbers");
            return;
        }
        for(int i=start;i<=end;i++){
            boolean isPrime=true;
            for(int j=2;j*j<=i;j++){
                if(i%j == 0){
                    isPrime=false;
                    break;
                }
            }
            if(isPrime){
                System.out.print(i+" ");
            }
        }
    }
}
