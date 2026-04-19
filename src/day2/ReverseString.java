package day2;
import java.util.*;

public class ReverseString {
    public static  void main(String[] main){
        Scanner in =  new Scanner(System.in);
        System.out.println("Enter string ");
        String str=in.next();
        StringBuilder reverse=new StringBuilder();
        for(int i=str.length()-1;i>=0;i--){
            reverse.append(str.charAt(i));
        }
        System.out.println("Reversed string is "+reverse);
    }
}
