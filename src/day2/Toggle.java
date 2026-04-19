package day2;
import java.util.*;
public class Toggle {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter string ");
        String str=in.nextLine();
        StringBuilder toggle=new StringBuilder();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch>='a' && ch<='z'){
                toggle.append(Character.toUpperCase(ch));
            }else if(ch>='A' && ch<='Z'){
                toggle.append(Character.toLowerCase(ch));
            }else{
                toggle.append(ch);
            }
        }
        System.out.println(toggle);
    }
}
