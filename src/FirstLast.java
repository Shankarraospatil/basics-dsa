import java.util.Scanner;

public class FirstLast {
    public static void main(String[] args){
        Scanner in =  new Scanner(System.in);
        System.out.print("Enter number : ");
        int num = in.nextInt();
        int last = num%10;
        while(num>0){
            num=num/10;
        }
        int first = num;
        System.out.print(first+" "+last);
    }
}
