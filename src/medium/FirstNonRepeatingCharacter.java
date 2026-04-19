package medium;
import java.util.*;
public class FirstNonRepeatingCharacter {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter string : ");
        String str=in.next();
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            if(map.containsKey(str.charAt(i))){
                map.put(str.charAt(i),map.get(str.charAt(i))+1);
            }else{
                map.put(str.charAt(i),1);
            }
        }
        for(int i=0;i<str.length();i++){
            if(map.get(str.charAt(i))==1){
                System.out.print(str.charAt(i));
                return;
            }
        }
    }
}
