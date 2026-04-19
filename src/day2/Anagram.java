package day2;
import java.util.*;
public class Anagram {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter string 1 ");
        String str1=in.nextLine();
        System.out.println("Enter string 2 ");
        String str2=in.nextLine();
        Map<Character,Integer> map1=new HashMap<>();
        Map<Character,Integer> map2=new HashMap<>();
        for(int i=0;i<str1.length();i++) {
            char ch = Character.toLowerCase(str1.charAt(i));
            if (ch >= 'a' && ch <= 'z') {
                if (map1.containsKey(ch)) {
                    map1.put(ch, map1.get(ch) + 1);
                } else {
                    map1.put(ch, 1);
                }
            }
        }
        for(int i=0;i<str2.length();i++) {
            char ch = Character.toLowerCase(str2.charAt(i));
            if (ch >= 'a' && ch <= 'z') {
                if (map2.containsKey(ch)) {
                    map2.put(ch, map2.get(ch) + 1);
                } else {
                    map2.put(ch, 1);
                }
            }
        }
        if (map1.equals(map2)) {
            System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");
        }

    }
}
