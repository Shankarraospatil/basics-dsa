package foundation;
import java.util.*;
public class AutomorphicNumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num = in.nextInt();
        if((num%10)==((num*num)%10)){
            System.out.print("Automorphic number");
        }else{
            System.out.print("Not automorphic number");
        }
    }
}
