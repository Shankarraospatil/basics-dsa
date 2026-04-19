package day2;
import java.util.*;
public class StringRotation {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter string 1 ");
        String str1=in.nextLine();
        System.out.println("Enter string 2 ");
        String str2=in.nextLine();
        if(str1.length() == str2.length() && (str1 + str1).contains(str2)){
            System.out.println("String 2 is rotation of String 1");
            String doubled = str1 + str1;
            int index = doubled.indexOf(str2);
            System.out.println(index+" rotations");
        }else{
            System.out.println("String 2 is not rotation of String 1");
        }
    }
}
/* Explanation
  1 .contains is inbuilt method used to check if an given string is present in the another string or not
  2 (str1 + str1).contains(str2) this is the logic for rotation string checking bz if a string is rotated string of another
     then it will surely be present in the string+ string
     EX: String 1 = ABCD
         Rotated string =  CDAB
         then , ABCDABCD contains CDAB
  3 str.indexOf(string); -  it return index in str from where string is present in it and if its not present then it returns -1*/