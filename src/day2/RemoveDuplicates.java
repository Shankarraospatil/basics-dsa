package day2;
import java.util.*;;
public class RemoveDuplicates {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.print("Enter string : ");
        String str=in.nextLine();
//        HashSet<Character> set=new HashSet<>();
        LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
        StringBuilder unique=new StringBuilder();
//        for(int i=0;i<str.length();i++){
//            char ch=str.charAt(i);
//            if(set.add(ch)){
//                unique.append(ch);
//            }
//        }
        for(int i=0;i<str.length();i++){
            if(map.containsKey(str.charAt(i))){
                map.put(str.charAt(i),map.get(str.charAt(i))+1);
            }else{
                map.put(str.charAt(i),1);
            }
        }
        for( char key :  map.keySet()){
            unique.append(key);
        }

        System.out.println(unique.toString());
    }
}
