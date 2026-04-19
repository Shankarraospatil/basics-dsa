package youtube;
import java.util.*;
public class Count {
    public static void main(String[] args){
        Scanner in = new Scanner (System.in);
        System.out.print("Enter number : ");

        String num = in.nextLine().trim();
        System.out.print("Enter digit : ");
        String dig = in.nextLine().trim();
        int number=Integer.parseInt(num);
        int digit = Integer.parseInt(dig);
        int count=0;
        while(number>0){
            int rem = number%10;
            if(rem==digit){
                count++;
            }
            number = number/10;
        }
        System.out.print("Number of counts is "+count);
    }
}
