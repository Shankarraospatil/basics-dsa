import java.util.*;

public class SkipChaaracter {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        char character='a';
        System.out.println("Enter string ");
        String string = in.next();
        String neww = "";
        for(int i =0;i<string.length();i++){
            if(string.charAt(i)!= character){
               neww = neww + string.charAt(i);
            }
        }
        System.out.println(neww);

    }
}
