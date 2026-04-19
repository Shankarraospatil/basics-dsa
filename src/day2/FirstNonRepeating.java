package day2;
import java.util.*;
public class FirstNonRepeating {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter string ");
        String str=in.nextLine();
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            char ch=Character.toLowerCase(str.charAt(i));
            if(ch>='a' && ch<='z'){
                if(map.containsKey(ch)){
                    map.put(ch,map.get(ch)+1);
                }else{
                    map.put(ch,1);
                }
            }
        }
        for(int i=0;i<str.length();i++){
            char ch=Character.toLowerCase(str.charAt(i));
            if(ch>='a' && ch<='z' && map.get(ch)==1){
                System.out.println(ch);
                return;
            }
        }
    }
}
