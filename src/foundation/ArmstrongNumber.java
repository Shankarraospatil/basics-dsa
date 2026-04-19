package foundation;
import java.util.*;
public class ArmstrongNumber {
    public static void  main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num=in.nextInt();
        int original=num;
        int arm=0;
        while(num>0){
            int rem=num%10;
            num=num/10;
            arm=arm+(rem*rem*rem);
        }
        if(original==arm){
            System.out.print("Armstrong number");
        }else{
            System.out.print("Not armstrong number");
        }
    }
}
