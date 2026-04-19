package day2;
import java.util.*;

public class VowelsConsonants {

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter string ");
        String str=in.nextLine();
        int vow=0;
        int cons=0;
        for(int i=0;i<str.length();i++){
            Character ch=Character.toLowerCase(str.charAt(i));
            if(ch>='a' && ch<='z'){
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){

                    vow++;
                }else{
                    cons++;
                }
            }
        }
        System.out.println("Vowels "+vow);
        System.out.println("Consonants "+cons);
    }
}
