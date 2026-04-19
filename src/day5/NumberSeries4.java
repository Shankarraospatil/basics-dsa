package day5;
import java.util.*;
public class NumberSeries4 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number : ");
        String str=in.next();
        StringBuilder result=new StringBuilder();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            result.append((ch-'0')*2);
        }
        System.out.println(result);
    }
}
