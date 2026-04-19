package day2;
import java.util.*;
public class ReverseWord {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter string ");
        String str=in.nextLine();
        String[] words=str.split(" ");//Here we will keep all the strings from a given string , seperated by the space
        StringBuilder result=new StringBuilder();//Creating a StringBuilder bz it lets to make changes into only one objet that is same object
        for(String word : words){
            StringBuilder temp=new StringBuilder(word);//Again we use StringBuilder bz it comes with inbuilt function named as .reverse
            result.append(temp.reverse()).append(" ");//NOTE:When used StringBulider then we dont use + operator  , rather we use .apped method
        }
        System.out.println(result.toString());
    }
}
