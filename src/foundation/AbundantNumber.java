package foundation;
import java.util.*;
public class AbundantNumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num=in.nextInt();
        int sum=0;
        for(int i=1;i<num;i++){
            if(num%i == 0){
                sum=sum+i;
            }
        }
        if(sum>num){
            System.out.print("Abundant number");
        }else{
            System.out.print("Not abundant number");
        }
    }
}
