package day2;
import java.util.*;
public class CountHashmap {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter string ");
        String str=in.nextLine();
        Map<Character,Integer> map=new TreeMap<>();
        for(int i=0;i<str.length();i++) {
            Character ch = Character.toLowerCase(str.charAt(i));
            if (ch >= 'a' && ch <= 'z') {
                if (map.containsKey(ch)) {
                    map.put(ch, map.get(ch) + 1);
                } else {
                    map.put(ch, 1);
                }
            }
        }
        for(Character key : map.keySet()){
            int count=map.get(key);
            System.out.println(key +" is present "+count+" times");
        }
    }
}
