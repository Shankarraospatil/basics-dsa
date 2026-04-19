package medium;
import java.util.*;
public class Anagram {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter String 1 : ");
        String str1=in.next();
        System.out.print("Enter String 2 : ");
        String str2=in.next();
        HashMap<Character,Integer> map1 =new HashMap<>();
        for(int i=0;i<str1.length();i++){
            if(map1.containsKey(str1.charAt(i))){
                map1.put(str1.charAt(i),map1.get(str1.charAt(i))+1);
            }else{
                map1.put(str1.charAt(i),1);
            }
        }
        HashMap<Character,Integer> map2 =new HashMap<>();
        for(int i=0;i<str2.length();i++){
            if(map2.containsKey(str2.charAt(i))){
                map2.put(str2.charAt(i),map2.get(str2.charAt(i))+1);
            }else{
                map2.put(str2.charAt(i),1);
            }
        }
        if(map1.equals(map2)){
            System.out.print("Anagram strings");
        }else{
            System.out.print("Not anagram strings");
        }


    }
}
