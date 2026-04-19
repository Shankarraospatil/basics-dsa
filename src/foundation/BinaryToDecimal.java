package foundation;
import java.util.*;
public class BinaryToDecimal {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter binary number : ");
        String binary=in.next();
        int decimal=0;
        for(int i=binary.length()-1;i>=0;i--){
            decimal=decimal+((binary.charAt(i)-'0')* (int) Math.pow(2,binary.length()-i-1));
        }
        System.out.print(decimal);
    }
}
